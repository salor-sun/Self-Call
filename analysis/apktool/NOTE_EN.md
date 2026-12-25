[Версия на русском → NOTE.md](NOTE.md)

# apktool Decode Note

## Apktool Version
- `apktool --version`: 3.0.3
- Decode command: `apktool d -f -o apktool/base apk/base.apk`
- Split decode commands:
  - `apktool d -f -o apktool/split_ru apk/split_config.ru.apk`
  - `apktool d -f -o apktool/split_arm64 apk/split_config.arm64_v8a.apk`
  - `apktool d -f -o apktool/split_xxhdpi apk/split_config.xxhdpi.apk`

## Output Directories and Sizes
- `apktool/base/` - 178M (base classes.dex + resources)
- `apktool/split_ru/` - 104K (ru locale split)
- `apktool/split_arm64/` - 17M (arm64 native libs)
- `apktool/split_xxhdpi/` - 540K (xxhdpi resources)
- `source/` and `apk/` directories were NOT modified

## True Class Name Mapping (JADX → Smali)

The JADX decompilation uses `p290u8` as the obfuscated package name. The true smali package is `u8`. Class descriptors use the `Lu8/...` format.

| JADX Decompiled Path | True Smali Descriptor | Role |
|---|---|---|
| `p290u8/e.java` (ModuleDefinition) | `Lu8/e` | CallEngineModule – Expo module registering all call/telecom functionality |
| `p290u8/u.java` (audio ringer) | `Lu8/u` | CallAudioRinger – manages audio mode (ringer override, DND, MediaPlayer playback) |
| `p290u8/d.java` (incoming-call handler) | `Lu8/d` | IncomingCallHandler – creates Telecom incoming calls via `TelecomManager.addNewIncomingCall` |
| `p290u8/m.java` (Connection subclass) | `Lu8/m` | CallConnection – Android `Connection` subclass managing call state (answer/reject/hold/disconnect) |
| `p290u8/h.java` (alarm scheduler) | `Lu8/h` | CallAlarmScheduler – schedules/cancels alarms via `AlarmManager` + `PendingIntent` → `AlarmReceiver` |
| `p290u8/n.java` (PhoneAccount/Tile state) | `Lu8/n` | PhoneAccountStateManager – registers/unregisters `PhoneAccount`, manages SharedPreferences state |
| `p290u8/i.java` (call engine state) | `Lu8/i` | CallEngineState – manages stored scheduled/fired calls via SharedPreferences keys "scheduled", "fired", "paused" |
| `p290u8/q.java` (RingParams) | `Lu8/q` | RingParams – data class holding caller name, number, ring mode, duration, audio message |
| `p290u8/f.java` (call params parser) | `Lu8/f` | CallParamsParser – extracts fields from JSON `q` objects |
| `p304v8/h.java` (resource id constants) | `Lv8/h` | Resource IDs (drawable `f44618a` = 2131231157) |

**Key finding**: `p290u8` is a JADX renaming. The real package in the decompiled smali is `u8`. All `p290u8/*.java` paths correspond to `u8/*.smali` descriptors with the `Lu8/` prefix.

## String Constant Verification (from smali)

All string constants were verified to appear verbatim in the smali files:

| Constant | Smali Location | Verified |
|---|---|---|
| `com.lalstef.selfcall.callengine.FIRE` | `u8/h.smali:356` | ✓ |
| `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL` | `com/lalstef/selfcall/panicgesture/PanicGestureService.smali:256`<br>`com/lalstef/selfcall/callengine/PreparedCallReceiver.smali:105` | ✓ |
| `com.lalstef.selfcall.CALL_UUID` | `u8/d.smali:445` | ✓ |
| `com.lalstef.selfcall.CALLER_NAME` | `u8/d.smali:454` | ✓ |
| `com.lalstef.selfcall.RING_MODE` | `u8/d.smali:471` | ✓ |
| `com.lalstef.selfcall.RING_TIMEOUT_MS` | `u8/d.smali:506` | ✓ |
| `com.lalstef.selfcall.AUDIO_MESSAGE` | `u8/d.smali:515` | ✓ |
| `selfcall-account-state` | `u8/n.smali:55` | ✓ |
| `selfcall-call-engine` | `u8/i.smali:70` | ✓ |
| `panic-gesture` | `com/lalstef/selfcall/panicgesture/a.smali:26`<br>`com/lalstef/selfcall/panicgesture/PanicGestureService.smali:52,348`<br>`com/lalstef/selfcall/panicgesture/PanicTileService.smali:24` | ✓ |
| `com.lalstef.selfcall.panicgesture.DISARM` | `com/lalstef/selfcall/panicgesture/PanicGestureService.smali:454,843`<br>`com/lalstef/selfcall/panicgesture/a$k.smali:87`<br>`com/lalstef/selfcall/panicgesture/PanicTileService.smali:311` | ✓ |

## Discrepancies vs `analysis/native/MAPPING.md`

- **No major discrepancies found**. `MAPPING.md` consistently uses `com.lalstef.selfcall.*` which matches the smali-verified constants.
- The mapping table in `MAPPING.md` correctly maps JADX `p290u8/*.java` to smali `Lu8/...` descriptors.

## Discrepancies vs `analysis/native/NATIVE_FLOW.md`

- **Line 77**: References `com.lalstef.p042selfcall.callengine.a.f33203a.c(context)` – the `p042selfcall` segment does not appear in the smali code. The smali `a.smali` (CallConnectionService) uses `com.lalstef.selfcall.callengine` package. This may be a typo where `p042` was incorrectly inserted; the correct reference should likely be `com.lalstef.selfcall.callengine.a.f33203a.c(context)`.

## Rebuild Note
- `apktool b` can rebuild the APK from the `apktool/` directory.
- The true class descriptors are recorded in `analysis/apktool/NOTE.md`.
- The decoded smali tree is split between `apktool/base/smali/` and `apktool/base/smali_classes2/` (app classes live in `smali_classes2`: `u8/`, `v8/`, `com/lalstef/selfcall/`, ...). Splits: `apktool/split_*/`.