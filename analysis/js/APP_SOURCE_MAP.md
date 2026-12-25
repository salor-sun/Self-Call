[English version → APP_SOURCE_MAP_EN.md](APP_SOURCE_MAP_EN.md)

# Реконструкция исходных путей приложения

## Предполагаемое исходное дерево проекта (из таблицы строк Hermes HBC)

Декомпилированный Hermes байткод встроен пути модулей Metro. Следующие пути извлечены из `analysis/js/hbc_strings.txt` и считаются принадлежащими приложению (не node_modules):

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

### Выведенная структура проекта

На основе паттернов путей и списка экранов из FEATURES.md, исходный проект React Native/Expo, вероятно, имел такое дерево:

```
src/
  app/
    (tabs)/
      _layout.jsx          ← макет навигатора вкладок
      callers.tsx          ← CallersListScreen
      index.tsx            ← основная точка входа вкладки
      more.tsx             ← дополнительные настройки/экран
      recent-calls.tsx     ← история недавних вызовов
      simulate-call-placeholder.tsx
    about.tsx              ← AboutScreen
    free-vs-full.tsx       ← экран платного шлюза/IAP
    how-it-works.tsx       ← экран "Как это работает"
    manage-caller.tsx      ← управление редактированием абонента
    permissions.tsx        ← экран настройки разрешений
    privacy.tsx            ← экран политики конфиденциальности
    report-bug.tsx         ← экран отправки отчета об ошибке
    schedule-call.tsx      ← экран планирования вызова
    settings.tsx           ← экран настроек (длительность звонка, режим и т.д.)
    tips-and-fixes.tsx     ← экран советов и исправлений
  components/              ← (не найдено явно, но компоненты UI должны существовать)
  screens/                 ← Компоненты экранов (AboutScreen, BatterySetupScreen и т.д.)
  store/                   ← Store Zustand/Redux (если используется)
  contexts/                ↑ React контексты (PhoneAccount, CallEngine и т.д.)
  i18n/                    ← Файлы локали
  assets/                  ← Статические ресурсы (аудио, иконки)
```

### Заметные строковые ключи (AsyncStorage / значения по умолчанию)

Из `getRingDurationSeconds` и `getDefaultRingMode` (строки 323050-323200 в декомпилированном JS):

- **Ключ SyncStorage `user_config`**: строка JSON, хранимая в Hermes SyncStorage, содержащая настройки приложения
  - `defaultRingDuration`: число (секунды), в бесплатной версии есть лимиты
  - `ringMode`: строка, одно из значений массива `RING_MODES`, по умолчанию `'sound'`
  - Другие поля конфигурации для блокировки премиум-функций

- **Лимиты бесплатной версии** (из причин paywall `premiumFeatures`):
  - `FREE_MAX_CALLERS`: максимальное количество профилей абонентов в бесплатной версии
  - `MAX_QUICK_CALL_INTERVALS`: максимальные интервалы быстрого планирования (например, 10 минут вперед)

- **Ключи AsyncStorage / MMKV / SecureStore** (вывод из раздела хранения FEATURES.md):
  - `_subscriptions`: ключ хранилища подписок
  - `syncAllStatuses`: синхронизировать все статусы
  - `syncAccountStateWithRetry`: синхронизировать состояние аккаунта с повторными попытками
  - `user_config`: (см. выше, хранится в SyncStorage)
  - `scheduled`: массив JSON запланированных вызовов (через `p290u8/i.java` CallEngineState)
  - `fired`: массив JSON сработавших вызовов
  - `paused`: флаг паузы

- **Ключи extras пакета Telecom** (из NATIVE_FLOW.md/MAPPING.md):
  - `com.lalstelf.selfcall.CALL_UUID`
  - `com.lalstelf.selfcall.CALLER_NAME`
  - `com.lalstelf.selfcall.RING_MODE`
  - `com.lalstelf.selfcall.RING_TIMEOUT_MS`
  - `com.lalstelf.selfcall.AUDIO_MESSAGE`
