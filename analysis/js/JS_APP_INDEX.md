[English version → JS_APP_INDEX_EN.md](JS_APP_INDEX_EN.md)

# Индекс символов JS-приложения

Курированная таблица app-специфичных символов из декомпилированного Hermes байткода. Отфильтрованы internes React/React Native/Expo/router и boilerplate Hermes runtime.

---

## Экраны

| Line | Symbol | Role |
|------|--------|------|
| `269024` | `DrawerRouter` | Router навигации на базе ящика (drawer) |
| `269477` | `TabRouter` | Router навигации на базе вкладок |
| `273639` | `EnsureSingleNavigator` | Страж навигатора |
| `345772` | `BottomTabs` | Главные нижние вкладки навигации |
| `372669` | `DefaultNavigator` | Router навигатора по умолчанию |
| `400962` | `CallersListScreen` | Список абонентов/запланированных вызовов |
| `516554` | `BatterySetupScreen` | Экран настройки батареи |
| `522984` | `AboutScreen` | Экран "О программе/Информация" |

## Нативные мосты

| Line | Symbol | Role |
|------|--------|------|
| `17318` | `scheduleCall` | Запланировать вызов |
| `17338` | `cancelCall` | Отменить конкретный вызов |
| `17354` | `cancelAllCalls` | Отменить все вызовы |
| `17369` | `getScheduledCalls` | Получить все запланированные вызовы |
| `17388` | `drainFiredCalls` | Слить сработавшие вызовы |
| `17488` | `getPreparedCallJson` | Получить JSON подготовленного вызова |
| `17508` | `setPreparedCallJson` | Установить JSON подготовленного вызова |
| `17524` | `ensurePhoneAccountRegistered` | Убедиться, что телефонный аккаунт зарегистрирован |
| `17544` | `getPhoneAccountLabel` | Получить метку телефонного аккаунта |
| `17564` | `getDefaultPhoneAccountLabel` | Получить метку телефонного аккаунта по умолчанию |
| `17584` | `getSuggestedPhoneAccountLabel` | Получить предложенную метку телефонного аккаунта |
| `17604` | `setPhoneAccountLabel` | Установить метку телефонного аккаунта |
| `17625` | `hasPhoneAccount` | Проверить наличие телефонного аккаунта |
| `17649` | `getPhoneAccountStatus` | Получить статус телефонного аккаунта |
| `17673` | `invalidatePhoneAccountVerification` | Инвалидировать верификацию телефонного аккаунта |
| `17688` | `getRejectedCallTimestamp` | Получить отметку времени отмененного вызова |
| `17712` | `clearRejectedCallMarker` | Очистить маркер отмененного вызова |
| `17727` | `getDanglingCallTimestamp` | Получить отметку времени потерянного вызова |
| `17790` | `addScheduledCallsListener` | Добавить слушателя запланированных вызовов |

## Жест паники

| Line | Symbol | Role |
|------|--------|------|
| `410324` | `isPanicGestureArmed` | Проверить,武 장 жеста паники активирован |
| `410344` | `addPanicGestureArmedListener` | Слушать изменения состояния активации |
| `410390` | `armPanicGesture` | Активировать жест паники |
| `410406` | `disarmPanicGesture` | Деактивировать жест паники |
| `410422` | `setPreparedCallConfigured` | Установить состояние настройки подготовленного вызова |
| `410447` | `requestAddPanicTile` | Запрос добавления плитки паники в UI |

## IAP (внутренние покупки)

| Line | Symbol | Role |
|------|--------|------|
| `387611` | `fetchProducts` | Получить доступные товары |
| `387716` | `getAvailablePurchases` | Получить все доступные покупки/права |
| `388333` | `requestPurchase` | Запросить покупку |
| `393501` | `consumePurchaseAndroid` | Использовать покупку Android |
| `393579` | `acknowledgePurchaseAndroid` | Подтвердить покупку Android |

## Планирование/звонок

| Line | Symbol | Role |
|------|--------|------|
| `17407` | `canScheduleExactAlarms` | Проверить, можно ли запланировать точные будильники |
| `323050` | `getRingDurationSeconds` | Получить продолжительность звонка в секундах |
| `323093` | `getDefaultRingMode` | Получить режим звонка по умолчанию |
| `543372` | `toggleRingModeSection` | Переключить раздел настроек режима звонка |
| `543611` | `toggleRingDurationSection` | Переключить раздел настроек продолжительности звонка |

## Deep link / схема

| Line | Symbol | Role |
|------|--------|------|
| `262574` | `setLocationHref` | Установить location href |
| `349778` | `resolveHref` | Разрешить deep link href |

## IAP/Premium

| Line | Symbol | Role |
|------|--------|------|
| `384901` | `usePremium` | Проверить/управлять статусом премиум |
| `385979` | `usePremiumGate` | Компонент шлюза премиум |
| `525565` | `PremiumLock` | Обертка блокировки премиум |

## Разное

| Line | Symbol | Role |
|------|--------|------|
| `217428` | `openSettings` | Открыть настройки приложения |

---

### Контекст модуля

Декомпилированный файл использует паттерны регистрации модулей Metro/Hermes:
- `registerSegment` (строка 467) регистрирует сегменты навигации
- Границы модулей можно идентифицировать вокруг паттернов регистрации metro
- Первые ~60 строк — bootstrap Hermes (установка __BUNDLE_START_TIME__, __DEV__ и т.д.)

### Как перейти
Используйте `sed -n "<line>,+120p" analysis/js/index.android.bundle.decompiled.js` для просмотра декомпилированного кода вокруг любого номера строки символа.
