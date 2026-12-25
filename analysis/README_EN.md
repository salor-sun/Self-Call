[Версия на русском → README.md](README.md)

# SelfCall APK — analysis (index)

App: **Self Call**, `com.lalstef.SelfCall`, v2.6.0 (versionCode 51), Expo/React Native (new engine, Hermes), Android.
Purpose: simulates a "self-call" — by schedule or by panic gesture (3 screen on/off transitions within 1.5 s) the app creates an incoming call via Telecom through its own PhoneAccount with given name/number/ringtone/audio message.

Original APKs: `apk/base.apk` + `split_config.arm64_v8a.apk` + `split_config.ru.apk` + `split_config.xxhdpi.apk`.
Decompiled (JADX) code: `source/sources/`, resources: `source/resources/`.

## What was done for readability

All app-owned code is small; the remaining 700+ packages are third-party libraries. Prepared:

```
analysis/
├ README.md                 ← this file (index)
├ APP_STRINGS.md            ← app UI strings (EN + RU) from res/values*/strings.xml
├ native/
│   ├── MAPPING.md            ← obfuscated ⇄ readable class names, full JS-API modules, constants
│   ├── NATIVE_FLOW.md        ← detailed native call/gesture flow breakdown (with constant quotes)
│   ├── callengine/           ← renamed readable copies (p290u8.* / actually u8.*):
│   │     CallEngineModule.java, CallAudioRinger.java, IncomingCallHandler.java,
│   │     CallConnection.java, CallAlarmScheduler.java, PhoneAccountStateManager.java
│   ├── panicgesture/         ← PanicGestureModule.java, PanicGestureService.java, PanicTileService.java
│   └── root/                 ← MainActivity.java, MainApplication.java
├ apktool/
│   └── NOTE.md               ← apktool decode, TRUE smali class names, constant comparison
└ js/
    ├── APP_BEHAVIOR.md       ← detailed: screens, settings, scenarios, IAP gates, panic, contacts
    ├── APP_SOURCE_MAP.md     ← reconstructed app source tree (Metro paths) + storage keys
    ├── FEATURES.md           ← overview of JS symbols/features
    ├── JS_APP_INDEX.md       ← curated index of app-specific JS symbols with line numbers
    ├── symbol_index.tsv      ← all 11 730 occurrences of `// Original name: X` → line
    ├── index.android.bundle.decompiled.js  ← Hermes v96 → pseudo-JS (hermes-dec, 22 MB, 562k lines)
    ├── index.android.bundle.pretty.js      ← same, formatted by js-beautify (32 MB)
    ├── index.android.bundle.disasm         ← Hermes bytecode listing (32 MB)
    └── hbc_strings.txt                     ← Hermes string table (9 103 unique)
```

Also `apktool/` in project root — full smali decode (`apktool/base/smali_classes*`, `apktool/split_*`).

## Quick reference (most important)

- **Own packages** (JADX names → real smali): `p290u8` → `u8` = CallEngine Expo module; `p304v8` → `v8` = PanicGesture helpers; `p026bb` → `bb` = utilities (null-check).
- **Expo app modules:** `CallEngine` (`p290u8/e.java`) and `PanicGesture` (`panicgesture/a.java`).
- **JS-API CallEngine (24 methods):** `scheduleCall`, `cancelCall`, `cancelAllCalls`, `ringNow`, `getScheduledCalls`, `drainFiredCalls`, `canScheduleExactAlarms`, `isPaused`, `setPaused`, `getPreparedCall`, `setPreparedCall`, `ensurePhoneAccountRegistered`, `getPhoneAccountLabel`, `getDefaultPhoneAccountLabel`, `getSuggestedPhoneAccountLabel`, `setPhoneAccountLabel`, `hasPhoneAccount`, `getPhoneAccountStatus`, `invalidatePhoneAccountVerification`, `getRejectedCallTimestamp`, `clearRejectedCallMarker`, `getDanglingCallTimestamp`, `clearDanglingCallMarker`, `isDndAccessGranted` (+ event `onScheduledCallsChanged`).
  Full list and signatures — `native/MAPPING.md` §«JS-Visible CallEngine API».
- **JS-API PanicGesture:** `isArmed`, `setConfigured`, `arm`, `disarm`, `requestAddTile`, event `onArmedChanged`.
- **Telecom Bundle extras keys:** `com.lalstef.selfcall.CALL_UUID`, `.CALLER_NAME`, `.RING_MODE`, `.RING_TIMEOUT_MS`, `.AUDIO_MESSAGE`.
- **Intent actions:** `com.lalstef.selfcall.callengine.FIRE`, `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL`, `com.lalstef.selfcall.panicgesture.DISARM`; system `BOOT_COMPLETED`, `SCREEN_ON/OFF`.
- **SharedPreferences:** `selfcall-account-state`, `selfcall-call-engine`, `selfcall-call-watchdog`.
- **IAP:** product `selfcall_premium_lifetime` (Premium purchase); JS wrapper in `analysis/js/FEATURES.md`.
- **Deep link / scheme:** `selfcall`, `exp+selfcall`.
- **Permissions critical for operation:** `MANAGE_OWN_CALLS`, `FOREGROUND_SERVICE_PHONE_CALL`, `FOREGROUND_SERVICE_SPECIAL_USE`, `SCHEDULE_EXACT_ALARM`/`USE_EXACT_ALARM`, `RECORD_AUDIO`, `READ/WRITE_CONTACTS`, `SYSTEM_ALERT_WINDOW`, `ACCESS_NOTIFICATION_POLICY`.

Flow details: `analysis/native/NATIVE_FLOW.md`. What UI/JS does: `js/APP_BEHAVIOR.md` (main document), source hints: `js/APP_SOURCE_MAP.md` (reconstructed `app/…` tree), `js/JS_APP_INDEX.md` + `js/symbol_index.tsv` (symbol → line in decompiled.js). Quick jump:
```bash
sed -n '400962,401200p' analysis/js/index.android.bundle.decompiled.js  # CallersListScreen
```

## Paid gate patch

Script now located in `tools/patch_hbc.py`, ready patched bundle — in `patch/index.android.bundle`.

Call/gesture logic (native) — read `analysis/native/callengine/*`, `panicgesture/*`, then `NATIVE_FLOW.md`. Sources under the hood still reference third-party obfuscated classes (`U0.*`, `Ma.*`, `p0xx` etc.) — these are libraries, do not touch them.

True class names — `apktool/NOTE.md`: JADX prefixes (`p290u8`, `p304v8`) — these are JADX renames; real smali descriptors `Lu8/e;`, `Lu8/u;` etc. (package `u8`). In smali — `apktool/base/smali_classes*`.

APK rebuild — `apktool b apktool/base -o out.apk` (+ signing). For JS: Hermes bundle cannot be simply edited as JS: need reverse path (hermes-compiler/asm) or disabling Hermes (`hermesEnabled=false`) at build stage.

Key Premium gates (for edits) — `selfcall_premium_lifetime`; list of paid features see `js/APP_BEHAVIOR.md` §IAP.

## apktool

- Decoded with apktool 3.0.3: `apktool/base/` (base), `apktool/split_ru/`, `apktool/split_arm64/`, `apktool/split_xxhdpi/`
- Smali tree: `apktool/base/smali_classes*` (real descriptors, e.g. `Lu8/e;`), resources: `apktool/base/res`
- `apktool b apktool/base -o out.apk` — rebuild (signing required)
- True class names and constants comparison: `analysis/apktool/NOTE.md`
- Project layout walkthrough: `patch/` + `tools/` (at root level)
