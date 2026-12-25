[Версия на русском → APP_BEHAVIOR.md](APP_BEHAVIOR.md)

# App Behavior Description

## 1. Navigation / Screens

- **BottomTabsScreen** — Main tab navigator with bottom navigation bar. Route names include tabs for Callers, Schedule, and likely Settings.
- **CallersListScreen** — Lists stored caller profiles. Shows caller name, number, ring mode, duration. Supports adding/editing callers, marking favorites, and deleting callers. Limited to `FREE_MAX_CALLERS` in free version. Can import from device contacts.
- **BatterySetupScreen** — Explains battery optimization requirements. Lists why battery optimization can prevent scheduled calls from ringing. Provides guidance to exclude Self Call from battery optimization (Android 12+). Shows brand-specific warnings (e.g., Huawei extra steps).
- **AboutScreen** — Shows app version, overview of Self Call features, and legal/about information. Uses i18n translations.
- **Paywall / free-vs-full screen** — Gates premium features. Shows "Free vs Full" comparison, premium feature list, and one-time purchase option (`selfcall_premium_lifetime`).
- **Permissions screen** — Explains required and optional permissions: Phone Account, Contacts, Microphone, Storage, Alarms & Reminders, Battery Optimization, Do Not Disturb access.
- **Tips and fixes screen** — Troubleshooting guide for common issues (no call appears, background ring failures, frozen calls, late rings, missing photos).

### Route Navigation Structure (inferred from Hermes module registration)

- `DrawerRouter` — Side drawer with navigation options
- `TabRouter` — Bottom tab navigation
- `DefaultNavigator` — Default navigation router guard
- `EnsureSingleNavigator` — Prevents multiple navigator instances
- Routes map to screen components via Expo router paths: `(tabs)/callers`, `(tabs)/schedule`, `(tabs)/settings`, etc.

## 2. Settings & Defaults

### Ring Duration
- Stored in SyncStorage key `user_config` as JSON: `{ defaultRingDuration: number, ringMode: string, ... }`
- `getRingDurationSeconds()` reads `user_config.defaultRingDuration`
- Free version has limits: calls beyond `FREE_MAX_CALLERS` or delays beyond `MAX_QUICK_CALL_INTERVALS` are gated
- Per-call duration can be adjusted (unlock full version)
- Duration suffix: `"seconds"` (e.g., "30 seconds")

### Default Ring Mode
- Stored in SyncStorage key `user_config.ringMode`
- `getDefaultRingMode()` reads `user_config.ringMode`, validates against `RING_MODES` array
- Default: `'sound'` if missing or invalid
- `RING_MODES` array validates allowed modes (from code: `"sound"` is default, `"vibrate"` and `"silent"` are full-version features)

### Other Settings Defaults
- **Prepared call**: JSON shape `{ callerName, callerNumber, ringMode, ringDuration, audioMessage }`
  - Defaults: `callerName: ""`, `callerNumber: ""`, `ringMode: "sound"`, `ringDuration: 0` (or free limit), `audioMessage: ""`
- **Phone account**: Label derived from SharedPreferences `accountLabel`, falls back to app label, then package name. Sanitized to max 30 chars whitespace collapsed.

### Premium Features Gate (IAP product: `selfcall_premium_lifetime`)
Features requiring premium purchase:
- Unlimited callers (beyond `FREE_MAX_CALLERS`)
- Per-call ring duration adjustment
- Vibrate and silent ring modes
- Exact time scheduling
- Long delays (5+ minutes)
- Custom quick intervals
- Default ring duration change
- Unlimited caller profiles
- Attaching audio files to calls
- Custom quick-interval buttons

## 3. Scheduling UI → Native CallEngine API

### `scheduleCall(uuid, callerName, callerNumber, ringMode, ringDurationSeconds, audioMessageUri)`
- Called from JS with an object containing all 6 fields
- `uuid`: unique identifier string for the call
- `callerName`: string (caller display name)
- `callerNumber`: string (phone number; empty = withhold/private)
- `ringMode`: string from `RING_MODES` (`"sound"`, `"vibrate"`, `"silent"`)
- `ringDurationSeconds`: number of seconds to ring before ending as missed
- `audioMessageUri`: string (URI to audio file; played on call answer)

### `ringNow(uuid, callerName, callerNumber, ringMode, ringDurationSeconds, audioMessageUri)`
- Same argument schema as `scheduleCall`
- Immediately triggers call without AlarmManager delay

### Draining fired calls
- `drainFiredCalls()` — Consumes (removes) the list of recently fired/triggered calls
- Called after a call completes to clear the fired state

