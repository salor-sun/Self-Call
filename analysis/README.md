[English version → README_EN.md](README_EN.md)

# SelfCall APK — анализ (индекс)

Приложение: **Self Call**, `com.lalstef.SelfCall`, v2.6.0 (versionCode 51), Expo/React Native (новый движок, Hermes), Android.
Назначение: имитация «самозвонка» — по расписанию или по жесту паники (3 переключения экрана вкл/выкл за 1.5 с) приложение через собственный PhoneAccount создаёт входящий звонок из Telecom с заданным именем/номером/рингтоном/аудиосообщением.

Исходные APK: `apk/base.apk` + `split_config.arm64_v8a.apk` + `split_config.ru.apk` + `split_config.xxhdpi.apk`.
Декомпилированный (JADX) код: `source/sources/`, ресурсы: `source/resources/`.

## Что сделано для читаемости

Весь собственный (app-owned) код — маленький; остальные 700+ пакетов — сторонние библиотеки. Подготовлены:

```
analysis/
├ README.md                 ← этот файл (индекс)
├ APP_STRINGS.md            ← строки UI приложения (EN + RU) из res/values*/strings.xml
├ native/
│   ├── MAPPING.md            ← obfuscated ⇄ читаемые имена классов, полный JS-API модулей, константы
│   ├── NATIVE_FLOW.md        ← подробный разбор нативного потока звонка/жеста (с цитатами констант)
│   ├── callengine/           ← переименованные читаемые копии (p290u8.* / реально u8.*):
│   │     CallEngineModule.java, CallAudioRinger.java, IncomingCallHandler.java,
│   │     CallConnection.java, CallAlarmScheduler.java, PhoneAccountStateManager.java
│   ├── panicgesture/         ← PanicGestureModule.java, PanicGestureService.java, PanicTileService.java
│   └── root/                 ← MainActivity.java, MainApplication.java
├ apktool/
│   └── NOTE.md               ← apktool-декод, TRUE smali-имена классов, сверка констант
└ js/
    ├── APP_BEHAVIOR.md       ← детально: экраны, настройки, сценарии, IAP-гейты, паника, контакты
    ├── APP_SOURCE_MAP.md     ← восстановленное дерево исходников приложения (пути Metro) + ключи хранилищ
    ├── FEATURES.md           ← обзор JS-символов/фич
    ├── JS_APP_INDEX.md       ← курированный указатель app-специфичных JS-символов с номерами строк
    ├── symbol_index.tsv      ← все 11 730 вхождений `// Original name: X` → строка
    ├── index.android.bundle.decompiled.js  ← Hermes v96 → псевдо-JS (hermes-dec, 22 МБ, 562k строк)
    ├── index.android.bundle.pretty.js      ← то же, отформатировано js-beautify (32 МБ)
    ├── index.android.bundle.disasm         ← листинг байткода Hermes (32 МБ)
    └── hbc_strings.txt                     ← таблица строк Hermes (9 103 уникальных)
