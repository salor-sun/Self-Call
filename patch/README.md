[English version → README_EN.md](README_EN.md)

# Self Call — удаление платного шлюза (Premium gate patch)

## Что пропатчено

### 1. readCache (функция #11988, offset 0x003dabf8)
- **Было:** Функция читала значение из SyncStorage через `SyncStorage.getString(key)` и сравнивала с 'owned'/'not_owned'.
- **Стало:** Функция сразу возвращает строку `'owned'` через инструкции `LoadConstString r0, string_id=24476` затем `Ret r0`.
- **Байтовый патч (6 байт в offset 0x003dabf8):** `73 00 9c 5f 5c 00`
  - `73 00 9c 5f` = `LoadConstString r0, string_id=24476 ('owned')` (опкод 0x73, Reg8=0x00, UInt16 LE=0x5F9C)
  - `5c 00` = `Ret r0` (опкод 0x5C, Reg8=0x00)

### 2. t1 / setOwned (функция #12007, offset 0x003db3e6)
- **Было:** Загружала аргумент `v` через `LoadParam r5, UInt8 1`, затем проверяла его через `JmpFalse`, записывала в SyncStorage и состояние React.
- **Стало:** Всегда устанавливает `r5 = 1` через `LoadConstUInt8 r5, UInt8 1` (опкод 0x6E), что заставляет downstream `JmpFalse` never jump (r5 always truthy).
- **Байтовый патч (3 байта в offset 0x003db3e6):** `6e 05 01`
  - `6E` = `LoadConstUInt8 r5, UInt8 1` (опкод 0x6E из hbc96.py)
  - `05` = регистр r5
  - `01` = значение 1 (truthy)
- **Результат:** `setState` всегда получает `1` (true), а значение всегда хранится как `'owned'`.

## Готовые артифакты

- `patch/index.android.bundle` — пропатченный Hermes-бандл
- `patch/SelfCall_nopaywall_signed.apk` — подписанный APK (base + 3 сплита)
- `patch/SelfCall_nopaywall_signed.apk.idsig` — файл идентификатора подписи
- `patch/splits_signed/*` — переподписанные сплит APK (arm64_v8a, ru, xxhdpi)
- `patch/debug.keystore` — keystore для подписи

## Как это было построено

1. **Патчи Hermes-бандла:** `python3 tools/patch_hbc.py` — применяет байтовые патчи к `source/resources/assets/index.android.bundle` и пересчитывает SHA1 в `patch/index.android.bundle`.
2. **Внедрениеbundle в APK:** в копию `apk/base.apk` через zip-реPLACE bundle (`adb install-multiple` требует `requiredSplitTypes`).
3. **Подпись:** `java -jar tools/uber-apk-signer.jar -a patch/SelfCall_nopaywall_signed.apk --out patch/SelfCall_nopaywall_signed.apk --ks patch/debug.keystore --ksAlias debug --ksPass android --ksKeyPass android`. Подпись покрыта v1 (Java signing scheme) + v2 (APK Signature Scheme v2) + v3 (APK Signature Scheme v3).

## Установка

```bash
adb uninstall com.lalstef.SelfCall
adb install-multiple patch/SelfCall_nopaywall_signed.apk \
    patch/splits_signed/split_config.arm64_v8a.apk \
    patch/splits_signed/split_config.ru.apk \
    patch/splits_signed/split_config.xxhdpi.apk
```

Если `adb uninstall` завершится с ошибкой `DELETE_FAILED_INTERNAL_ERROR`, удалите приложение вручную через настройки устройства, затем повторите установку.

## Реверт

Восстановить оригинальный bundle можно заменой файла:
```bash
cp source/resources/assets/index.android.bundle patch/index.android.bundle
```
Затем пересобрать и подписать APK или установить оригинальный.