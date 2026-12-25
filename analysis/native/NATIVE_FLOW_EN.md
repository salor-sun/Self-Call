[Версия на русском → NATIVE_FLOW.md](NATIVE_FLOW.md)

# NATIVE_FLOW.md – Native Call Flow Description

## Overview
This document describes the end-to-end native call flow of the SelfCall app, from phone account registration through Telecom connection, ring audio, and panic gesture triggering. All string constants (intent actions, extras keys, SharedPreferences names) are quoted verbatim.

---

## 1. PhoneAccount Registration & MANAGE_OWN_CALLS

| Step | Description |
|---|---|
| **Initial registration** | `PhoneAccountStateManager.f()` (`n.java:113-111`) builds a `PhoneAccount` via `PhoneAccount.Builder(g(context), strJ)` with `setCapabilities(2)`, address `tel:account@selfcall`, supported URI scheme `tel`, short description = label, icon from resource `o.f43561b`. Then `TelecomManager.registerPhoneAccount()` is called. |
| **Label resolution** | `PhoneAccountStateManager.j()` first checks SharedPreferences `accountLabel`, falls back to `b(context)` (application label), then `e(context)` (package name). `PhoneAccountStateManager.o()` sanitizes the label by collapsing whitespace to max 30 chars and only stores it if non‑empty and different from current. |
| **MANAGE_OWN_CALLS** | The PhoneAccount is registered with `Capabilities(2)` which corresponds to `android.telecom.Capability.MANAGE_OWN_CALLS`. This allows the app to create and manage its own calls via `TelecomManager.addNewIncomingCall()`. |
| **Legacy cleanup** | `PhoneAccountStateManager.n()` (`n.java:62-67`) checks for a legacy `io.wazo.callkeep.VoiceConnectionService` account and unregisters it, marking it `legacyAccountRetired = true` in SharedPreferences. |
| **Status checks** | `PhoneAccountStateManager.h()` (`n.java:118-129`) reads `verifiedEnabled` from SharedPreferences or checks via `TelecomManager.getPhoneAccount(g(context)).isEnabled()`. `PhoneAccountStateManager.k()` (`n.java:155-173`) returns `null` on `SecurityException`, `false` if no TelecomManager or no support, otherwise the enabled flag. |

---

## 2. ringNow / scheduleCall Flow

| Step | Description | Constants |
|---|---|---|
| **Module registration** | `CallEngineModule.d()` (`e.java:496-677`) registers methods via `dVar.s().put()`: `scheduleCall`, `ringNow`, `cancelCall`, etc. | — |
| **scheduleCall (JS → native)** | JS calls `scheduleCall(uuid, callerName, callerNumber, ringMode, ringDurationSeconds, audioMessageUri)`. The `dVar.s().put("scheduleCall", ...)` registers the method. Internally it creates a `q` RingParams object and an `H` startup action. | — |
| **ringNow (JS → native)** | JS calls `ringNow(uuid, callerName, callerNumber, ringMode, ringDurationSeconds, audioMessageUri)`. Registered via `dVar.s().put("ringNow", ...)`. Triggers immediate call setup without an AlarmManager delay. | — |
| **Alarm scheduling** | When `j10 > 0` (ring timeout from extras), `CallConnectionService.onCreateIncomingConnection` (`CallConnectionService.java:160-167`) posts a `Handler(Looper.getMainLooper()).postDelayed(runnable, j10)` that calls `CallAlarmScheduler.d(mVar, string)` after the timeout. | — |
| **AlarmReceiver** | Receives action `com.lalstelf.selfcall.callengine.FIRE` (from `h.java:67`). `AlarmReceiver.onReceive()` (`AlarmReceiver.java:38`) looks up the call JSON via `i.j(context, stringExtra)`, then calls `i.b(context, jSONObject)` to re‑arm ringing (play audio via `d.f43507a.b(context, f.f43542a.h(jSONObject))`). | `FIRE` |
| **Inexact fallback** | If exact alarms are not permitted (`h.java:70-77`: `c(context)` checks `Build.VERSION.SDK_INT < 31 || a(context).canScheduleExactAlarms()`), the alarm is scheduled with `alarmManagerA.setAndAllowWhileIdle(0, j10, pendingIntentG)` instead of `setExactAndAllowWhileIdle`. | — |
| **Boot rescheduling** | `BootReceiver.onReceive()` (`BootReceiver.java:19-35`) checks for `android.intent.action.BOOT_COMPLETED` and calls `h.f43543a.h(context)` to re‑arm all pending scheduled calls by iterating stored call JSONs and re‑arming their alarms. | `android.intent.action.BOOT_COMPLETED` |

---

## 3. Telecom Incoming Call Creation

