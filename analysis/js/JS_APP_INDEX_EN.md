[Версия на русском → JS_APP_INDEX.md](JS_APP_INDEX.md)

# JS App Symbol Index

Curated table of app-specific symbols from decompiled Hermes bytecode.
Filtered out React/React Native/Expo/router internals and Hermes runtime boilerplate.

---

## Screens

| Line | Symbol | Role |
|------|--------|------|
| `269024` | `DrawerRouter` | Drawer-based navigation router |
| `269477` | `TabRouter` | Tab-based navigation router |
| `273639` | `EnsureSingleNavigator` | Navigator guard |
| `345772` | `BottomTabs` | Main bottom navigation tabs |
| `372669` | `DefaultNavigator` | Default navigation router |
| `400962` | `CallersListScreen` | List of scheduled/callers |
| `516554` | `BatterySetupScreen` | Battery/setup configuration screen |
| `522984` | `AboutScreen` | About/Info screen |

## Native bridges

| Line | Symbol | Role |
|------|--------|------|
| `17318` | `scheduleCall` | Schedule a call |
| `17338` | `cancelCall` | Cancel a specific call |
| `17354` | `cancelAllCalls` | Cancel all calls |
| `17369` | `getScheduledCalls` | Get all scheduled calls |
| `17388` | `drainFiredCalls` | Drain fired/triggered calls |
| `17488` | `getPreparedCallJson` | Get the prepared call JSON |
| `17508` | `setPreparedCallJson` | Set the prepared call JSON |
| `17524` | `ensurePhoneAccountRegistered` | Ensure phone account is registered |
| `17544` | `getPhoneAccountLabel` | Get phone account label |
| `17564` | `getDefaultPhoneAccountLabel` | Get default phone account label |
| `17584` | `getSuggestedPhoneAccountLabel` | Get suggested phone account label |
| `17604` | `setPhoneAccountLabel` | Set phone account label |
| `17625` | `hasPhoneAccount` | Check if phone account exists |
| `17649` | `getPhoneAccountStatus` | Get phone account status |
| `17673` | `invalidatePhoneAccountVerification` | Invalidate phone account verification |
| `17688` | `getRejectedCallTimestamp` | Get rejected call timestamp |
| `17712` | `clearRejectedCallMarker` | Clear rejected call marker |
| `17727` | `getDanglingCallTimestamp` | Get dangling call timestamp |
| `17790` | `addScheduledCallsListener` | Add listener for scheduled calls |

## Panic Gesture

| Line | Symbol | Role |
|------|--------|------|
| `410324` | `isPanicGestureArmed` | Check if panic gesture is armed |
| `410344` | `addPanicGestureArmedListener` | Listen for armed state changes |
| `410390` | `armPanicGesture` | Arm the panic gesture |
| `410406` | `disarmPanicGesture` | Disarm the panic gesture |
| `410422` | `setPreparedCallConfigured` | Set prepared call configured state |
| `410447` | `requestAddPanicTile` | Request to add panic tile to UI |

## IAP

| Line | Symbol | Role |
|------|--------|------|
| `387611` | `fetchProducts` | Fetch available products |
| `387716` | `getAvailablePurchases` | Get all available purchases/entitlements |
| `388333` | `requestPurchase` | Request a purchase |
| `393501` | `consumePurchaseAndroid` | Consume Android purchase |
| `393579` | `acknowledgePurchaseAndroid` | Acknowledge Android purchase |

## Scheduling/ring

| Line | Symbol | Role |
|------|--------|------|
| `17407` | `canScheduleExactAlarms` | Check if exact alarms can be scheduled |
| `323050` | `getRingDurationSeconds` | Get ring duration in seconds |
| `323093` | `getDefaultRingMode` | Get default ring mode |
| `543372` | `toggleRingModeSection` | Toggle ring mode settings section |
| `543611` | `toggleRingDurationSection` | Toggle ring duration settings section |

## Deep link / scheme

| Line | Symbol | Role |
|------|--------|------|
| `262574` | `setLocationHref` | Set location href |
| `349778` | `resolveHref` | Resolve deep link href |

## IAP/Premium

| Line | Symbol | Role |
|------|--------|------|
| `384901` | `usePremium` | Check/manage premium status |
| `385979` | `usePremiumGate` | Premium gate component |
| `525565` | `PremiumLock` | Premium lock wrapper |

## Misc

| Line | Symbol | Role |
|------|--------|------|
| `217428` | `openSettings` | Open app settings |

---

### Module Context

The decompiled file uses Metro/Hermes module registration patterns:
- `registerSegment` (line 467) registers navigation segments
- Module boundaries can be identified around metro registration patterns
- First ~60 lines are Hermes bootstrap (setting __BUNDLE_START_TIME__, __DEV__, etc.)

### How to jump
Use `sed -n "<line>,+120p" analysis/js/index.android.bundle.decompiled.js`
to view the decompiled code around any symbol's line number.