[English version → MAPPING_EN.md](MAPPING_EN.md)

# MAPPING.md — отображение обфусцированных → читаемых имен

## Модуль CallEngine (p290u8 → com.lalstef.selfcall.callengine)

| Обфусцированный класс | Читаемое имя | Роль | Основные методы (видимые из JS) |
|---|---|---|---|
| `p290u8/e.java` (ModuleDefinition) | `CallEngineModule` | Модуль Expo, регистрирующий весь функционал вызова/telecom | `scheduleCall`, `cancelCall`, `cancelAllCalls`, `getScheduledCalls`, `drainFiredCalls`, `canScheduleExactAlarms`, `ringNow`, `isPaused`, `setPaused`, `getPreparedCall`, `setPreparedCall`, `ensurePhoneAccountRegistered`, `getPhoneAccountLabel`, `getDefaultPhoneAccountLabel`, `getSuggestedPhoneAccountLabel`, `setPhoneAccountLabel`, `hasPhoneAccount`, `getPhoneAccountStatus`, `invalidatePhoneAccountVerification`, `getRejectedCallTimestamp`, `clearRejectedCallMarker`, `getDanglingCallTimestamp`, `clearDanglingCallMarker`, `isDndAccessGranted` |
| `p290u8/u.java` (audio ringer) | `CallAudioRinger` | Управление режимом аудио (переопределение рингера, DND, воспроизведение MediaPlayer) | `d` (установка режима рингера), `e` (пауза), `f` (восстановление), `g` (возобновление), `h` (запуск аудиосообщения), `l` (освобождение) |
| `p290u8/d.java` (incoming-call handler) | `IncomingCallHandler` | Создание входящих вызовов Telecom через `TelecomManager.addNewIncomingCall` | `a` (вибрация/тактильная обратная связь), `b` (построение Bundle extras + размещение вызова), `c` (разбор JSON подготовленного вызова + делегирование в `b`) |
| `p290u8/m.java` (Connection subclass) | `CallConnection` | Подкласс Android `Connection`, управляющий состоянием вызова (ответ/отказ/hold/отключение) | `e` (ответ: установка возможностей + запуск аудио), `c` (завершение вызова), `onAnswer`, `onReject`, `onHold`, `onUnhold`, `onDisconnect` |
| `p290u8/h.java` (alarm scheduler) | `CallAlarmScheduler` | Планирование/отмена будильников через `AlarmManager` + `PendingIntent` → `AlarmReceiver` | `a` (получение AlarmManager), `b` (включение будильника, точный/неточный), `f` (отмена будильника), `g` (построение PendingIntent с действием `FIRE`), `c` (проверка разрешения точных будильников), `d` (дезактивация/отмена запланированного вызова по таймауту), `e` (перебор ожидающих вызовов), `h` (восстановление из сохраненного состояния) |
| `p290u8/n.java` (PhoneAccount/Tile state) | `PhoneAccountStateManager` | Регистрация/отмена регистрации `PhoneAccount`, управление состоянием SharedPreferences | `c` (отмена регистрации устаревшего аккаунта), `f` (поддерживается ли PhoneAccount), `e` (получение метки аккаунта), `h` (верифицировано ли), `i` (инвалидация верификации), `j` (разрешение метки), `k` (проверка включено ли), `l` (запись верифицированного), `m` (получение отметки времени отклоненного вызова), `o` (установка метки, очистка), `p` (строка статуса: включен/выключен/неверифицирован), `q` (получение типа телефона по умолчанию) |

## Модуль PanicGesture (panicgesture/a.java → com.lalstef.selfcall.panicgesture)

| Обфусцированный класс | Читаемое имя | Роль | Основные методы (видимые из JS) |
|---|---|---|---|
| `panicgesture/a.java` (ModuleDefinition) | `PanicGestureModule` | Модуль Expo, регистрирующий API жеста паники | `isArmed`, `setConfigured`, `arm`, `disarm`, `requestAddTile`, `onArmedChanged` |
| `panicgesture/PanicGestureService.java` | `PanicGestureService` | Обнаружение 3 переходов экрана включение/выключение в течение 1500 мс, активация `TRIGGER_PREPARED_CALL` | `onCreate` (регистрация приемника экрана), `onDestroy` (отмена регистрации), `onStartCommand` (обработка DISARM), `j` (запуск подготовленного вызова через broadcast), `ScreenOnOffReceiver` (мониторинг переходов экрана, подсчет в окне 1500 мс) |
| `panicgesture/PanicTileService.java` | `PanicTileService` | Быстрая плитка настроек для состояния активировано/деактивировано (SDK >= 29) | `onClick` (переключение активации), `onStartListening` (восстановление состояния плитки), `c` (открытие URL подготовки-расписания), `d` (обновление состояния плитки) |
| `p304v8/h.java` (константы ID StatusBar) | — | Предоставляет ID drawable StatusBar `f44618a` | — |
| `p026bb/I.java` (утилита null-check) | — | Низкая ценность утилита | — |

## Дополнительные обфусцированные помощники

| Обфусцированный класс | Читаемое имя | Роль |
|---|---|---|
| `p290u8/a.java` | — | Базовый класс синтетика (без действий) |
| `p290u8/g.java` | — | Пустой абстрактный класс |
| `p290u8/b.java` | — | Пустой абстрактный класс |
| `p290u8/q.java` | `RingParams` | Класс данных, содержащий имя абонента, номер, режим звонка, длительность, аудиосообщение |
| `p290u8/i.java` (call engine state) | `CallEngineState` | Управление сохраненными запланированными/исполненными вызовами через ключи SharedPreferences "scheduled", "fired", "paused" |
| `p290u8/f.java` (call params parser) | `CallParamsParser` | Извлечение полей (audioMessage, имя/номер абонента, ringMode, ringDuration, id) из объектов JSON `q` |
| `p290u8/o.java`, `p290u8/p.java` | — | Константы ID ресурсов (StatusBar, строки UI) |
| `p026bb/` | Различные `AbstractC*`, `C*`, `I*` | Помощники null-check и утилиты (низкая ценность) |

