[English version → FEATURES_EN.md](FEATURES_EN.md)

# SelfCall App - Анализ функций

**Декомпилировано из:** Hermes Bytecode версии 96 (HBC), `source/resources/assets/index.android.bundle`
**Декомпилятор:** `hbc-decompiler` (пакет hermes-dec Python)
**Красиво оформлено с помощью:** `js-beautify`
**Всего строк извлечено:** 9 103 уникальные строки из таблицы строк Hermes
**Выходные файлы:**
- `analysis/js/index.android.bundle.decompiled.js` (2.2 МБ, 561 838 строк)
- `analysis/js/index.android.bundle.pretty.js` (32.2 МБ, beautified)
- `analysis/js/hbc_strings.txt` (148 КБ, 124 511 строк)

---

## Экраны / Маршруты навигации / Имена компонентов

- `AboutScreen` - экран "О программе/Информация"
- `BottomTabsScreen` - основные нижние вкладки навигации
- `BatterySetupScreen` - экран настройки батареи
- `CallsProvider` - провайдер контекста для управления вызовами
- `CallersListScreen` - список абонентов/запланированных вызовов
- `DefaultNavigator` - роутер навигатора по умолчанию
- `EnsureSingleNavigator` - страж навигатора
- `BaseExpoRouterLink` - базовый компонент ссылки роутера
- `DrawerRouter` - роутер навигации на базе ящика
- `TabRouter` - роутер навигации на базе вкладок
- `pushTransition` - анимация перехода вперед
- `entangleTransitions` - запутывание переходов
- `startTransition` - запуск перехода React
- `appendInternalExpoRouterParams` - добавление внутренних параметров Expo роутера
- `convertRouteNodeToScreen` - преобразование узла маршрута в экран
- `createPathConfigForScreens` - создание конфигурации пути для экранов
- `createPathConfigForStaticNavigation` - создание конфигурации пути для статической навигации

---

## Использование JS API Call Engine

### Основные методы планирования/отмены вызовов:
- `scheduleCall` - запланировать вызов
- `cancelCall` - отменить конкретный вызов
- `cancelAllCalls` - отменить все вызовы
- `getScheduledCalls` - получить все запланированные вызовы
- `drainFiredCalls` - слить сработавшие вызовы
- `canScheduleExactAlarms` - проверить, можно ли запланировать точные будильники
- `clearScheduledCalls` - очистить запланированные вызовы

### Методы состояния/запроса вызова:
- `getPreparedCallJson` - получить JSON подготовленного вызова
- `setPreparedCallJson` - установить JSON подготовленного вызова
- `getRejectedCallTimestamp` - получить отметку времени отмененного вызова
- `clearRejectedCallMarker` - очистить маркер отмененного вызова
- `getDanglingCallTimestamp` - получить отметку времени потерянного вызова
- `clearDanglingCallTimestamp` - очистить отметку времени потерянного вызова

### Слушатель:
- `addScheduledCallsListener` - добавить слушателя запланированных вызовов

### Вспомогательные функции:
- `reduceToSingleString` - свести значения к одной строке
- `isString` - проверить, является ли значение строкой
- `objectToString` - преобразовать объект в строку
- `stringifySafe` - безопасная строкая с лимитами

### Инфраструктура вызова нативного модуля:
- `callNativeSyncHook` - вызвать нативный синхронный хук
- `processCallbacks` - обработать очередь обратных вызовов
- `enqueueNativeCall` - поставить нативный вызов в очередь
- `setReactNativeMicrotasksCallback` - установить callback микрозадач RN
- `__callReactNativeMicrotasks` - внутренние микрозадачи RN
- `__callFunction` - внутренний вызыватель функций
- `__invokeCallback` - вызвать обратный вызов
- `registerCallableModule` - зарегистрировать вызываемый модуль
- `registerLazyCallableModule` - зарегистрировать ленивый вызываемый модуль
- `codePointsToString` - преобразовать кодовые точки в строку
- `convertCallbackFunction` - преобразовать функцию обратного вызова

---

## Использование JS жеста паники

### Состояние активации/деактивации:
- `isPanicGestureArmed` - проверить, активирован ли жест паники
- `armPanicGesture` - активировать жест паники
- `disarmPanicGesture` - деактивировать жест паники

### Слушатель/уведомление:
- `addPanicGestureArmedListener` - слушать изменения состояния активации

### Конфигурация:
- `setPreparedCallConfigured` - установить состояние настройки подготовленного вызова
- `requestAddPanicTile` - запрос добавления плитки паники в UI
- `requestAddTile` - запрос добавления плитки

### Управление состоянием жеста:
- `_initializeGestureState` - инициализировать состояние жеста
- `_updateGestureStateOnMove` - обновить состояние жеста при движении
- `onGestureCancel` - обработать отмену жеста

