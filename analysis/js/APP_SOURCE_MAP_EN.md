[Версия на русском → APP_SOURCE_MAP.md](APP_SOURCE_MAP.md)

# App Source Path Reconstruction

## Guessed Original Project Tree (from Hermes HBC string table)

The decompiled Hermes bytecode embeds Metro bundle module paths. The following paths were extracted from `analysis/js/hbc_strings.txt` and are assumed to belong to the app (not node_modules):

```
./(tabs)/_layout.jsx
./(tabs)/callers.tsx
./(tabs)/index.tsx
./(tabs)/more.tsx
./(tabs)/recent-calls.tsx
./(tabs)/simulate-call-placeholder.tsx
./_layout.tsx
./about.tsx
./free-vs-full.tsx
./how-it-works.tsx
./manage-caller.tsx
./paywall.tsx
./permissions.tsx
./privacy.tsx
./report-bug.tsx
./schedule-call.tsx
./settings.tsx
./tips-and-fixes.tsx
```

### Inferred Project Structure

Based on the path patterns and the FEATURES.md screen list, the original React Native/Expo project likely had this tree:

```
src/
  app/
    (tabs)/
      _layout.jsx          ← tab navigator layout
      callers.tsx          ← CallersListScreen
      index.tsx            ← main tab entry point
      more.tsx             ← extra settings/screen
      recent-calls.tsx     ← recent calls history
      simulate-call-placeholder.tsx
    about.tsx              ← AboutScreen
    free-vs-full.tsx       ← Paywall/IAP screen
    how-it-works.tsx       ← How it works screen
    manage-caller.tsx      ← Manage caller editing
    permissions.tsx        ← Permissions setup screen
    privacy.tsx            ← Privacy policy screen
    report-bug.tsx         ← Report bug screen
    schedule-call.tsx      ← Schedule call screen
    settings.tsx           ← Settings screen (ring duration, mode, etc.)
    tips-and-fixes.tsx     ← Tips and fixes screen
  components/              ← (not explicitly found, but UI components would exist)
  screens/                 ← Screen components ( AboutScreen, BatterySetupScreen, etc.)
  store/                   ← Zustand/Redux store (if used)
  contexts/                ← React contexts (PhoneAccount, CallEngine, etc.)
  i18n/                    ← Locale files
  assets/                  ← Static assets (audio, icons)
```

### Notable String Keys (AsyncStorage / defaults)

From `getRingDurationSeconds` and `getDefaultRingMode` (lines 323050-323200 in decompiled JS):

- **SyncStorage key `user_config`**: JSON string stored in Hermes SyncStorage containing app settings
  - `defaultRingDuration`: number (seconds), free version has limits
  - `ringMode`: string, one of `RING_MODES` array values, defaults to `'sound'`
  - Other config fields for premium feature gating

- **Free version limits** (from `premiumFeatures` paywall reasons):
  - `FREE_MAX_CALLERS`: maximum number of caller profiles in free version
  - `MAX_QUICK_CALL_INTERVALS`: maximum quick scheduling intervals (e.g., 10 minutes ahead)

- **AsyncStorage / MMKV / SecureStore keys** (inferred from FEATURES.md storage section):
  - `_subscriptions`: subscription storage key
  - `syncAllStatuses`: sync all statuses
  - `syncAccountStateWithRetry`: sync account state with retry
  - `user_config`: (see above, stored in SyncStorage)
  - `scheduled`: scheduled calls JSON array (via `p290u8/i.java` CallEngineState)
  - `fired`: fired calls JSON array
  - `paused`: paused flag

- **Telecom Bundle extras keys** (from NATIVE_FLOW.md/MAPPING.md):
  - `com.lalstelf.selfcall.CALL_UUID`
  - `com.lalstelf.selfcall.CALLER_NAME`
  - `com.lalstelf.selfcall.RING_MODE`
  - `com.lalstelf.selfcall.RING_TIMEOUT_MS`
  - `com.lalstelf.selfcall.AUDIO_MESSAGE`