| Step | Description | Constants |
|---|---|---|
| **Bundle extras** | In `CallConnectionService.onCreateIncomingConnection()` (`CallConnectionService.java:118-168`), the `ConnectionRequest` extras are read: | |
| - `com.lalstelf.selfcall.CALL_UUID` (`CallConnectionService.java:125`) | UUID string; if null, generates `UUID.randomUUID().toString()`. | `CALL_UUID` |
| - `com.lalstelf.selfcall.CALLER_NAME` (`CallConnectionService.java:130`) | Caller name string; defaults to `""` if null. | `CALLER_NAME` |
| - `com.lalstelf.selfcall.RING_MODE` (`CallConnectionService.java:135`) | Ring mode string; defaults to `"sound"` if null. | `RING_MODE` |
| - `com.lalstelf.selfcall.RING_TIMEOUT_MS` (`CallConnectionService.java:139`) | Long value (seconds * 1000); used for alarm timeout. | `RING_TIMEOUT_MS` |
| - `com.lalstelf.selfcall.AUDIO_MESSAGE` (`CallConnectionService.java:140`) | Audio message URI string. | `AUDIO_MESSAGE` |
| **Address resolution** | If `request.getAddress()` has a scheme‑specific part (e.g., "withheld" number), it's extracted as `str`; otherwise `""`. The `i10` flag for `setCallerDisplayName` is `2` if withheld (hidden), `1` otherwise. | — |
| **CallConnection creation** | New `CallConnection(mVar = new CallConnection(this, string, string4))` is created with UUID and audio message. `mVar.setConnectionCapabilities(66)` (audio + video). `mVar.setRinging()` sets the call state to ringing. `mVar.setCallerDisplayName(string2, i10)` sets the display name with hidden flag. `mVar.setAddress(Uri.fromParts("tel", str, null), i10)` sets the address. | — |
| **Foreground service** | `e()` (`CallConnectionService.java:72-94`) creates a `NotificationChannel` "call-engine" (SDK >= 26) and starts foreground service with category "service", icon `p.f43562a`, title `r.f43563b`, and a pending intent to launch the main activity. | `call-engine` channel |
| **Ringer mode override** | `u.f43572a.d(this, string3)` (`CallConnectionService.java:159`) calls `CallAudioRinger.d(context, "vibrate"/"silent"`)` which overrides the system ringer mode via `AudioManager.setRingerMode()`, respecting DND access. | — |
| **Ring timeout handler** | `CallConnectionService.d(mVar, string)` (`CallConnectionService.java:59-70`) is called after `j10` ms. It checks `mVar.getState()` — if not already in state 4 (disconnected) or 6 (already ended), it calls `mVar.c()` (disconnect) and logs "ring timeout — ending X as missed". | — |

---

## 4. Connection Lifecycle in CallConnection (m.java)

| Method | Behavior | Cause/Constant |
|---|---|---|
| **onAnswer (int)** | Calls `e()`: sets connection capabilities (`| 1` = accept), sets audio mode VoIP, sets call active, starts `CallAudioRinger` (audio message playback), and sets up completion listener. | — |
| **onAnswer ()** | Same as `onAnswer(int)` — the no‑arg overload. | — |
| **onReject ()** | Calls `d(6)`: disconnects with cause `DisconnectCause.REJECTED`. | — |
| **onReject (int)** / **onReject (String)** | Same — disconnect with cause 6. | — |
| **onHold ()** | Sets `f43557f = true`, logs, calls `setOnHold()`, pauses audio message (`u.e()`). | — |
| **onUnhold ()** | Sets `f43557f = false`, logs. If audio message finished (`f43558g`), defers hang‑up; otherwise resumes audio (`u.g()`). | — |
| **c ()** (public) | Calls `d(5)`: disconnects with cause 5 (missed/ended). | — |
| **onAbort ()** | Calls `d(6)`: disconnects with cause 6. | — |
| **d (int cause)** | Sets `f43556e = true`, calls `setDisconnected(new DisconnectCause(cause))`, calls `service.c(uuid)` (CallConnectionService.onConnectionEnded), calls `destroy()`. Logs `"call {uuid} ended, cause={cause}"`. | cause: 5=missed, 6=rejected/abort, 3=timeout, 5=manual end |
| **h ()** | Posts a `Handler(Looper.getMainLooper()).postDelayed(runnable, 1500L)` that calls `i(this)` → `d(3)` (timeout disconnect) after 1.5s if still on hold. | 1500L hold timeout |

---

## 5. Ring Audio (CallAudioRinger / u.java)

| Method | Description | Constants/Behaviors |
|---|---|---|
| **d (context, requestedMode)** | Main entry from `CallConnectionService.onCreateIncomingConnection` (`CallConnectionService.java:159`) and `CallAudioRinger.f()` (restore). | |
| - `"vibrate"` → ringer mode = `RINGER_MODE_VIBRANT` (1) | `n.c(str, "vibrate")` check (`u.java:58-59`). |
| - `"silent"` → ringer mode = `RINGER_MODE_SILENT` (0) | `n.c(str, "silent")` check (`u.java:62-63`). |
| - Otherwise returns early (no action). | If neither vibrate nor silent, returns. |
| - DND check: `com.lalstelf.selfcall.callengine.a.f33203a.c(context)` (`CallConnectionService.java:65`) | `a.c()` checks `NotificationManager.isNotificationPolicyAccessGranted()`. If DND not granted and mode would be silent, logs `"no DND access, silent ring degraded to vibrate"` and sets mode to vibrate instead. |
| - `audioManager.setRingerMode(i11)` | Overrides ringer mode; saves previous mode in `f43573b` for later restore. |
| **f (context)** | Restores saved ringer mode: sets `AudioManager.setRingerMode(i10)` where `i10 = f43573b` (previous mode), then clears `f43573b = -1`. | |
| **g ()** | Resumes paused MediaPlayer (if previously paused). | |
| **h (context, str, aVar)** | Creates a new `MediaPlayer`, sets `AudioAttributes.USAGE_ASSISTANCE_ASSISTANCE_SPEECH` (usage 2), `CONTENT_TYPE_SONIFICATION` (type 1). Sets data source from `str` (audio URI). Sets `looping=false`, `OnPreparedListener` → `i(mediaPlayer)` (start), `OnErrorListener` → `j(mediaPlayer, code, code)` (log error), `OnCompletionListener` → `k(aVar, mediaPlayer)` (invoke callback). Calls `prepareAsync()`. Stores player in `f43574c`. | |
| **l ()** | Stops and releases the MediaPlayer, sets `f43574c = null`. Handles `Throwable` silently. | |
| **e ()** | Logs pause state of MediaPlayer. | |
| **k (service, mediaPlayer)** | If `f43574c == mediaPlayer`, logs "audio message finished" and invokes the `aVar` callback. | |

---

## 6. Panic Gesture Flow

| Step | Description | Constants |
|---|---|---|
| **Screen transition tracking** | `PanicGestureService.ScreenOnOffReceiver` (`PanicGestureService.java:110-129`) receives `android.intent.action.SCREEN_ON` and `android.intent.action.SCREEN_OFF`. For each transition, it checks if `elapsedRealtime - lastTransitionAt <= 1500` (1.5s). If so, increments `transitionCount`. When `transitionCount >= 3` within the 1500ms window, the gesture is triggered. | `1500` (ms), `10000` (ms min gap between gesture clusters) |
| **Trigger** | `j()` (`PanicGestureService.java:133-141`) sends broadcast `com.lalstelf.selfcall.callengine.TRIGGER_PREPARED_CALL` with component name set to `PreparedCallReceiver`. | `TRIGGER_PREPARED_CALL` |
| **PreparedCallReceiver** | Receives `TRIGGER_PREPARED_CALL` (`PreparedCallReceiver.java:19`). Calls `d.f43507a.c(context)` (check safety switch via `i.e(context)` → paused flag). If not paused, calls `d.a(context)` which calls `d.b(context, q)` → `telecomManager.addNewIncomingCall(...)` with prepared-call Bundle (delay, ringDuration, ringMode, audioMessage). | |
| **Armed/disarmed state** | `PanicGestureService.Companion.c()` reads SharedPreferences `"panic-gesture"` key `"configured"`. `h(context, boolean)` writes it. `g(Function1)` sets the callback `f33206w` that emits `onArmedChanged` event via `a.j("onArmedChanged", ...)`. | `onArmedChanged` |
| **Tile service** | `PanicTileService.onClick()` toggles armed state via `PanicGestureService.INSTANCE`. `d(boolean)` updates the quick‑settings tile state (state 2 = armed, 1 = not armed). Tile is only available on SDK >= 29 (`qsTile.setSubtitle` on SDK >= 29). On SDK >= 34, `startActivityAndCollapse` is used; otherwise `startActivityAndCollapse` with older API. `requestAddTile` (`PanicGestureModule.d()`) requests tile addition via `p304v8.b.a(context.getSystemService(p304v8.a.a())).requestAddTileService(...)` — only on SDK >= 33 (`n.c(action, "android.intent.action.SCREEN_ON") || n.c(action, "android.intent.action.SCREEN_OFF")` check includes `Build.VERSION.SDK_INT < 33` guard). | `requestAddTile`, `i.f44619a` (channel name), `i.f44620b` (disarm intent action), `i.f44621c`, `i.f44622d`, `i.f44623e`, `i.f44624f` (subtitle strings) |
| **DISARM intent** | `PanicGestureService.onStartCommand` checks for action `com.lalstelf.selfcall.panicgesture.DISARM`. `PanicGestureService.class`.setAction("com.lalstelf.selfcall.panicgesture.DISARM")`. Stops the service via `stopSelf()`. | `DISARM` |

