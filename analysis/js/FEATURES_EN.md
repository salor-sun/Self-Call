[Версия на русском → FEATURES.md](FEATURES.md)

# SelfCall App - Features Analysis

**Decompiled from:** Hermes Bytecode version 96 (HBC), `source/resources/assets/index.android.bundle`
**Decompiler:** `hbc-decompiler` (hermes-dec Python package)
**Beautified with:** `js-beautify`
**Total strings extracted:** 9,103 unique strings from Hermes string table
**Output files:**
- `analysis/js/index.android.bundle.decompiled.js` (2.2 MB, 561,838 lines)
- `analysis/js/index.android.bundle.pretty.js` (32.2 MB, beautified)
- `analysis/js/hbc_strings.txt` (148 KB, 124,511 lines)

---

## Screens / Navigation Routes / Component Names

- `AboutScreen` - About/Info screen
- `BottomTabsScreen` - Main bottom navigation tabs
- `BatterySetupScreen` - Battery/setup configuration screen
- `CallsProvider` - Context provider for call management
- `CallersListScreen` - List of scheduled/callers
- `DefaultNavigator` - Default navigation router
- `EnsureSingleNavigator` - Navigator guard
- `BaseExpoRouterLink` - Router link base component
- `DrawerRouter` - Drawer-based navigation router
- `TabRouter` - Tab-based navigation router
- `pushTransition` - Push transition animation
- `entangleTransitions` - Transition entanglement
- `startTransition` - Start React transition
- `appendInternalExpoRouterParams` - Append Expo router params
- `convertRouteNodeToScreen` - Convert route node to screen
- `createPathConfigForScreens` - Create path config for screens
- `createPathConfigForStaticNavigation` - Create path config for static navigation

---

## Call Engine JS API Usage

### Core call scheduling/cancellation methods:
- `scheduleCall` - Schedule a call
- `cancelCall` - Cancel a specific call
- `cancelAllCalls` - Cancel all calls
- `getScheduledCalls` - Get all scheduled calls
- `drainFiredCalls` - Drain fired/triggered calls
- `canScheduleExactAlarms` - Check if exact alarms can be scheduled
- `clearScheduledCalls` - Clear scheduled calls

### Call state/query methods:
- `getPreparedCallJson` - Get the prepared call JSON
- `setPreparedCallJson` - Set the prepared call JSON
- `getRejectedCallTimestamp` - Get rejected call timestamp
- `clearRejectedCallMarker` - Clear rejected call marker
- `getDanglingCallTimestamp` - Get dangling call timestamp
- `clearDanglingCallTimestamp` - Clear dangling call timestamp

### Listener:
- `addScheduledCallsListener` - Add listener for scheduled calls

### Utility functions:
- `reduceToSingleString` - Reduce values to single string
- `isString` - Check if value is string
- `objectToString` - Convert object to string
- `stringifySafe` - Safe stringify with limits

### Native module call infrastructure:
- `callNativeSyncHook` - Call native sync hook
- `processCallbacks` - Process callbacks queue
- `enqueueNativeCall` - Enqueue native call
- `setReactNativeMicrotasksCallback` - Set RN microtasks callback
- `__callReactNativeMicrotasks` - Internal RN microtasks
- `__callFunction` - Internal function caller
- `__invokeCallback` - Invoke callback
- `registerCallableModule` - Register a callable module
- `registerLazyCallableModule` - Register a lazy callable module
- `codePointsToString` - Convert code points to string
- `convertCallbackFunction` - Convert callback function

---

## Panic Gesture JS Usage

### Arm/disarm state:
- `isPanicGestureArmed` - Check if panic gesture is armed
- `armPanicGesture` - Arm the panic gesture
- `disarmPanicGesture` - Disarm the panic gesture

### Listener/notification:
- `addPanicGestureArmedListener` - Listen for armed state changes

### Configuration:
- `setPreparedCallConfigured` - Set prepared call configured state
- `requestAddPanicTile` - Request to add panic tile to UI
- `requestAddTile` - Request to add a tile

### Gesture state management:
- `_initializeGestureState` - Initialize gesture state
- `_updateGestureStateOnMove` - Update gesture state on move
- `onGestureCancel` - Handle gesture cancel

