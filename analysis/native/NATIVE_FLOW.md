[English version → NATIVE_FLOW_EN.md](NATIVE_FLOW_EN.md)

# NATIVE_FLOW.md — описание нативного потока вызова

## Обзор

Этот документ описывает сквозной нативный поток вызова приложения SelfCall — от регистрации телефонного аккаунта через соединение Telecom, аудиозвонок и активацию жеста паники. Все строковые константы (действия интентов, ключи extras, имена SharedPreferences) приводятся дословно.

---

## 1. Регистрация PhoneAccount и MANAGE_OWN_CALLS

| Шаг | Описание |
|-----|----------|
| **Первичная регистрация** | `PhoneAccountStateManager.f()` (`n.java:113-111`) создает `PhoneAccount` через `PhoneAccount.Builder(g(context), strJ)` с `setCapabilities(2)`, адресом `tel:account@selfcall`, поддерживаемой схемой URI `tel`, кратким описанием = метка, иконкой из ресурса `o.f43561b`. Затем вызывается `TelecomManager.registerPhoneAccount()`. |
| **Разрешение метки** | `PhoneAccountStateManager.j()` сначала проверяет SharedPreferences `accountLabel`, затем возвращается к `b(context)` (метка приложения), затем к `e(context)` (имя пакета). `PhoneAccountStateManager.o()` очищает метку, схлопывая пробелы до максимум 30 символов и сохраняет её только если она не пуста и отличается от текущей. |
| **MANAGE_OWN_CALLS** | PhoneAccount регистрируется с `Capabilities(2)`, что соответствует `android.telecom.Capability.MANAGE_OWN_CALLS`. Это позволяет приложению создавать и управлять собственными вызовами через `TelecomManager.addNewIncomingCall()`. |
| **Очистка устаревшего** | `PhoneAccountStateManager.n()` (`n.java:62-67`) проверяет наличие устаревшего аккаунта `io.wazo.callkeep.VoiceConnectionService` и отменяет его регистрацию, помечая `legacyAccountRetired = true` в SharedPreferences. |
| **Проверки статуса** | `PhoneAccountStateManager.h()` (`n.java:118-129`) читает `verifiedEnabled` из SharedPreferences или проверяет через `TelecomManager.getPhoneAccount(g(context)).isEnabled()`. `PhoneAccountStateManager.k()` (`n.java:155-173`) возвращает `null` при `SecurityException`, `false` если нет TelecomManager или поддержки, иначе флаг включения. |

---

## 2. Поток ringNow / scheduleCall

| Шаг | Описание | Константы |
|-----|----------|-----------|
| **Регистрация модуля** | `CallEngineModule.d()` (`e.java:496-677`) регистрирует методы через `dVar.s().put()`: `scheduleCall`, `ringNow`, `cancelCall` и т.д. | — |
| **scheduleCall (JS → нативный)** | JS вызывает `scheduleCall(uuid, callerName, callerNumber, ringMode, ringDurationSeconds, audioMessageUri)`. Метод зарегистрирован через `dVar.s().put("scheduleCall", ...)`. Внутренне создается объект `q` RingParams и действие запуска `H`. | — |
| **ringNow (JS → нативный)** | JS вызывает `ringNow(uuid, callerName, callerNumber, ringMode, ringDurationSeconds, audioMessageUri)`. Зарегистрировано через `dVar.s().put("ringNow", ...)`. Инициирует немедленную настройку вызова без задержки AlarmManager. | — |
| **Планирование будильника** | Если `j10 > 0` (таймаут звонка из extras), `CallConnectionService.onCreateIncomingConnection` (`CallConnectionService.java:160-167`) откладывает `Handler(Looper.getMainLooper()).postDelayed(runnable, j10)`, который вызывает `CallAlarmScheduler.d(mVar, string)` после таймаута. | — |
| **AlarmReceiver** | Получает действие `com.lalstef.selfcall.callengine.FIRE` (из `h.java:67`). `AlarmReceiver.onReceive()` (`AlarmReceiver.java:38`) ищет JSON вызова через `i.j(context, stringExtra)`, затем вызывает `i.b(context, jSONObject)` для повторной активации звонка (воспроизведение аудио через `d.f43507a.b(context, f.f43542a.h(jSONObject))`). | `FIRE` |
| **Резервный неточный вариант** | Если точные будильники не разрешены (`h.java:70-77`: `c(context)` проверяет `Build.VERSION.SDK_INT < 31 || a(context).canScheduleExactAlarms()`), будильник планируется через `alarmManagerA.setAndAllowWhileIdle(0, j10, pendingIntentG)` вместо `setExactAndAllowWhileIdle`. | — |
| **Перепланирование при загрузке** | `BootReceiver.onReceive()` (`BootReceiver.java:19-35`) проверяет `android.intent.action.BOOT_COMPLETED` и вызывает `h.f43543a.h(context)` для повторной активации всех ожидающих запланированных вызовов путем перебора сохраненных JSON вызовов и повторной активации их будильников. | `android.intent.action.BOOT_COMPLETED` |

