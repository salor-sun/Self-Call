[English version → APP_STRINGS_EN.md](APP_STRINGS_EN.md)

# App User-Facing Strings — строки пользовательского интерфейса приложения

Небиблиотечные пользовательские строки из ресурсов приложения (values/ и values-ru/). Отфильтрованы очевидные названия библиотек/фреймворков (Expo, React Native, AndroidX и т.д.).

## EN + RU

| String Name | English | Russian |
|-------------|---------|---------|
| `call_engine_channel_name` | Call engine | Механизм вызовов |
| `call_engine_suggested_account_label` | Mobile | Мобильный |
| `call_engine_call_in_progress` | Call in progress | Текущий вызов |
| `call_notification_answer_action` | Answer | Ответить |
| `call_notification_answer_video_action` | Video | Видео |
| `call_notification_decline_action` | Decline | Отклонить |
| `call_notification_hang_up_action` | Hang Up | Завершить |
| `call_notification_incoming_text` | Incoming call | Входящий вызов |
| `call_notification_ongoing_text` | Ongoing call | Текущий вызов |
| `call_notification_screening_text` | Screening an incoming call | Фильтрация входящего вызова |
| `panic_channel_name` | Prepared call | Подготовленный вызов |
| `panic_notification_disarm` | Disarm | Отключить |
| `panic_notification_text` | Press the power button 3 times quickly to trigger your prepared call. Tap Disarm to turn this off. | Быстро нажмите кнопку питания 3 раза, чтобы запустить подготовленный вызов. Нажмите «Отключить», чтобы выключить. |
| `panic_notification_title` | Prepared call gesture active | Жест подготовленного вызова активен |
| `panic_tile_armed` | Armed | Активирован |
| `panic_tile_disarmed` | Off | Выключен |
| `panic_tile_label` | Prepared call | Подготовленный вызов |
| `app_name` | Self Call | Self Call |

## app_name

Название приложения — "Self Call" как в английской, так и в русской локали.

## Строки,referenced native кодом

Следующие строки затрагиваются нативным кодом (call-engine и panicgesture):

- `call_engine_channel_name` / `call_engine_suggested_account_label` — модуль CallEngine
- `call_notification_* actions` — действия уведомлений Telecom
- `panic_channel_name` — имя канала жеста паники
- `panic_notification_*` / `panic_tile_*` — строки плитки/уведомления жеста паники
