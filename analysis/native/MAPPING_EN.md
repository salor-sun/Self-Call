[Версия на русском → MAPPING.md](MAPPING.md)

# MAPPING.md – Obfuscated → Readable Name Mapping

## CallEngine Module (p290u8 → com.lalstelf.selfcall.callengine)

| Obfuscated Class | Readable Name | Role | Key Methods (JS-visible) |
|---|---|---|---|
| `p290u8/e.java` (ModuleDefinition) | `CallEngineModule` | Expo module registering all call/telecom functionality | `scheduleCall`, `cancelCall`, `cancelAllCalls`, `getScheduledCalls`, `drainFiredCalls`, `canScheduleExactAlarms`, `ringNow`, `isPaused`, `setPaused`, `getPreparedCall`, `setPreparedCall`, `ensurePhoneAccountRegistered`, `getPhoneAccountLabel`, `getDefaultPhoneAccountLabel`, `getSuggestedPhoneAccountLabel`, `setPhoneAccountLabel`, `hasPhoneAccount`, `getPhoneAccountStatus`, `invalidatePhoneAccountVerification`, `getRejectedCallTimestamp`, `clearRejectedCallMarker`, `getDanglingCallTimestamp`, `clearDanglingCallMarker`, `isDndAccessGranted` |
| `p290u8/u.java` (audio ringer) | `CallAudioRinger` | Manages audio mode (ringer override, DND, MediaPlayer playback) | `d` (set ringer mode), `e` (pause), `f` (restore), `g` (resume), `h` (start audio message), `l` (release) |
| `p290u8/d.java` (incoming-call handler) | `IncomingCallHandler` | Creates Telecom incoming calls via `TelecomManager.addNewIncomingCall` | `a` (vibrate/haptics), `b` (build Bundle extras + place call), `c` (parse prepared-call JSON + delegate to `b`) |
| `p290u8/m.java` (Connection subclass) | `CallConnection` | Android `Connection` subclass managing call state (answer/reject/hold/disconnect) | `e` (answer: set capabilities + start audio), `c` (end call), `onAnswer`, `onReject`, `onHold`, `onUnhold`, `onDisconnect` |
| `p290u8/h.java` (alarm scheduler) | `CallAlarmScheduler` | Schedules/cancels alarms via `AlarmManager` + `PendingIntent` → `AlarmReceiver` | `a` (get AlarmManager), `b` (arm alarm, exact/inexact), `f` (cancel alarm), `g` (build PendingIntent with action `FIRE`), `c` (check exact-allow), `d` (disarm/ cancel scheduled call on timeout), `e` (iterate pending calls), `h` (restore from persisted state) |
| `p290u8/n.java` (PhoneAccount/Tile state) | `PhoneAccountStateManager` | Registers/unregisters `PhoneAccount`, manages SharedPreferences state | `c` (unregister legacy account), `f` (is PhoneAccount supported), `e` (get account label), `h` (is verified), `i` (invalidate verification), `j` (resolve label), `k` (check enabled), `l` (record verified), `m` (get rejected timestamp), `o` (set label, sanitize), `p` (status string: enabled/disabled/unverified), `q` (get default phone type) |

## PanicGesture Module (panicgesture/a.java → com.lalstelf.selfcall.panicgesture)

| Obfuscated Class | Readable Name | Role | Key Methods (JS-visible) |
|---|---|---|---|
| `panicgesture/a.java` (ModuleDefinition) | `PanicGestureModule` | Expo module registering panic-gesture API | `isArmed`, `setConfigured`, `arm`, `disarm`, `requestAddTile`, `onArmedChanged` |
| `panicgesture/PanicGestureService.java` | `PanicGestureService` | Detects 3 screen-on/off transitions within 1500ms, triggers `TRIGGER_PREPARED_CALL` | `onCreate` (register screen receiver), `onDestroy` (unregister), `onStartCommand` (handle DISARM), `j` (trigger prepared call via broadcast), `ScreenOnOffReceiver` (monitors screen transitions, counts within 1500ms window) |
| `panicgesture/PanicTileService.java` | `PanicTileService` | Quick--settings tile for armed/disarmed state (SDK >= 29) | `onClick` (toggle armed), `onStartListening` (restore tile state), `c` (open schedule-prepare URL), `d` (update tile state) |
| `p304v8/h.java` (StatusBar id constants) | — | Provides `f44618a` StatusBar drawable id | — |
| `p026bb/I.java` (null-check utility) | — | Low-value utility | — |

## Additional Obfuscated Helpers

| Obfuscated Class | Readable Name | Role |
|---|---|---|
| `p290u8/a.java` | — | Synthetic synthetic base class (no-op) |
| `p290u8/g.java` | — | Empty abstract class |
| `p290u8/b.java` | — | Empty abstract class |
| `p290u8/q.java` | `RingParams` | Data class holding caller name, number, ring mode, duration, audio message |
| `p290u8/i.java` (call engine state) | `CallEngineState` | Manages stored scheduled/fired calls via SharedPreferences keys "scheduled", "fired", "paused" |
| `p290u8/f.java` (call params parser) | `CallParamsParser` | Extracts fields (audioMessage, caller name/number, ringMode, ringDuration, id) from JSON `q` objects |
| `p290u8/o.java`, `p290u8/p.java` | — | Resource ID constants (StatusBar, UI strings) |
| `p026bb/` | Various `AbstractC*`, `C*`, `I*` | Null-check and utility helpers (low value) |