### Call object schema passed to native
```
{
  id: uuid,
  callerName: string,
  callerNumber: string,
  ringMode: string,    // "sound" | "vibrate" | "silent"
  ringDurationSeconds: number,
  audioMessage: string // audio URI or empty string
}
```

## 4. Permissions & Setup Flow

### PhoneAccount Setup
- App registers as a Telecom PhoneAccount during initialization
- `ensurePhoneAccountRegistered()` — Ensures PhoneAccount is registered with `Capabilities(2)` (MANAGE_OWN_CALLS)
- Label resolution: checks SharedPreferences `accountLabel` → app label → package name
- Label sanitized to max 30 chars, whitespace collapsed
- Phone account state stored in SharedPreferences `selfcall-account-state`

### Battery Optimization (BatterySetupScreen)
- Why battery: Android aggressively stops background apps to save battery, which can cancel scheduled calls
- Exemption needed for scheduled calls to ring when app is closed
- Provides one-tap setting: "Don't optimize" for Self Call
- Brand-specific guidance (e.g., Huawei: Settings → Battery → App launch → Manage manually + Auto-launch + Secondary launch + Run in background)

### Do Not Disturb (DND) Access
- `isDndAccessGranted()` checks `NotificationManager.isNotificationPolicyAccessGranted()`
- Required for `"Silent"` ring mode — without it, silent calls vibrate instead
- Settings UI: "Do Not Disturb access" with request/revoke flow

### Notification Permissions
- App uses foreground service with notification channel "call-engine" (SDK >= 26)
- Channel importance 0 (hidden on lockscreen)

### Contacts
- `presentContactPickerAsync()` — Picks a contact from device contacts
- Contact read only when picker is opened; only selected contact's name/number/photo saved as caller profile
- Contacts never leave the device
- `DeviceContactPicker` / `ContactAccessButton` UI components

### Overlay / Other Permissions
- May require `SYSTEM_ALERT_WINDOW` for some UI overlays (inferred from permissions section)

## 5. Panic Gesture (Prepared Call)

### Arm/Disarm UI
- `isArmed()` — Checks if panic gesture is currently armed/active
- `arm()` — Starts watching screen transitions
- `disarm()` — Stops watching
- `setConfigured()` — Sets the configured flag (persists in SharedPreferences `panic-gesture` key `"configured"`)
- `requestAddTile()` — Requests quick-settings tile addition (SDK >= 33: `U9.f`; SDK < 33: `U9.s` et al.)

### Gesture Detection
- `PanicGestureService.ScreenOnOffReceiver` tracks screen ON/OFF transitions
- 3 transitions within 1500ms window → gesture triggered
- Minimum 10000ms gap between gesture clusters
- On detection, sends broadcast `com.lalstelf.selfcall.callengine.TRIGGER_PREPARED_CALL`

### PreparedCallReceiver
- Receives `TRIGGER_PREPARED_CALL` broadcast
- Checks safety switch (paused flag from SharedPreferences `panic-gesture` `"configured"`)
- If not paused, calls `telecomManager.addNewIncomingCall(...)` with prepared-call Bundle

### Prepared Call JSON Shape (set/get via `setPreparedCall`/`getPreparedCallJson`)
```
{
  callerName: string,   // e.g., "Jane Doe"
  callerNumber: string, // e.g., "+1 555-0199"
  ringMode: string,     // "sound" | "vibrate" | "silent"
  ringDuration: number, // seconds
  audioMessage: string  // audio URI or empty string
}
```

### Tile Service
- Quick-settings tile for armed/disarmed state
- State: 1 = disarmed, 2 = armed
- Subtitle on SDK >= 29; on SDK >= 34 uses `startActivityAndCollapse`

## 6. IAP / Premium

### Product ID
- `selfcall_premium_lifetime` — One-time lifetime purchase, no subscription

### What's Gated (behind premium paywall)
From `premiumFeatures` object in code:
- Unlimited callers (beyond `FREE_MAX_CALLERS` limit)
- Per-call ring duration adjustment
- Vibrate and silent ring modes
- Exact time scheduling
- Long delays (5+ minutes)
- Custom quick intervals
- Default ring duration change
- Unlimited caller profiles
- Attaching audio files
- Custom quick-interval buttons

