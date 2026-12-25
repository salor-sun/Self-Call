[Версия на русском → README.md](README.md)

# Self Call — removing the paid gateway

**com.lalstef.SelfCall, v2.6.0** — paid gate removed from Hermes bundle; installed on device.

## Overview

This project decompiles and patches the APK for **Self Call** (package: `com.lalstef.SelfCall`, version 2.6.0). The application simulates scheduled phone calls using the Telecom framework. The paid gate blocking premium features was removed from the Hermes bundle.

The patch targets two Hermes-bytecode functions:
- `readCache` — always returns `'owned'`, bypassing the storage check
- `t1 / setOwned` — always sets `r5=1` (true), preventing downstream `JmpFalse` from jumping

## Quick start

```bash
adb uninstall com.lalstef.SelfCall # Remove existing app
adb install-multiple patch/SelfCall_nopaywall_signed.apk \
  patch/splits_signed/split_config.arm64_v8a.apk \
  patch/splits_signed/split_config.ru.apk \
  patch/splits_signed/split_config.xxhdpi.apk
```

If `adb uninstall` fails with `DELETE_FAILED_INTERNAL_ERROR`, uninstall the app manually, then repeat installation.

> **Important:** This app uses split-APKs (`requiredSplitTypes`). Single-file `adb install` is rejected; all splits must be installed together and signed with the same key.

## What is patched

| Function | Offset | Change |
|----------|--------|--------|
| `readCache` | `0x003dabf8` | Always returns string `'owned'` via `LoadConstString r0, string_id=24476` then `Ret r0` |
| `t1 / setOwned` | `0x003db3e6` | Always sets `r5=1` via `LoadConstUInt8 r5, UInt8 1` (opcode `0x6E`), making `r5` truthy, so downstream `JmpFalse` never jumps |

## Signature

APK is signed with `uber-apk-signer` supporting v1, v2, v3 schemes:
- Keystore: `patch/debug.keystore` (alias `debug`, pass `android`)
- Schemes confirmed: v1 + v2 + v3

## Project structure

| Directory | Description |
|-----------|-------------|
| `apk/` | Original APKs (base + 3 split_config) |
| `jadx/` | JADX decompilation (Java/resources) |
| `apktool/` | smali decode (apktool 3.0.3) |
| `analysis/` | analysis: docs, decompiled JS, deobfuscated native code, indexes |
| `patch/` | Patched Hermes bundle + signed APK and splits |
| `tools/` | Hermes patch script (`tools/patch_hbc.py`) |