## Intent Actions

| Action | Source | Description |
|---|---|---|
| `com.lalstelf.selfcall.callengine.FIRE` | `h.java`, `AlarmReceiver` | Broadcasted by `CallAlarmScheduler` → triggers ringing of a scheduled call |
| `com.lalstelf.selfcall.callengine.TRIGGER_PREPARED_CALL` | `PanicGestureService.j()`, `PreparedCallReceiver` | Broadcasted by panic gesture (3 screen transitions) or manually → triggers prepared-call flow |
| `android.intent.action.BOOT_COMPLETED` | `BootReceiver` | Re-arms alarms after device restart |
| `android.intent.action.SCREEN_ON` | `PanicGestureService.ScreenOnOffReceiver` | Screen transition tracking for panic gesture |
| `android.intent.action.SCREEN_OFF` | `PanicGestureService.ScreenOnOffReceiver` | Screen transition tracking for panic gesture |
| `com.lalstelf.selfcall.panicgesture.DISARM` | `PanicTileService.onClick`, `PanicGestureService.onStartCommand` | Stops panic gesture service |

## Extras Keys (Telecom Bundle)

| Key | Value Type | Source |
|---|---|---|
| `com.lalstelf.selfcall.CALL_UUID` | `String` (UUID) | `d.java:76`, `CallConnectionService.onCreateIncomingConnection:125` |
| `com.lalstelf.selfcall.CALLER_NAME` | `String` | `d.java:77`, `CallConnectionService.onCreateIncomingConnection:130` |
| `com.lalstelf.selfcall.RING_MODE` | `String` ("sound"/"vibrate"/"silent") | `d.java:78`, `CallConnectionService.onCreateIncomingConnection:135` |
| `com.lalstelf.selfcall.RING_TIMEOUT_MS` | `long` (seconds * 1000) | `d.java:79`, `CallConnectionService.onCreateIncomingConnection:139` |
| `com.lalstelf.selfcall.AUDIO_MESSAGE` | `String` (URI) | `d.java:80`, `CallConnectionService.onCreateIncomingConnection:140` |

## SharedPreferences Names

| Key | Purpose | Source |
|---|---|---|
| `selfcall-account-state` | Phone account verification state (`verifiedEnabled`, `legacyAccountRetired`) | `n.java:27` |
| `selfcall-call-engine` | Scheduled calls (`scheduled`, `fired`, `paused` JSON arrays), prepared call | `i.java:38` |
| `selfcall-call-watchdog` | In-flight tracking (`inFlightSince`) | `a.java:20,21,32,48` |

## JS-Visible CallEngine API (every `dVar.s().put("<name>", ...)`)

1. `scheduleCall` – schedule a new call (ring after `RING_TIMEOUT_MS`)
2. `cancelCall` – cancel a specific scheduled call (by UUID)
3. `cancelAllCalls` – cancel all scheduled calls
4. `getScheduledCalls` – list all scheduled calls
5. `drainFiredCalls` – drain (consume) the fired calls list
6. `canScheduleExactAlarms` – check if exact alarms are permitted (SDK version check)
7. `ringNow` – immediately ring a call (without scheduled alarm)
8. `isPaused` – check if the engine is paused (safety switch)
9. `setPaused` – set/pause the engine safety switch
10. `getPreparedCall` – get the currently configured prepared call JSON
11. `setPreparedCall` – set a new prepared call JSON
12. `ensurePhoneAccountRegistered` – ensure the PhoneAccount is registered with Telecom
13. `getPhoneAccountLabel` – get the labeled phone account name
14. `getDefaultPhoneAccountLabel` – get the default phone account label
15. `getSuggestedPhoneAccountLabel` – get a sanitized suggested label
16. `setPhoneAccountLabel` – set a new phone account label (sanitized)
17. `hasPhoneAccount` – check if a PhoneAccount is registered and enabled
18. `getPhoneAccountStatus` – get status string ("enabled"/"disabled"/"unverified")
19. `invalidatePhoneAccountVerification` – clear the verified flag
20. `getRejectedCallTimestamp` – get timestamp of last rejected call
21. `clearRejectedCallMarker` – clear the rejected call marker
22. `getDanglingCallTimestamp` – get timestamp of last dangling call
23. `clearDanglingCallMarker` – clear the dangling call marker
24. `isDndAccessGranted` – check if DND access is granted (notification policy)

## JS-Visible PanicGesture API (from `dVar.s().put` / `dVar.g`)

1. `isArmed` – check if panic gesture is currently armed/active
2. `setConfigured` – set the configured flag (persists in SharedPreferences "panic-gesture")
3. `arm` – arm the panic gesture (start watching screen transitions)
4. `disarm` – disarm the panic gesture (stop watching)
5. `requestAddTile` – request quick-setings tile addition (SDK >= 33: `U9.f`; SDK < 33: `U9.s` et al.)
6. `onArmedChanged` – event emitted when `isArmed` state changes (`dVar.g("onArmedChanged")`