### Конфигурация анимации макета:
- `configure` - настроить жест
- `configureNext` - настроить следующую анимацию
- `configureNextLayoutAnimation` - настроить следующую анимацию макета
- `configureLayoutAnimationBatch` - пакетная конфигурация анимации макета
- `_configureLayoutAnimation` - внутренняя конфигурация анимации макета
- `_configureSharedTransition` - настроить общий переход

---

## Интеграция телефонного аккаунта / контактов

### Методы телефонного аккаунта:
- `ensurePhoneAccountRegistered` - убедиться, что телефонный аккаунт зарегистрирован
- `getPhoneAccountLabel` - получить метку телефонного аккаунта
- `getDefaultPhoneAccountLabel` - получить метку телефонного аккаунта по умолчанию
- `getSuggestedPhoneAccountLabel` - получить предложенную метку телефонного аккаунта
- `setPhoneAccountLabel` - установить метку телефонного аккаунта
- `hasPhoneAccount` - проверить наличие телефонного аккаунта
- `getPhoneAccountStatus` - получить статус телефонного аккаунта
- `invalidatePhoneAccountVerification` - инвалидировать верификацию телефонного аккаунта

### Мониторинг статуса телефонного аккаунта:
- `readPhoneAccountEnabled` - прочитать, включен ли телефонный аккаунт
- `readPhoneAccountStatus` - прочитать статус телефонного аккаунта
- `pollPhoneAccountStatus` - опросить статус телефонного аккаунта
- `_pollPhoneAccountStatus` - внутренний опрос статуса телефонного аккаунта
- `subscribePhoneAccountStatus` - подписаться на изменения статуса телефонного аккаунта

### Интеграция контактов/пикера:
- `presentContactPickerAsync` - показать пикер контактов
- `_presentContactPickerAsync` - внутренний показ пикера контактов
- `ContactAccessButton` - компонент UI доступа к контактам
- `DeviceContactPicker` - пикер контактов устройства
- `_addContactAsync` - добавить контакт асинхронно
- `addContactAsync` - добавить контакт
- `_removeContactAsync` - удалить контакт асинхронно
- `removeContactAsync` - удалить контакт
- `_presentAccessPickerAsync` - показать пикер доступа
- `presentAccessPickerAsync` - показать пикер доступа

---

## Функции внутренних покупок (IAP)

### Методы каталога/товаров:
- `fetchProducts` - получить доступные товары
- `getAvailablePurchases` - получить все доступные покупки/права
- `requestPurchase` - запросить покупку
- `normalizeProductType` - нормализовать тип товара
- `normalizePurchasePlatform` - нормализовать платформу покупки
- `normalizePurchaseArray` - нормализовать массив покупок

### Жизненный цикл покупки:
- `purchaseUpdatedListener` - слушать обновления покупок
- `purchaseErrorListener` - слушать ошибки покупок
- `promotedProductListenerIOS` - слушать изменения продвигаемых товаров (iOS)
- `acknowledgePurchaseAndroid` - подтвердить покупку Android
- `consumePurchaseAndroid` - использовать покупку Android

### Обработка ошибок:
- `invokeNativeWithPurchaseError` - вызвать нативный с ошибкой покупки
- `createPurchaseError` - создать ошибку покупки
- `createPurchaseErrorFromNativeException` - создать ошибку из нативного исключения
- `createPurchaseErrorFromPlatform` - создать ошибку из платформы

### Подписки/права:
- `_clearSubscriptions` - очистить подписки (внутреннее)
- `_subscriptions` - хранилище подписок
- `entitlements` - права пользователя
- `currentEntitlementIOS` - текущая подписка iOS
- `hasActiveSubscriptions` - проверить наличие активных подписок
- `subscriptionStatusIOS` - статус подписки iOS
- `showManageSubscriptionsIOS` - показать UI управления подписками (iOS)
- `finalizePurchase` - завершить покупку (неявно из контекста)

### Android-специфичное:
- `deepLinkToSubscriptionsAndroid` - deep link на подписки (Android)
- `deepLinkToSubscriptions` - deep link на подписки (общий)
- `deepLinkToSubscriptionsIOS` - deep link на подписки (iOS)

---

## Опции планирования/таймаута/режима звонка/аудио

### Продолжительность/режим звонка:
- `getRingDurationSeconds` - получить продолжительность звонка в секундах
- `toggleRingDurationSection` - переключить раздел настроек продолжительности звонка
- `toggleRingModeSection` - переключить раздел настроек режима звонка
- `getDefaultRingMode` - получить режим звонка по умолчанию

### Будильник/планирование:
- `canScheduleExactAlarms` - проверить доступность точных будильников
- `cancelAllLocalNotifications` - отменить все локальные уведомления
- `_ringVerificationCall` - внутренний проверочный звонок
- `ringVerificationCall` - проверочный звонок
- `scheduleTaskForRootDuringMicrotask` - запланировать задачу во время микрозадачи RN

### Управление уведомлениями:
- `cancelHeadlessTask` - отменить headless task

---

## Удаленная конфигурация / Сетевые конечные точки (URL)