### Layout animation configuration:
- `configure` - Configure gesture
- `configureNext` - Configure next layout animation
- `configureNextLayoutAnimation` - Configure next layout animation
- `configureLayoutAnimationBatch` - Batch layout animation configuration
- `_configureLayoutAnimation` - Internal layout animation config
- `_configureSharedTransition` - Configure shared transition

---

## Phone Account / Contacts Integration

### Phone account methods:
- `ensurePhoneAccountRegistered` - Ensure phone account is registered
- `getPhoneAccountLabel` - Get phone account label
- `getDefaultPhoneAccountLabel` - Get default phone account label
- `getSuggestedPhoneAccountLabel` - Get suggested phone account label
- `setPhoneAccountLabel` - Set phone account label
- `hasPhoneAccount` - Check if phone account exists
- `getPhoneAccountStatus` - Get phone account status
- `invalidatePhoneAccountVerification` - Invalidate phone account verification

### Phone account status monitoring:
- `readPhoneAccountEnabled` - Read if phone account is enabled
- `readPhoneAccountStatus` - Read phone account status
- `pollPhoneAccountStatus` - Poll phone account status
- `_pollPhoneAccountStatus` - Internal poll phone account status
- `subscribePhoneAccountStatus` - Subscribe to phone account status changes

### Contacts/picker integration:
- `presentContactPickerAsync` - Present contact picker
- `_presentContactPickerAsync` - Internal present contact picker
- `ContactAccessButton` - Contact access UI component
- `DeviceContactPicker` - Device contact picker
- `_addContactAsync` - Add contact asynchronously
- `addContactAsync` - Add contact
- `_removeContactAsync` - Remove contact asynchronously
- `removeContactAsync` - Remove contact
- `_presentAccessPickerAsync` - Present access picker
- `presentAccessPickerAsync` - Present access picker

---

## In-App Purchase (IAP) Features

### Product/catalog methods:
- `fetchProducts` - Fetch available products
- `getAvailablePurchases` - Get all available purchases/entitlements
- `requestPurchase` - Request a purchase
- `normalizeProductType` - Normalize product type
- `normalizePurchasePlatform` - Normalize purchase platform
- `normalizePurchaseArray` - Normalize purchase array

### Purchase lifecycle:
- `purchaseUpdatedListener` - Listen for purchase updates
- `purchaseErrorListener` - Listen for purchase errors
- `promotedProductListenerIOS` - Listen for promoted product changes (iOS)
- `acknowledgePurchaseAndroid` - Acknowledge Android purchase
- `consumePurchaseAndroid` - Consume Android purchase

### Error handling:
- `invokeNativeWithPurchaseError` - Invoke native with purchase error
- `createPurchaseError` - Create purchase error
- `createPurchaseErrorFromNativeException` - Create error from native exception
- `createPurchaseErrorFromPlatform` - Create error from platform

### Subscriptions/entitlements:
- `_clearSubscriptions` - Clear subscriptions (internal)
- `_subscriptions` - Subscriptions store
- `entitlements` - User entitlements
- `currentEntitlementIOS` - Current iOS entitlement
- `hasActiveSubscriptions` - Check for active subscriptions
- `subscriptionStatusIOS` - iOS subscription status
- `showManageSubscriptionsIOS` - Show manage subscriptions UI (iOS)
- `finalizePurchase` - Finalize a purchase (implicit from context)

### Android-specific:
- `deepLinkToSubscriptionsAndroid` - Deep link to subscriptions (Android)
- `deepLinkToSubscriptions` - Deep link to subscriptions (generic)
- `deepLinkToSubscriptionsIOS` - Deep link to subscriptions (iOS)

---

## Scheduling/Timeout/Ring Mode Audio Options

### Ring duration/mode:
- `getRingDurationSeconds` - Get ring duration in seconds
- `toggleRingDurationSection` - Toggle ring duration settings section
- `toggleRingModeSection` - Toggle ring mode settings section
- `getDefaultRingMode` - Get default ring mode

### Alarm/scheduling:
- `canScheduleExactAlarms` - Check exact alarm availability
- `cancelAllLocalNotifications` - Cancel all local notifications
- `_ringVerificationCall` - Internal ring verification call
- `ringVerificationCall` - Ring verification call
- `scheduleTaskForRootDuringMicrotask` - Schedule task during RN microtask

### Notification management:
- `cancelHeadlessTask` - Cancel headless task

---

## Remote Config / Network Endpoints (URLs)