```

Также `apktool/` в корне проекта — полный smali-deкод (`apktool/base/smali_classes*`, `apktool/split_*`).

## Быстрый справочник (самое важное)

- **Собственные пакеты** (JADX-имена → реальные smali): `p290u8` → `u8` = CallEngine Expo-модуль; `p304v8` → `v8` = хелперы PanicGesture; `p026bb` → `bb` = утилиты (null-check).
- **Expo-модули приложения:** `CallEngine` (`p290u8/e.java`) и `PanicGesture` (`panicgesture/a.java`).
- **JS-API CallEngine (24 метода):** `scheduleCall`, `cancelCall`, `cancelAllCalls`, `ringNow`, `getScheduledCalls`, `drainFiredCalls`, `canScheduleExactAlarms`, `isPaused`, `setPaused`, `getPreparedCall`, `setPreparedCall`, `ensurePhoneAccountRegistered`, `getPhoneAccountLabel`, `getDefaultPhoneAccountLabel`, `getSuggestedPhoneAccountLabel`, `setPhoneAccountLabel`, `hasPhoneAccount`, `getPhoneAccountStatus`, `invalidatePhoneAccountVerification`, `getRejectedCallTimestamp`, `clearRejectedCallMarker`, `getDanglingCallTimestamp`, `clearDanglingCallMarker`, `isDndAccessGranted` (+ событие `onScheduledCallsChanged`).
  Полный список и сигнатуры — `native/MAPPING.md` §«JS-Visible CallEngine API».
- **JS-API PanicGesture:** `isArmed`, `setConfigured`, `arm`, `disarm`, `requestAddTile`, событие `onArmedChanged`.
- **Ключи extras Telecom:** `com.lalstef.selfcall.CALL_UUID`, `.CALLER_NAME`, `.RING_MODE`, `.RING_TIMEOUT_MS`, `.AUDIO_MESSAGE`.
- **Intent-actions:** `com.lalstef.selfcall.callengine.FIRE`, `com.lalstef.selfcall.callengine.TRIGGER_PREPARED_CALL`, `com.lalstef.selfcall.panicgesture.DISARM`; системные `BOOT_COMPLETED`, `SCREEN_ON/OFF`.
- **SharedPreferences:** `selfcall-account-state`, `selfcall-call-engine`, `selfcall-call-watchdog`.
- **IAP:** продукт `selfcall_premium_lifetime` (покупка Premium); JS-обвязка в `analysis/js/FEATURES.md`.
- **Deep link / scheme:** `selfcall`, `exp+selfcall`.
- **Разрешения, критичные для работы:** `MANAGE_OWN_CALLS`, `FOREGROUND_SERVICE_PHONE_CALL`, `FOREGROUND_SERVICE_SPECIAL_USE`, `SCHEDULE_EXACT_ALARM`/`USE_EXACT_ALARM`, `RECORD_AUDIO`, `READ/WRITE_CONTACTS`, `SYSTEM_ALERT_WINDOW`, `ACCESS_NOTIFICATION_POLICY`.

Подробности потоков: `analysis/native/NATIVE_FLOW.md`. Что делает UI/JS: `js/APP_BEHAVIOR.md` (основной документ), исходники-подсказки: `js/APP_SOURCE_MAP.md` (восстановленное дерево `app/…`), `js/JS_APP_INDEX.md` + `js/symbol_index.tsv` (символ → строка в decompiled.js). Быстрый переход:
```bash
sed -n '400962,401200p' analysis/js/index.android.bundle.decompiled.js  # CallersListScreen
```

## Патч платного гейта

Скрипт теперь находится в `tools/patch_hbc.py`, готовый пропатченный бандл — в `patch/index.android.bundle`.

Логика звонка/жеста (нативная) — читать `analysis/native/callengine/*`, `panicgesture/*`, затем `NATIVE_FLOW.md`. Исходники под капотом всё ещё ссылаются на сторонние obfuscated-классы (`U0.*`, `Ma.*`, `p0xx` и т.п.) — это библиотеки, их трогать не нужно.

Истинные имена классов — `apktool/NOTE.md`: JADX-префиксы (`p290u8`, `p304v8`) — это переименования JADX; настоящие smali-deскрипторы `Lu8/e;`, `Lu8/u;` и т.д. (пакет `u8`). В smali — `apktool/base/smali_classes*`.

Пересборка APK — `apktool b apktool/base -o out.apk` (+ подпись). Для JS: Hermes-bundle нельзя просто редактировать как JS: нужен обратный путь (hermes-compiler/asm) либо отключение Hermes (`hermesEnabled=false`) на этапе сборки.

Ключевые гейты Premium (для правок) — `selfcall_premium_lifetime`; список платных фич см. `js/APP_BEHAVIOR.md` §IAP.

## apktool

- Декодировано apktool 3.0.3: `apktool/base/` (база), `apktool/split_ru/`, `apktool/split_arm64/`, `apktool/split_xxhdpi/`
- Smali-дерево: `apktool/base/smali_classes*` (настоящие дескрипторы, напр. `Lu8/e;`), ресурсы: `apktool/base/res`
- `apktool b apktool/base -o out.apk` — пересборка (потребуется подпись)
- Сверка истинных имён классов и констант: `analysis/apktool/NOTE.md`
- Проводка проектной раскладки: `patch/` + `tools/` (на корневом уровле)