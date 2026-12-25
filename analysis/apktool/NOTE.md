[English version → NOTE_EN.md](NOTE_EN.md)

# Примечание о декодировании apktool

## Версия apktool
- `apktool --version`: 3.0.3
- Команда декодирования: `apktool d -f -o apktool/base apk/base.apk`
- Команды декодирования сплитов:
  - `apktool d -f -o apktool/split_ru apk/split_config.ru.apk`
  - `apktool d -f -o apktool/split_arm64 apk/split_config.arm64_v8a.apk`
  - `apktool d -f -o apktool/split_xxhdpi apk/split_config.xxhdpi.apk`

## Директории и размеры вывода
- `apktool/base/` — 178 Мб (классы base classes.dex + ресурсы)
- `apktool/split_ru/` — 104 Кб (сплит локали ru)
- `apktool/split_arm64/` — 17 Мб (нативные библиотеки arm64)
- `apktool/split_xxhdpi/` — 540 Кб (ресурсы xxhdpi)
- Директории `source/` и `apk/` НЕ изменялись

## Отображение истинных имен классов (JADX → Smali)

JADX декомпиляция использует `p290u8` как обфусцированное имя пакета. Истинный smali пакет — `u8`. Дескрипторы классов используют формат `Lu8/...`.

| Путь декомпилированного JADX | Истинный дескриптор smali | Роль |
|---|---|---|
| `p290u8/e.java` (ModuleDefinition) | `Lu8/e` | CallEngineModule — модуль Expo, регистрирующий весь функционал вызова/telecom |
| `p290u8/u.java` (audio ringer) | `Lu8/u` | CallAudioRinger — управляет режимом аудио (переопределение рингера, DND, воспроизведение MediaPlayer) |
| `p290u8/d.java` (incoming-call handler) | `Lu8/d` | IncomingCallHandler — создает входящие вызовы Telecom через `TelecomManager.addNewIncomingCall` |
| `p290u8/m.java` (Connection subclass) | `Lu8/m` | CallConnection — подкласс Android `Connection`, управляющий состоянием вызова (ответ/отказ/hold/отключение) |
| `p290u8/h.java` (alarm scheduler) | `Lu8/h` | CallAlarmScheduler — планирует/отменяет будильники через `AlarmManager` + `PendingIntent` → `AlarmReceiver` |
| `p290u8/n.java` (PhoneAccount/Tile state) | `Lu8/n` | PhoneAccountStateManager — регистрирует/отменяет регистрацию `PhoneAccount`, управляет состоянием SharedPreferences |
| `p290u8/i.java` (call engine state) | `Lu8/i` | CallEngineState — управляет сохраненными запланированными/исполненными вызовами через ключи SharedPreferences "scheduled", "fired", "paused" |
| `p290u8/q.java` (RingParams) | `Lu8/q` | RingParams — класс данных, содержащий имя абонента, номер, режим звонка, длительность, аудиосообщение |
| `p290u8/f.java` (call params parser) | `Lu8/f` | CallParamsParser — извлекает поля из объектов JSON `q` |
| `p304v8/h.java` (resource id constants) | `Lv8/h` | ID ресурсов (drawable `f44618a` = 2131231157) |

**Ключевое 발견ение**: `p290u8` — это переименование JADX. Истинный пакет в декомпилированном smali — `u8`. Все пути `p290u8/*.java` соответствуют дескрипторам smali `Lu8/` с префиксом `Lu8/`.

## Проверка строковых констант (из smali)

Все строковые константы проверены на точное соответствие в файлах smali:

| Константа | Расположение в smali | Проверено |
|---|---|---|
| `com.lalstef.selfcall.callengine.FIRE` | `u8/h.smali:356` | ✓ |
| `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL` | `com/lalstef/selfcall/panicgesture/PanicGestureService.smali:256`<br>`com/lalstef/selfcall/callengine/PreparedCallReceiver.smali:105` | ✓ |
| `com.lalstef.selfcall.CALL_UUID` | `u8/d.smali:445` | ✓ |
| `com.lalstef.selfcall.CALLER_NAME` | `u8/d.smali:454` | ✓ |
| `com.lalstef.selfcall.RING_MODE` | `u8/d.smali:471` | ✓ |
| `com.lalstef.selfcall.RING_TIMEOUT_MS` | `u8/d.smali:506` | ✓ |
| `com.lalstef.selfcall.AUDIO_MESSAGE` | `u8/d.smali:515` | ✓ |
| `selfcall-account-state` | `u8/n.smali:55` | ✓ |
| `selfcall-call-engine` | `u8/i.smali:70` | ✓ |
| `panic-gesture` | `com/lalstef/selfcall/panicgesture/a.smali:26`<br>`com/lalstef/selfcall/panicgesture/PanicGestureService.smali:52,348`<br>`com/lalstef/selfcall/panicgesture/PanicTileService.smali:24` | ✓ |
| `com.lalstef.selfcall.panicgesture.DISARM` | `com/lalstef/selfcall/panicgesture/PanicGestureService.smali:454,843`<br>`com/lalstef/selfcall/panicgesture/a$k.smali:87`<br>`com/lalstef/selfcall/panicgesture/PanicTileService.smali:311` | ✓ |

## Расхождения с `analysis/native/MAPPING.md`

- **Основных расхождений не найдено**. `MAPPING.md` последовательно использует `com.lalstef.selfcall.*`, что соответствует smali-проверенным константам.
- Таблица отображения в `MAPPING.md` правильно отображает JADX `p290u8/*.java` на дескрипторы smali `Lu8/...`.

## Расхождения с `analysis/native/NATIVE_FLOW.md`

- **Строка 77**: Ссылается на `com.lalstef.p042selfcall.callengine.a.f33203a.c(context)` — сегмент `p042selfcall` не появляется в коде smali. smali `a.smali` (CallConnectionService) использует пакет `com.lalstef.selfcall.callengine`. Это, вероятно, опечатка, где `p042` было неправильно вставлено; правильная ссылка, скорее всего, должна быть `com.lalstef.selfcall.callengine.a.f33203a.c(context)`.

## Примечание о пересборке

- `apktool b` может пересобрать APK из директории `apktool/`.
- Истинные дескрипторы классов записаны в `analysis/apktool/NOTE.md`.
- Декодированное дерево smali разделено между `apktool/base/smali/` и `apktool/base/smali_classes2/` (классы приложения находятся в `smali_classes2`: `u8/`, `v8/`, `com/lalstef/selfcall/`, ...). Сплиты: `apktool/split_*/`.