### Управление конфигурацией:
- `baseURL` - базовый URL конечной точки API
- `checkConfig` - проверить действительность конфигурации
- `checkForDuplicatedConfigs` - проверить дубликаты конфигураций
- `checkIfConfigIsValid` - проверить, действительна ли конфигурация
- `createConfig` - создать объект конфигурации
- `createConfigItem` - создать элемент конфигурации
- `createNormalizedConfigItem` - создать нормализованный элемент конфигурации
- `createNormalizedConfigs` - создать нормализованные конфигурации
- `configRegExp` - шаблон regex конфигурации
- `chooseConfig` - выбрать из доступных конфигураций
- `checkScheduledUpdateOrContext` - проверить запланированное обновление или контекст

### Утилиты сети/href:
- `getHrefState` - получить текущее состояние href
- `getPathWithDefaults` - получить путь со значениями по умолчанию
- `getBlobUrlPrefix` - получить префикс blob URL
- `setLocationHref` - установить location href
- `resolveHref` - разрешить href
- `resolveHrefStringWithSegments` - разрешить href с сегментами
- `setLocationHref` - установить location href
- `useUnstableGlobalHref` - использовать нестабильный глобальный href хук
- `routeHref` - утилита href маршрута
- `buildHref` - построить href (из Expo router)
- `useBuildHref` - использовать хук build href
- `useHrefAttrs` - использовать attrs href

---

## Ключи хранилища

- `_subscriptions` - ключ хранилища подписок
- `syncAllStatuses` - синхронизировать все статусы
- `syncAccountStateWithRetry` - синхронизировать состояние аккаунта с повторными попытками
- `_clearSubscriptions` - внутренняя очистка подписок

---

## Схема deep link `selfcall`

### Строки, связанные со схемой (из таблицы строк HBC):
- `BLOB_URI_SCHEME` - идентификатор схемы blob URI
- `scheme` - общий термин схемы
- `parse scheme start` - разбор начала схемы
- `parse scheme` - разбор схемы
- `parse no scheme` - разбор без схемы

### Функции deep link:
- `deepLinkToSubscriptions` - deep link на подписки
- `deepLinkToSubscriptionsIOS` - deep link на подписки (iOS)
- `deepLinkToSubscriptionsAndroid` - deep link на подписки (Android)
- `getHrefState` - получить состояние href для deep linking
- `resolveHref` - разрешить deep link href
- `resolveHrefStringWithSegments` - разрешить href с сегментами пути
- `setLocationHref` - установить location через deep link
- `useUnstableGlobalHref` - нестабильный хук глобального href
- `routeHref` - утилита href маршрута

---

## Expo модули, используемые приложением

- `isRunningInExpoGo` - проверить, запущено ли в Expo Go
- `getExpoGoProjectConfig` - получить конфигурацию проекта Expo Go
- `metroRequire` - требуется модуль с Metro
- `metroImportDefault` - импорт экспорта по умолчанию
- `metroImportAll` - импорт всех экспортов
- `guardedLoadModule` - защищенная загрузка модуля
- `loadModuleImplementation` - загрузка реализации модуля
- `unknownModuleError` - обработчик ошибки неизвестного модуля
- `define` - определение модуля
- `registerSegment` - регистрация сегмента навигации
- `fallbackRequireContext` - контекст require по умолчанию
- `fallbackRequireResolveWeak` - слабое разрешение require по умолчанию
- `requireUnguarded` - require без защиты
- `unpackModuleId` - распаковка ID модуля
- `packModuleId` - упаковка ID модуля
- `useBuildHref` - использовать build href
- `useHrefAttrs` - использовать атрибуты href
- `appendInternalExpoRouterParams` - добавить внутренние параметры Expo роутера
- `createPathConfigForScreens` - создать конфигурацию пути для экранов
- `createPathConfigForStaticNavigation` - создать конфигурацию пути для статической навигации
- `BaseExpoRouterLink` - базовая ссылка Expo роутера
- `DefaultNavigator` - навигатор по умолчанию
- `EnsureSingleNavigator` - обеспечить один навигатор
- `BottomTabsScreen` - экран нижних вкладок
- `AboutScreen` - экран "О программе"
- `BatterySetupScreen` - экран настройки батареи
- `CallsProvider` - провайдер контекста вызовов
- `CallersListScreen` - экран списка абонентов
- `CallersProvider` - провайдер контекста абонентов

---

## Интересные значения по умолчанию конфигурации

- **Продолжительность звонка**: настраивается через `getRingDurationSeconds` и `toggleRingDurationSection`
- **Режим звонка**: настраивается через `toggleRingModeSection` и `getDefaultRingMode`
- **Имена фейковых вызовов**: планирование вызовов генерирует реалистичные взаимодействия вызовов
- **Обработка аудио сообщения**: вывод из структуры call engine (запланированные вызовы с отметками времени)
- **Значения телефонного аккаунта по умолчанию**: `ensurePhoneAccountRegistered` вызывается при инициализации
- **Режимы по умолчанию**: флаги production/dev устанавливаются через `__DEV__` и `NODE_ENV`
