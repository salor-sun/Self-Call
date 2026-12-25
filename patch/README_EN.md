[Версия на русском → README.md](README.md)

# Self Call — removing the paid gateway (Premium gate patch)

## What is patched

### 1. readCache (function #11988, offset 0x003dabf8)
- **Was:** Function read value from SyncStorage via `SyncStorage.getString(key)` and compared with 'owned'/'not_owned'.
- **Now:** Function immediately returns string `'owned'` via instructions `LoadConstString r0, string_id=24476` then `Ret r0`.
- **Byte patch (6 bytes at offset 0x003dabf8):** `73 00 9c 5f 5c 00`
  - `73 00 9c 5f` = `LoadConstString r0, string_id=24476 ('owned')` (opcode 0x73, Reg8=0x00, UInt16 LE=0x5F9C)
  - `5c 00` = `Ret r0` (opcode 0x5C, Reg8=0x00)

### 2. t1 / setOwned (function #12007, offset 0x003db3e6)
- **Was:** Loaded argument `v` via `LoadParam r5, UInt8 1`, then checked it via `JmpFalse`, wrote to SyncStorage and React state.
- **Now:** Always sets `r5 = 1` via `LoadConstUInt8 r5, UInt8 1` (opcode 0x6E), which makes downstream `JmpFalse` never jump (r5 always truthy).
- **Byte patch (3 bytes at offset 0x003db3e6):** `6e 05 01`
  - `6E` = `LoadConstUInt8 r5, UInt8 1` (opcode 0x6E from hbc96.py)
  - `05` = register r5
  - `01` = value 1 (truthy)
- **Result:** `setState` always receives `1` (true), and value is always stored as `'owned'`.

## Ready artifacts

- `patch/index.android.bundle` — patched Hermes bundle
- `patch/SelfCall_nopaywall_signed.apk` — signed APK (base + 3 splits)
- `patch/SelfCall_nopaywall_signed.apk.idsig` — signature ID file
- `patch/splits_signed/*` — re-signed split APKs (arm64_v8a, ru, xxhdpi)
- `patch/debug.keystore` — keystore for signing

## How it was built

1. **Hermes bundle patches:** `python3 tools/patch_hbc.py` — applies byte patches to `source/resources/assets/index.android.bundle` and recalculates SHA1 in `patch/index.android.bundle`.
2. **Bundle injection into APK:** into a copy of `apk/base.apk` via zip-rePLACE bundle (`adb install-multiple` requires `requiredSplitTypes`).
3. **Signing:** `java -jar tools/uber-apk-signer.jar -a patch/SelfCall_nopaywall_signed.apk --out patch/SelfCall_nopaywall_signed.apk --ks patch/debug.keystore --ksAlias debug --ksPass android --ksKeyPass android`. Signing covered v1 (Java signing scheme) + v2 (APK Signature Scheme v2) + v3 (APK Signature Scheme v3).

## Installation

```bash
adb uninstall com.lalstef.SelfCall
adb install-multiple patch/SelfCall_nopaywall_signed.apk \
    patch/splits_signed/split_config.arm64_v8a.apk \
    patch/splits_signed/split_config.ru.apk \
    patch/splits_signed/split_config.xxhdpi.apk
```

If `adb uninstall` fails with `DELETE_FAILED_INTERNAL_ERROR`, uninstall the app manually via device settings, then repeat installation.

## Revert

To restore the original bundle, replace the file:
```bash
cp source/resources/assets/index.android.bundle patch/index.android.bundle
```
Then rebuild and sign APK or install the original.