---

## 7. Broadcast Receivers and Intent Actions

| Receiver | Action | Purpose |
|---|---|---|
| **AlarmReceiver** | `com.lalstelf.selfcall.callengine.FIRE` | Re‑rings a scheduled call when the alarm expires. |
| **BootReceiver** | `android.intent.action.BOOT_COMPLETED` | Re‑arms all pending scheduled alarms after device restart. |
| **PreparedCallReceiver** | `com.lalstelf.selfcall.callengine.TRIGGER_PREPARED_CALL` | Triggers the prepared-call flow (from panic gesture or manual). |
| **ScreenOnOffReceiver** (inner class) | `android.intent.action.SCREEN_ON`, `android.intent.action.SCREEN_OFF` | Tracks 3 screen transitions within 1500ms for panic gesture trigger. |
| **PanicGestureService.DISARM** | `com.lalstelf.selfcall.panicgesture.DISARM` | Stops PanicGestureService via intent filter. |

---

## 8. Foreground Service / Notification Channels

| Channel | ID | Description | SDK |
|---|---|---|---|
| **call-engine** | — | Foreground service channel for active calls. Icon `p.f43562a`, title `r.f43563b`, lockscreen visibility 0. | >= 26 |
| **panic-gesture** | — | Channel for panic gesture notifications. Importance 2, `p304v8.h.f44618a` icon. | >= 26 |
| **Quick‑settings tile** | — | Tile state: 1 = disarmed, 2 = armed. Subtitle on SDK >= 29; on SDK >= 34, `startActivityAndCollapse` with pending intent. | >= 29 (subtitle), >= 34 (new API) |