## Действия интентов

| Действие | Источник | Описание |
|----------|----------|----------|
| `com.lalstef.selfcall.callengine.FIRE` | `h.java`, `AlarmReceiver` | Транслируется `CallAlarmScheduler` → вызывает звонок запланированного вызова |
| `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL` | `PanicGestureService.j()`, `PreparedCallReceiver` | Транслируется жестом паники (3 перехода экрана) или вручную → запускает поток подготовленного вызова |
| `android.intent.action.BOOT_COMPLETED` | `BootReceiver` | Повторная активация будильников после перезагрузки устройства |
| `android.intent.action.SCREEN_ON` | `PanicGestureService.ScreenOnOffReceiver` | Отслеживание переходов экрана для жеста паники |
| `android.intent.action.SCREEN_OFF` | `PanicGestureService.ScreenOnOffReceiver` | Отслеживание переходов экрана для жеста паники |
| `com.lalstef.selfcall.panicgesture.DISARM` | `PanicTileService.onClick`, `PanicGestureService.onStartCommand` | Остановка сервиса жеста паники |

## Ключи extras (пакет Telecom)

| Ключ | Тип значения | Источник |
|------|-------------|----------|
| `com.lalstef.selfcall.CALL_UUID` | `String` (UUID) | `d.java:76`, `CallConnectionService.onCreateIncomingConnection:125` |
| `com.lalstef.selfcall.CALLER_NAME` | `String` | `d.java:77`, `CallConnectionService.onCreateIncomingConnection:130` |
| `com.lalstef.selfcall.RING_MODE` | `String` ("sound"/"vibrate"/"silent") | `d.java:78`, `CallConnectionService.onCreateIncomingConnection:135` |
| `com.lalstef.selfcall.RING_TIMEOUT_MS` | `long` (секунды * 1000) | `d.java:79`, `CallConnectionService.onCreateIncomingConnection:139` |
| `com.lalstef.selfcall.AUDIO_MESSAGE` | `String` (URI) | `d.java:80`, `CallConnectionService.onCreateIncomingConnection:140` |

## Имена SharedPreferences

| Ключ | Назначение | Источник |
|------|-----------|----------|
| `selfcall-account-state` | состояние верификации телефонного аккаунта (`verifiedEnabled`, `legacyAccountRetired`) | `n.java:27` |
| `selfcall-call-engine` | запланированные вызовы (`scheduled`, `fired`, `paused` массивы JSON), подготовленный вызов | `i.java:38` |
| `selfcall-call-watchdog` | отслеживание в полете (`inFlightSince`) | `a.java:20,21,32,48` |

## API CallEngine, видимый из JS (каждое `dVar.s().put("<name>", ...)`)

1. `scheduleCall` — запланировать новый вызов (звонок после `RING_TIMEOUT_MS`)
2. `cancelCall` — отменить конкретный запланированный вызов (по UUID)
3. `cancelAllCalls` — отменить все запланированные вызовы
4. `getScheduledCalls` — список всех запланированных вызовов
5. `drainFiredCalls` — слить (удалить) список исполненных вызовов
6. `canScheduleExactAlarms` — проверить, разрешены ли точные будильники (проверка версии SDK)
7. `ringNow` — немедленно звонить (без запланированного будильника)
8. `isPaused` — проверить, на паузе ли двигатель (предохранительный выключатель)
9. `setPaused` — установить/снять предохранительный выключатель паузы двигателя
10. `getPreparedCall` — получить текущий JSON подготовленного вызова
11. `setPreparedCall` — установить новый JSON подготовленного вызова
12. `ensurePhoneAccountRegistered` — гарантировать регистрацию PhoneAccount с Telecom
13. `getPhoneAccountLabel` — получить метку телефонного аккаунта
14. `getDefaultPhoneAccountLabel` — получить метку телефонного аккаунта по умолчанию
15. `getSuggestedPhoneAccountLabel` — получить очищенную предложенную метку
16. `setPhoneAccountLabel` — установить новую метку телефонного аккаунта (очищенную)
17. `hasPhoneAccount` — проверить, зарегистрирован и включен ли PhoneAccount
18. `getPhoneAccountStatus` — получить строку статуса ("включен"/"выключен"/"неверифицирован")
19. `invalidatePhoneAccountVerification` — очистить флаг верификации
20. `getRejectedCallTimestamp` — получить отметку времени последнего отклоненного вызова
21. `clearRejectedCallMarker` — очистить маркер отклоненного вызова
22. `getDanglingCallTimestamp` — получить отметку времени последнего потерянного вызова
23. `clearDanglingCallMarker` — очистить маркер потерянного вызова
24. `isDndAccessGranted` — проверить, предоставлен ли доступ к DND (политика уведомлений)

## API PanicGesture, видимый из JS (из `dVar.s().put` / `dVar.g`)

1. `isArmed` — проверить, активирован ли жест паники в данный момент
2. `setConfigured` — установить флаг настройки (сохраняется в SharedPreferences "panic-gesture")
3. `arm` — активировать жест паники (начать отслеживание переходов экрана)
4. `disarm` — деактивировать жест паники (прекратить отслеживание)
5. `requestAddTile` — запросить добавление плитки быстрых настроек (SDK >= 33: `U9.f`; SDK < 33: `U9.s` и т.д.)
6. `onArmedChanged` — событие, испускаемое при изменении состояния `isArmed` (`dVar.g("onArmedChanged")`)
