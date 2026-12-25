#!/usr/bin/env python3
"""
Hermes bytecode patcher for Self Call premium gate removal.
Patches the Hermes bundle to bypass the paywall/gate check.

Patches applied:
  1) readCache at configurable offset → always returns 'owned' (LoadConstString + Ret)
  2) t1/setOwned at configurable offset → always forces r5=1 via LoadConstUInt8
     r5=1 is truthy, so downstream JmpFalse never jumps → 'owned' path taken
 Also recalculates the SHA1 hash at the end of the file.

Usage:
    python3 tools/patch_hbc.py [options]

Options:
    --bundle      Path to the source Hermes bundle (default: source/resources/assets/index.android.bundle)
    --output      Path for the patched bundle (default: patch/index.android.bundle)
    --readcache-offset  Offset for readCache patch (default: 0x003dabf8)
    --setowned-offset   Offset for setOwned patch (default: 0x003db3e6)
    --help        Show this help message
"""

import hashlib
import shutil
import sys
from pathlib import Path

# ── Default offsets (HBC96 / Expo-RN convention) ────────────────────────
DEFAULT_READCACHE_OFFSET = 0x003DABF8
DEFAULT_SETOWNED_OFFSET = 0x003DB3E6

# ── Byte patches ─────────────────────────────────────────────────────────
# Patch 1: readCache — replace first 6 bytes with LoadConstString r0, string_id=24476 ('owned') + Ret r0
REDCACHE_PATCH = bytes.fromhex("73 00 9c 5f 5c 00")
REDCACHE_OLD_FIRST6 = bytes.fromhex("29 00 00 2e 01 00")

# Patch 2: t1/setOwned — replace first 3 bytes with LoadConstUInt8 r5, 1
# Opcode 0x6E = LoadConstUInt8; r5=1 (truthy) makes downstream JmpFalse never jump
SETOWNED_PATCH = bytes.fromhex("6e 05 01")
SETOWNED_OLD_FIRST3 = bytes.fromhex("6c 05 01")


def parse_args(argv=None):
    """Parse command-line arguments and return a namespace with config."""
    import argparse

    parser = argparse.ArgumentParser(
        description="Patch Hermes bytecode to remove the premium gate in Self Call.",
    )
    parser.add_argument(
        "--bundle",
        default=None,
        help="Path to the source Hermes bundle (default: source/resources/assets/index.android.bundle)",
    )
    parser.add_argument(
        "--output",
        default=None,
        help="Path for the patched bundle (default: patch/index.android.bundle)",
    )
    parser.add_argument(
        "--readcache-offset",
        type=lambda x: int(x, 0),
        default=None,
        help=f"Offset for readCache patch in hex (default: 0x{DEFAULT_READCACHE_OFFSET:x})",
    )
    parser.add_argument(
        "--setowned-offset",
        type=lambda x: int(x, 0),
        default=None,
        help=f"Offset for setOwned patch in hex (default: 0x{DEFAULT_SETOWNED_OFFSET:x})",
    )
    return parser.parse_args(argv)


def apply_patches(args):
    """Apply the two patches and fix the SHA1 hash."""
    # Resolve paths relative to project root
    root = Path(__file__).resolve().parent.parent
    bundle_path = Path(args.bundle) if args.bundle else root / "source/resources/assets/index.android.bundle"
    patched_path = Path(args.output) if args.output else root / "patch/index.android.bundle"

    # Ensure output directory exists
    patched_path.parent.mkdir(parents=True, exist_ok=True)

    print("=" * 60)
    print("Self Call — Hermes Bytecode Paywall Removal Patcher")
    print("=" * 60)
    print()

    # Step 1: Copy source bundle to patch directory
    print(f"[1/4] Copying {bundle_path} → {patched_path}")
    shutil.copy2(str(bundle_path), str(patched_path))
    print("    Copy complete.\n")

    # Determine offsets
    readcache_offset = args.readcache_offset if args.readcache_offset else DEFAULT_READCACHE_OFFSET
    setowned_offset = args.setowned_offset if args.setowned_offset else DEFAULT_SETOWNED_OFFSET

    # Step 2: Patch 1 — readCache
    print(f"[2/4] Patch 1: readCache at offset 0x{readcache_offset:x}")
    # Verify old bytes and apply patch
    with open(str(patched_path), "rb") as f:
        f.seek(readcache_offset)
        actual = f.read(len(REDCACHE_OLD_FIRST6))
    if actual != REDCACHE_OLD_FIRST6:
        print(
            f"FATAL: readCache — expected old bytes {REDCACHE_OLD_FIRST6.hex()} at offset {readcache_offset:#x}, "
            f"but found {actual.hex()}",
            file=sys.stderr,
        )
        sys.exit(1)
    print(f"    OK: old bytes verified: {actual.hex()}")

    with open(str(patched_path), "r+b") as f:
        f.seek(readcache_offset)
        f.write(REDCACHE_PATCH)
    print(f"    → Patched with: {REDCACHE_PATCH.hex()}")
    print("    → New first 6 bytes: LoadConstString r0, string_id=24476 ('owned') + Ret r0\n")

    # Step 3: Patch 2 — t1/setOwned
    print(f"[3/4] Patch 2: t1/setOwned at offset 0x{setowned_offset:x}")
    # Verify old bytes and apply patch
    with open(str(patched_path), "rb") as f:
        f.seek(setowned_offset)
        actual = f.read(len(SETOWNED_OLD_FIRST3))
    if actual != SETOWNED_OLD_FIRST3:
        print(
            f"FATAL: setOwned — expected old bytes {SETOWNED_OLD_FIRST3.hex()} at offset {setowned_offset:#x}, "
            f"but found {actual.hex()}",
            file=sys.stderr,
        )
        sys.exit(1)
    print(f"    OK: old bytes verified: {actual.hex()}")

    with open(str(patched_path), "r+b") as f:
        f.seek(setowned_offset)
        f.write(SETOWNED_PATCH)
    print(f"    → Patched with: {SETOWNED_PATCH.hex()}")
    print("    → New first 3 bytes: LoadConstUInt8 r5, UInt8 1 (opcode 0x6E)")
    print("    → r5=1 is truthy, so downstream JmpFalse will not jump (behaves as 'owned')\n")

    # Step 4: Fix SHA1 hash
    print("[4/4] Fixing SHA1 hash after patches")
    with open(str(patched_path), "rb") as f:
        data = f.read()
    # SHA1 hash is the last 20 bytes; it should be SHA1 of data[:-20]
    sha1_digest = hashlib.sha1(data[:-20]).digest()
    # Replace the last 20 bytes with the correct hash
    new_data = data[:-20] + sha1_digest
    with open(str(patched_path), "wb") as f:
        f.write(new_data)
    print(f"    Fixed SHA1 hash: {sha1_digest.hex()}")
    print("    SHA1 hash updated.\n")

    print("=" * 60)
    print("All patches applied successfully!")
    print(f"Patched bundle: {patched_path}")
    print("=" * 60)


if __name__ == "__main__":
    args = parse_args()
    apply_patches(args)