### Purchase Flow
- `fetchProducts()` — Request available products from Play Store
- `requestPurchase()` — Initiate purchase flow
- `getAvailablePurchases()` — Check entitlements
- `acknowledgePurchaseAndroid()` — Acknowledge Android purchase
- `consumePurchaseAndroid()` — Consume Android purchase
- `hasActiveSubscriptions()` — Check for active subscriptions
- Purchase restored via `restore` action in paywall UI

### Paywall Reason Strings (from `premiumFeatures` i18n)
- `queueLimit`: "You already have {{max, number}} scheduled calls waiting..."
- `attachAudio`: "Attaching an audio file is a full-version feature..."
- `ringModes`: "The Vibrate and Silent ring modes are full-version features."
- `ringDuration`: "Choosing how long a call rings is a full-version feature."
- `exactTime`: "Scheduling a call for an exact date and time is a full-version feature."
- `longDelays`: "Delays of 5 minutes or longer are a full-version feature."
- `quickIntervals`: "Customizing the quick-interval buttons is a full-version feature."
- `defaultRingDuration`: "Changing the default ring duration is a full-version feature."
- `callerLimit`: "The free version holds up to {{max, number}} caller profiles..."

### Purchase UI Screens
- `PaywallScreen` — Main premium purchase screen
- `ManageCallerScreen` — Shows paywall when free limit exceeded
- `FreeVsFull` comparison screen

## 7. Contacts

### Contact Picker Integration
- `presentContactPickerAsync()` — System contact picker UI
- `_presentContactPickerAsync()` — Internal wrapper
- `ContactAccessButton` / `DeviceContactPicker` — UI components
- When a contact is selected:
  - Name, number, and photo are extracted
  - Saved as a caller profile in the app's store
  - Photo appears on the incoming call screen (if contact is saved in device contacts with matching number)
  - Number and name can be edited in the CallersListScreen, but contacts-sourced callers show "This caller comes from your device contacts, so its name and number can't be edited here"

### Contact Usage in Fake Calls
- Selected contact's name becomes the `callerName`
- Selected contact's number becomes the `callerNumber`
- If contact has a photo and is saved in device contacts with the same number, Android's Telecom system displays the photo on the call screen
- Purely fake caller profiles (not from contacts) never show photos on the call screen

## 8. Localization

### i18n Solution
- Uses `initReactI18next` (from Hermes string table: `'initReactI18next'`, `'getLocales'`)
- `useTranslation` hook for translating UI components
- Translations stored as JSON resource objects in the bundled code

### Translation Categories (from FEATURES.md and decompiled code)
The app has extensive translations for:
- Screen titles and section headers
- Caller management (add, edit, delete, favorite)
- Permissions explanations
- Paywall and purchase UI
- How it works walkthrough
- Privacy policy
- Bug reporting
- Tips and fixes
- About screen

### Language Detection
- `getLocales()` — Gets device locales
- App picks user's preferred language from device settings
- Falls back to English if no translation available

### Translation JSON Objects
Extracted from the code, the app defines many translation categories as JavaScript objects keyed by i18n namespace, including:
- `callers`, `manageCaller`, `paywall`, `tips`, `about`, `privacy`, `permissions`, `freeVsFull`, `scheduleCall`, and many more

## 9. Network Calls / Remote URLs / Storage Keys

### No Network Calls / Analytics
- **Explicitly stated**: "The app contains no analytics, no advertising SDKs, and no crash reporting. Nothing about you or your usage is collected or transmitted."
- No `baseURL`, API endpoints, or remote config URLs found in the decompiled bundle
- The app is fully local — all data stored on device only

### Storage Keys (AsyncStorage / SyncStorage / MMKV)

**SyncStorage** (Hermes-backed persistent storage):
- `user_config` — JSON with `defaultRingDuration`, `ringMode`, and other settings
- `scheduled` — Scheduled calls JSON array (via `p290u8/i.java` CallEngineState)
- `fired` — Fired calls JSON array
- `paused` — Paused safety switch flag

**SharedPreferences** (native-side):
- `selfcall-account-state` — Phone account verification state (`verifiedEnabled`, `legacyAccountRetired`)
- `selfcall-call-engine` — Scheduled/fired calls, paused flag
- `selfcall-call-watchdog` — In-flight tracking (`inFlightSince`)
- `panic-gesture` — Configured flag, armed state

**Inferred AsyncStorage keys** (from React Native patterns):
- `_subscriptions` — Subscription status
- Other keys for caller profiles and settings

### Deep Link / Scheme
- `selfcall` / `exp+selfcall` — Deep link scheme
- Used for routing to specific screens (e.g., scheduling, paywall)
- `setLocationHref` / `resolveHref` — Handle deep link navigation