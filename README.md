[English version → README_EN.md](README_EN.md)

# Self Call — удаление платного шлюза

**com.lalstef.SelfCall, v2.6.0** — платный гейт убран в Hermes-бандле; установлен на устройство.

## Обзор

Данный проект декомпилирует и патчит APK для **Self Call** (package: `com.lalstef.SelfCall`, версия 2.6.0). Приложение симулирует запланированные телефонные звонки с помощью framework Telecom. Платный гейт, блокирующий премиум-функции, был удален из Hermes-бандла.

Патч нацелен на две функции Hermes-bytecode
- `readCache` — всегда возвращает `'owned'`, обходя проверку хранилища
- `t1 / setOwned` — всегда устанавливает `r5=1` (true), предотвращая downstream `JmpFalse` от перехода

## Быстрый старт

```bash
adb uninstall com.lalstef.SelfCall # Удаляем существующее приложение
adb install-multiple patch/SelfCall_nopaywall_signed.apk \
  patch/splits_signed/split_config.arm64_v8a.apk \
  patch/splits_signed/split_config.ru.apk \
  patch/splits_signed/split_config.xxhdpi.apk
```

Если `adb uninstall` завершается с ошибкой `DELETE_FAILED_INTERNAL_ERROR`, удалите приложение вручную, затем повторите установку.

> **Важно:** В этом приложении используются сплит-APKs (`requiredSplitTypes`). Однофайловый `adb install` отвергается; все сплиты должны быть установлены вместе и подписаны тем же ключом.

## Что пропатчено

| Функция | Смещение | Изменение |
|---------|----------|-----------|
| `readCache` | `0x003dabf8` | Всегда возвращает строку `'owned'` через `LoadConstString r0, string_id=24476` затем `Ret r0` |
| `t1 / setOwned` | `0x003db3e6` | Всегда устанавливает `r5=1` через `LoadConstUInt8 r5, UInt8 1` (опкод `0x6E`), делая `r5` truthy, поэтому downstream `JmpFalse` никогда не прыгает |

## Подпись

APK подписан `uber-apk-signer` с поддержкой схем v1, v2, v3:
- Keystore: `patch/debug.keystore` (alias `debug`, pass `android`)
- Схемы подтверждены: v1 + v2 + v3

## Структура проекта

| Каталог | Описание |
|---------|----------|
| `apk/` | Оригинальные APK (base + 3 split_config) |
| `jadx/` | JADX-декомпиляция (Java/ресурсы) |
| `apktool/` | smali-декод (apktool 3.0.3) |
| `analysis/` | анализ: доки, декомпилированный JS, деобфусцированный нативный код, индексы |
| `patch/` | Патчен Hermes-бандл + подписанный APK и сплиты |
| `tools/` | Скрипт патча Hermes (`tools/patch_hbc.py`) |