---

## Summary of Key String Constants

| Category | Constant | Value | Usage |
|---|---|---|---|
| **Intent actions** | `FIRE` | `com.lalstelf.selfcall.callengine.FIRE` | AlarmReceiver trigger |
| | `TRIGGER_PREPARED_CALL` | `com.lalstelf.selfcall.callengine.TRIGGER_PREPARED_CALL` | Panic gesture + PreparedCallReceiver |
| | `DISARM` | `com.lalstelf.selfcall.panicgesture.DISARM` | PanicGestureService stop |
| | `BOOT_COMPLETED` | `android.intent.action.BOOT_COMPLETED` | BootReceiver |
| | `SCREEN_ON` | `android.intent.action.SCREEN_ON` | Panic gesture tracking |
| | `SCREEN_OFF` | `android.intent.action.SCREEN_OFF` | Panic gesture tracking |
| **Extras keys** | `CALL_UUID` | `com.lalstelf.selfcall.CALL_UUID` | Call UUID in Bundle |
| | `CALLER_NAME` | `com.lalstelf.selfcall.CALLER_NAME` | Caller name |
| | `RING_MODE` | `com.lalstelf.selfcall.RING_MODE` | "sound"/"vibrate"/"silent" |
| | `RING_TIMEOUT_MS` | `com.lalstelf.selfcall.RING_TIMEOUT_MS` | Long timeout |
| | `AUDIO_MESSAGE` | `com.lalstelf.selfcall.AUDIO_MESSAGE` | Audio URI |
| **SharedPreferences names** | `selfcall-account-state` | `selfcall-account-state` | Phone account state |
| | `selfcall-call-engine` | `selfcall-call-engine` | Scheduled/fired calls, paused flag |
| | `selfcall-call-watchdog` | `selfcall-call-watchdog` | In‑flight tracking |
| | `panic-gesture` | `panic-gesture` | Configured flag, armed state |
| **Notification channels** | `call-engine` | `call-engine` | Foreground service |
| | `panic-gesture` | `panic-gesture` | Panic gesture notifications |
| **Resource IDs (p304v8)** | `f44618a` | `2131231157` | StatusBar drawable id |
| | `f44625g` | `2131886122` | String resource for requestAddTile |
| | `f44619a` | `2131231157` (same as f44618a?) | Panic gesture channel name string |
| | `f44620b` | — | Disarm intent extra string |
| | `f44621c` | — | Notification title string |
| | `f44622d` | — | Notification text string |
| | `f44623e` | — | Tile subtitle (armed) |
| | `f44624f` | — | Tile subtitle (not armed) |
| **SDK checks** | `Build.VERSION.SDK_INT < 31` | — | Exact alarm permission |
| | `Build.VERSION.SDK_INT < 33` | — | requestAddTile availability |
| | `Build.VERSION.SDK_INT >= 34` | — | New tile API |
| | `Build.VERSION.SDK_INT >= 29` | — | qsTile.setSubtitle, notification channels |