### Config management:
- `baseURL` - Base API endpoint URL
- `checkConfig` - Check configuration validity
- `checkForDuplicatedConfigs` - Check for duplicated configs
- `checkIfConfigIsValid` - Check if config is valid
- `createConfig` - Create config object
- `createConfigItem` - Create config item
- `createNormalizedConfigItem` - Create normalized config item
- `createNormalizedConfigs` - Create normalized configs
- `configRegExp` - Config regex pattern
- `chooseConfig` - Choose from available configs
- `checkScheduledUpdateOrContext` - Check for scheduled update or context

### Network/href utilities:
- `getHrefState` - Get current href state
- `getPathWithDefaults` - Get path with defaults
- `getBlobUrlPrefix` - Get blob URL prefix
- `setLocationHref` - Set location href
- `resolveHref` - Resolve href
- `resolveHrefStringWithSegments` - Resolve href with segments
- `setLocationHref` - Set location href
- `useUnstableGlobalHref` - Use unstable global href hook
- `routeHref` - Route href utility
- `buildHref` - Build href (from Expo router)
- `useBuildHref` - Use build href hook
- `useHrefAttrs` - Use href attrs hook

---

## Storage Keys

- `_subscriptions` - Subscription storage key
- `syncAllStatuses` - Sync all statuses
- `syncAccountStateWithRetry` - Sync account state with retry
- `_clearSubscriptions` - Internal clear subscriptions

---

## Deep Link Scheme `selfcall`

### Scheme-related strings (from HBC string table):
- `BLOB_URI_SCHEME` - Blob URI scheme identifier
- `scheme` - Generic scheme term
- `parse scheme start` - Parse scheme start
- `parse scheme` - Parse scheme
- `parse no scheme` - Parse no scheme

### Deep link functions:
- `deepLinkToSubscriptions` - Deep link to subscriptions
- `deepLinkToSubscriptionsIOS` - Deep link to subscriptions (iOS)
- `deepLinkToSubscriptionsAndroid` - Deep link to subscriptions (Android)
- `getHrefState` - Get href state for deep linking
- `resolveHref` - Resolve deep link href
- `resolveHrefStringWithSegments` - Resolve href with path segments
- `setLocationHref` - Set location via deep link
- `useUnstableGlobalHref` - Unstable global href hook
- `routeHref` - Route href utility

---

## Expo Modules Used

- `isRunningInExpoGo` - Check if running in Expo Go
- `getExpoGoProjectConfig` - Get Expo Go project config
- `metroRequire` - Require module with Metro
- `metroImportDefault` - Import default export
- `metroImportAll` - Import all exports
- `guardedLoadModule` - Guarded module loading
- `loadModuleImplementation` - Load module implementation
- `unknownModuleError` - Unknown module error handler
- `define` - Module definition
- `registerSegment` - Register navigation segment
- `fallbackRequireContext` - Fallback require context
- `fallbackRequireResolveWeak` - Fallback require resolve weak
- `requireUnguarded` - Unguarded require
- `unpackModuleId` - Unpack module ID
- `packModuleId` - Pack module ID
- `useBuildHref` - Use build href
- `useHrefAttrs` - Use href attributes
- `appendInternalExpoRouterParams` - Append Expo router params
- `createPathConfigForScreens` - Create path config for screens
- `createPathConfigForStaticNavigation` - Create path config for static navigation
- `BaseExpoRouterLink` - Base Expo router link
- `DefaultNavigator` - Default navigator
- `EnsureSingleNavigator` - Ensure single navigator
- `BottomTabsScreen` - Bottom tabs screen
- `AboutScreen` - About screen
- `BatterySetupScreen` - Battery setup screen
- `CallsProvider` - Calls context provider
- `CallersListScreen` - Callers list screen
- `CallersProvider` - Callers context provider

---

## Interesting Config Defaults

- **Ring duration**: Configurable via `getRingDurationSeconds` and `toggleRingDurationSection`
- **Ring mode**: Configurable via `toggleRingModeSection` and `getDefaultRingMode`
- **Fake call names**: Call scheduling generates realistic call interactions
- **Audio message handling**: Inferred from call engine structure (scheduled calls with timestamps)
- **Phone account defaults**: `ensurePhoneAccountRegistered` is called during initialization
- **Default modes**: Production/dev flags set via `__DEV__` and `NODE_ENV`