---

## 3. Создание входящего вызова Telecom

| Шаг | Описание | Константы |
|-----|----------|-----------|
| **Extras пакета** | В `CallConnectionService.onCreateIncomingConnection()` (`CallConnectionService.java:118-168`) читаются extras `ConnectionRequest`: | |
| - `com.lalstef.selfcall.CALL_UUID` (`CallConnectionService.java:125`) | Строка UUID; если null, генерируется `UUID.randomUUID().toString()`. | `CALL_UUID` |
| - `com.lalstef.selfcall.CALLER_NAME` (`CallConnectionService.java:130`) | Строка имени абонента; по умолчанию `""` если null. | `CALLER_NAME` |
| - `com.lalstef.selfcall.RING_MODE` (`CallConnectionService.java:135`) | Строка режима звонка; по умолчанию `"sound"` если null. | `RING_MODE` |
| - `com.lalstef.selfcall.RING_TIMEOUT_MS` (`CallConnectionService.java:139`) | Значение long (секунды * 1000); используется для таймаута будильника. | `RING_TIMEOUT_MS` |
| - `com.lalstef.selfcall.AUDIO_MESSAGE` (`CallConnectionService.java:140`) | Строка URI аудиосообщения. | `AUDIO_MESSAGE` |
| **Разрешение адреса** | Если `request.getAddress()` имеет часть конкретной схемы (например, номер "withheld"), она извлекается как `str`; в противном случае `""`. Флаг `i10` для `setCallerDisplayName` равен `2` если скрытый (скрыт), `1` в противном случае. | — |
| **Создание CallConnection** | Создается новый `CallConnection(mVar = new CallConnection(this, string, string4))` с UUID и аудиосообщением. `mVar.setConnectionCapabilities(66)` (аудио + видео). `mVar.setRinging()` устанавливает состояние вызова в ringing. `mVar.setCallerDisplayName(string2, i10)` устанавливает отображаемое имя с флагом скрытия. `mVar.setAddress(Uri.fromParts("tel", str, null), i10)` устанавливает адрес. | — |
| **Foreground service** | `e()` (`CallConnectionService.java:72-94`) создает `NotificationChannel` "call-engine" (SDK >= 26) и запускает foreground service с категорией "service", иконкой `p.f43562a`, заголовком `r.f43563b` и pending intent для запуска основной активности. | канал `call-engine` |
| **Переопределение режима рингера** | `u.f43572a.d(this, string3)` (`CallConnectionService.java:159`) вызывает `CallAudioRinger.d(context, "vibrate"/"silent"`)`, который переопределяет системный режим рингера через `AudioManager.setRingerMode()`, с учетом доступа DND. | — |
| **Обработчик таймаута звонка** | `CallConnectionService.d(mVar, string)` (`CallConnectionService.java:59-70`) вызывается после `j10` мс. Он проверяет `mVar.getState()` — если не в состоянии 4 (отключен) или 6 (уже завершен), вызывает `mVar.c()` (отключение) и логирует "ring timeout — ending X as missed". | — |

---

## 4. Жизненный цикл соединения в CallConnection (m.java)

| Метод | Поведение | Причина/Константа |
|-------|-----------|-------------------|
| **onAnswer (int)** | Вызывает `e()`: устанавливает возможности соединения (`| 1` = принять), устанавливает режим аудио VoIP, устанавливает вызов активным, запускает `CallAudioRinger` (воспроизведение аудиосообщения) и настраивает слушатель завершения. | — |
| **onAnswer ()** | То же, что `onAnswer(int)` — перегрузка без аргументов. | — |
| **onReject ()** | Вызывает `d(6)`: отключается с причиной `DisconnectCause.REJECTED`. | — |
| **onReject (int)** / **onReject (String)** | То же — отключение с причиной 6. | — |
| **onHold ()** | Устанавливает `f43557f = true`, логирует, вызывает `setOnHold()`, ставит на паузу аудиосообщение (`u.e()`). | — |
| **onUnhold ()** | Устанавливает `f43557f = false`, логирует. Если аудиосообщение завершено (`f43558g`), откладывает отключение; иначе возобновляет аудио (`u.g()`). | — |
| **c ()** (public) | Вызывает `d(5)`: отключается с причиной 5 (пропущен/завершен). | — |
| **onAbort ()** | Вызывает `d(6)`: отключается с причиной 6. | — |
| **d (int cause)** | Устанавливает `f43556e = true`, вызывает `setDisconnected(new DisconnectCause(cause))`, вызывает `service.c(uuid)` (CallConnectionService.onConnectionEnded), вызывает `destroy()`. Логирует `"call {uuid} ended, cause={cause}"`. | причина: 5=пропущен, 6=отклонен/прерван, 3=таймаут, 5=ручное завершение |
| **h ()** | Отправляет отложенный `Handler(Looper.getMainLooper()).postDelayed(runnable, 1500L)`, который вызывает `i(this)` → `d(3)` (отключение по таймауту) через 1.5с, если всё ещё в удержании. | 1500L таймаут удержания |

---

## 5. Аудиозвонок (CallAudioRinger / u.java)

| Метод | Описание | Константы/Поведение |
|-------|----------|-------------------|
| **d (context, requestedMode)** | Главная точка входа из `CallConnectionService.onCreateIncomingConnection` (`CallConnectionService.java:159`) и `CallAudioRinger.f()` (восстановление). | |
| - `"vibrate"` → режим рингера = `RINGER_MODE_VIBRANT` (1) | проверка `n.c(str, "vibrate")` (`u.java:58-59`). | |
| - `"silent"` → режим рингера = `RINGER_MODE_SILENT` (0) | проверка `n.c(str, "silent")` (`u.java:62-63`). | |
| - В противном случае возвращается без действия. | Если ни вибрация, ни тишина, возвращается. | |
| - Проверка DND: `com.lalstef.selfcall.callengine.a.f33203a.c(context)` (`CallConnectionService.java:65`) | `a.c()` проверяет `NotificationManager.isNotificationPolicyAccessGranted()`. Если доступ к DND не предоставлен и режим должен быть тихим, логирует `"no DND access, silent ring degraded to vibrate"` и устанавливает режим вибрации вместо этого. | |
| - `audioManager.setRingerMode(i11)` | Переопределяет режим рингера; сохраняет предыдущий режим в `f43573b` для последующего восстановления. | |
| **f (context)** | Восстанавливает сохраненный режим рингера: устанавливает `AudioManager.setRingerMode(i10)` где `i10 = f43573b` (предыдущий режим), затем очищает `f43573b = -1`. | |
| **g ()** | Возобновляет приостановленный MediaPlayer (если был приостановлен). | |
| **h (context, str, aVar)** | Создает новый `MediaPlayer`, устанавливает `AudioAttributes.USAGE_ASSISTANCE_ASSISTANCE_SPEECH` (usage 2), `CONTENT_TYPE_SONIFICATION` (type 1). Устанавливает источник данных из `str` (URI аудио). Устанавливает `looping=false`, `OnPreparedListener` → `i(mediaPlayer)` (запуск), `OnErrorListener` → `j(mediaPlayer, code, code)` (лог ошибки), `OnCompletionListener` → `k(aVar, mediaPlayer)` (вызов колбэка). Вызывает `prepareAsync()`. Сохраняет проигрыватель в `f43574c`. | |
| **l ()** | Останавливает и освобождает MediaPlayer, устанавливает `f43574c = null`. Обрабатывает `Throwable` молча. | |
| **e ()** | Логирует состояние паузы MediaPlayer. | |
| **k (service, mediaPlayer)** | Если `f43574c == mediaPlayer`, логирует "audio message finished" и вызывает колбэк `aVar`. | |

---

## 6. Поток жеста паники

| Шаг | Описание | Константы |
|-----|----------|-----------|
| **Отслеживание переходов экрана** | `PanicGestureService.ScreenOnOffReceiver` (`PanicGestureService.java:110-129`) получает `android.intent.action.SCREEN_ON` и `android.intent.action.SCREEN_OFF`. Для каждого перехода проверяется, что `elapsedRealtime - lastTransitionAt <= 1500` (1.5 с). Если так, увеличивается `transitionCount`. Когда `transitionCount >= 3` в течение окна 1500 мс, жест активируется. | `1500` (мс), `10000` (мс минимум между кластерами жестов) |
| **Активация** | `j()` (`PanicGestureService.java:133-141`) отправляет broadcast `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL` с именем компонента, установленным в `PreparedCallReceiver`. | `TRIGGER_PREPARED_CALL` |
| **PreparedCallReceiver** | Получает `TRIGGER_PREPARED_CALL` (`PreparedCallReceiver.java:19`). Вызывает `d.f43507a.c(context)` (проверка предохранительного выключателя через `i.e(context)` → флаг паузы). Если не на паузе, вызывает `d.a(context)`, которая вызывает `d.b(context, q)` → `telecomManager.addNewIncomingCall(...)` с Bundle подготовленного вызова (задержка, продолжительность звонка, режим звонка, аудиосообщение). | |
| **Состояние активировано/деактивировано** | `PanicGestureService.Companion.c()` читает SharedPreferences `"panic-gesture"` ключ `"configured"`. `h(context, boolean)` записывает его. `g(Function1)` устанавливает колбэк `f33206w`, который испускает событие `onArmedChanged` через `a.j("onArmedChanged", ...)`. | `onArmedChanged` |
| **Сервис плитки** | `PanicTileService.onClick()` переключает состояние активации через `PanicGestureService.INSTANCE`. `d(boolean)` обновляет состояние быстрой плитки (состояние 2 = активировано, 1 = не активировано). Плитка доступна только на SDK >= 29 (`qsTile.setSubtitle` на SDK >= 29). На SDK >= 34 используется `startActivityAndCollapse`; иначе `startActivityAndCollapse` со старым API. `requestAddTile` (`PanicGestureModule.d()`) запрашивает добавление плитки через `p304v8.b.a(context.getSystemService(p304v8.a.a())).requestAddTileService(...)` — только на SDK >= 33 (проверка `n.c(action, "android.intent.action.SCREEN_ON") || n.c(action, "android.intent.action.SCREEN_OFF")` включает защиту `Build.VERSION.SDK_INT < 33`). | `requestAddTile`, `i.f44619a` (имя канала), `i.f44620b` (действие интента отключения), `i.f44621c`, `i.f44622d`, `i.f44623e`, `i.f44624f` (строки субтитров) |
| **Интент DISARM** | `PanicGestureService.onStartCommand` проверяет действие `com.lalstef.selfcall.panicgesture.DISARM`. `PanicGestureService.class`.setAction("com.lalstef.selfcall.panicgesture.DISARM"). Останавливает сервис через `stopSelf()`. | `DISARM` |

---

## 7. Broadcast-приемники и действия интентов

| Приемник | Действие | Назначение |
|----------|----------|------------|
| **AlarmReceiver** | `com.lalstef.selfcall.callengine.FIRE` | Повторный звонок запланированного вызова при истечении будильника. |
| **BootReceiver** | `android.intent.action.BOOT_COMPLETED` | Повторная активация всех ожидающих будильников после перезагрузки устройства. |
| **PreparedCallReceiver** | `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL` | Запуск потока подготовленного вызова (от жеста паники или вручную). |
| **ScreenOnOffReceiver** (внутренний класс) | `android.intent.action.SCREEN_ON`, `android.intent.action.SCREEN_OFF` | Отслеживание 3 переходов экрана в течение 1500 мс для активации жеста паники. |
| **PanicGestureService.DISARM** | `com.lalstef.selfcall.panicgesture.DISARM` | Остановка PanicGestureService через фильтр интента. |

---

## 8. Foreground service / каналы уведомлений

| Канал | ID | Описание | SDK |
|-------|----|----------|-----|
| **call-engine** | — | Канал foreground service для активных вызовов. Иконка `p.f43562a`, заголовок `r.f43563b`, видимость на экране блокировки 0. | >= 26 |
| **panic-gesture** | — | Канал для уведомлений жеста паники. Важность 2, иконка `p304v8.h.f44618a`. | >= 26 |
| **Быстрая плитка настроек** | — | Состояние плитки: 1 = деактивировано, 2 = активировано. Субтитр на SDK >= 29; на SDK >= 34 используется `startActivityAndCollapse` с pending intent. | >= 29 (субтитр), >= 34 (новый API) |

---

## 9. Сводка ключевых строковых констант

| Категория | Константа | Значение | Использование |
|-----------|-----------|----------|---------------|
| **Действия интентов** | `FIRE` | `com.lalstef.selfcall.callengine.FIRE` | Триггер AlarmReceiver |
| | `TRIGGER_PREPARED_CALL` | `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL` | Жест паники + PreparedCallReceiver |
| | `DISARM` | `com.lalstef.selfcall.panicgesture.DISARM` | Остановка PanicGestureService |
| | `BOOT_COMPLETED` | `android.intent.action.BOOT_COMPLETED` | BootReceiver |
| | `SCREEN_ON` | `android.intent.action.SCREEN_ON` | Отслеживание жеста паники |
| | `SCREEN_OFF` | `android.intent.action.SCREEN_OFF` | Отслеживание жеста паники |
| **Ключи extras** | `CALL_UUID` | `com.lalstef.selfcall.CALL_UUID` | UUID вызова в Bundle |
| | `CALLER_NAME` | `com.lalstef.selfcall.CALLER_NAME` | Имя абонента |
| | `RING_MODE` | `com.lalstef.selfcall.RING_MODE` | "sound"/"vibrate"/"silent" |
| | `RING_TIMEOUT_MS` | `com.lalstef.selfcall.RING_TIMEOUT_MS` | Long таймаут |
| | `AUDIO_MESSAGE` | `com.lalstef.selfcall.AUDIO_MESSAGE` | URI аудио |
| **Имена SharedPreferences** | `selfcall-account-state` | `selfcall-account-state` | Состояние телефонного аккаунта |
| | `selfcall-call-engine` | `selfcall-call-engine` | Запланированные/исполненные вызовы, флаг паузы |
| | `selfcall-call-watchdog` | `selfcall-call-watchdog` | Отслеживание в полете |
| | `panic-gesture` | `panic-gesture` | Флаг настройки, состояние активации |
| **Каналы уведомлений** | `call-engine` | `call-engine` | Foreground service |
| | `panic-gesture` | `panic-gesture` | Уведомления жеста паники |
| **ID ресурсов (p304v8)** | `f44618a` | `2131231157` | ID drawable StatusBar |
| | `f44625g` | `2131886122` | Строковый ресурс для requestAddTile |
| | `f44619a` | `2131231157` (то же, что f44618a?) | Имя канала жеста паники |
| | `f44620b` | — | Строковое действие интента отключения |
| | `f44621c` | — | Строковый заголовок уведомления |
| | `f44622d` | — | Строковый текст уведомления |
| | `f44623e` | — | Субтитр плитки (активировано) |
| | `f44624f` | — | Субтитр плитки (не активировано) |
| **Проверки SDK** | `Build.VERSION.SDK_INT < 31` | — | Разрешение точного будильника |
| | `Build.VERSION.SDK_INT < 33` | — | Доступность requestAddTile |
| | `Build.VERSION.SDK_INT >= 34` | — | Новый API плитки |
| | `Build.VERSION.SDK_INT >= 29` | — | qsTile.setSubtitle, каналы уведомлений |
