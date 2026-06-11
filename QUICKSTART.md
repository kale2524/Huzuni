# 🚀 Быстрый старт - Huzuni AntiCheat

## ⚡ За 5 минут до готово к развертыванию

### Шаг 1: Сборка проекта (2 мин)

```bash
cd /workspaces/Huzuni
mvn clean package -DskipTests
```

**Результат:** `target/huzuni-anticheat-1.0.0.jar` (28 KB)

### Шаг 2: Подготовка сервера

**Требования:**
- Paper 1.16.5+
- Java 11+

### Шаг 3: Установка плагина (1 мин)

```bash
cp target/huzuni-anticheat-1.0.0.jar /path/to/server/plugins/
```

### Шаг 4: Перезагрузка сервера (1 мин)

```
/reload confirm
```

**Или перезапустить сервер целиком**

### Шаг 5: Проверка (1 мин)

В консоли должно появиться:
```
[Huzuni] Loading AntiCheat System...
[Huzuni] Registered 6 anticheat checks
[Huzuni] Config loaded successfully
[Huzuni] AntiCheat System loaded successfully!
```

Введите в игре:
```
/ac stats
```

## 📊 Что было создано?

### ✅ 16 Java классов
- HuzuniPlugin.java - Главный класс
- 6 проверок (Aimbot, Speed, Killaura, NoFall, Flight, BadPackets)
- Менеджеры (Check, Player, Config)
- Обработчики (Listener, Command)
- Утилиты (Logger, MathUtil)

### ✅ Конфигурация
- plugin.yml - Манифест с командами
- config.yml - Конфиг по умолчанию
- pom.xml - Maven build
- build.gradle - Gradle build (альтернатива)

### ✅ Документация
- README.md - Основная документация
- DEPLOYMENT.md - Как установить
- ARCHITECTURE.md - Для разработчиков
- FEATURES.md - Список функций
- QUICKSTART.md - Этот файл

## 🎮 Команды для админов

```bash
# Просмотр статистики
/ac stats

# Инфо об игроке
/ac player Username

# Перезагрузить конфиг
/ac reload

# Сбросить нарушения
/ac reset Username

# Предупредить игрока
/acwarn Username "Reason"

# Забанить игрока
/acban Username "Reason"
```

## ⚙️ Основные параметры config.yml

```yaml
anticheat:
  enabled: true
  violations-threshold: 50        # Порог для предупреждения
  auto-ban-threshold: 100         # Порог для автокика
  violation-decay-ticks: 200      # Когда нарушения снижаются
  notify-admins: true             # Уведомлять админов
  log-to-file: true               # Писать логи
```

## 🔒 Разрешения (Permissions)

| Permission | Доступ |
|-----------|--------|
| `huzuni.admin` | Команды /ac |
| `huzuni.warn` | /acwarn |
| `huzuni.ban` | /acban |
| `huzuni.bypass` | Обход проверок |
| `huzuni.notify` | Уведомления |

## 📁 Где находятся файлы?

После первого запуска:

```
server/
├── plugins/
│   ├── Huzuni-AntiCheat.jar          ← Плагин
│   └── Huzuni/
│       ├── config.yml                 ← Конфиг
│       └── violations.log             ← Логи
├── logs/
│   └── latest.log                     ← Логи сервера
└── ...
```

## 🔍 Отладка

### Проверить работает ли плагин

```bash
# В консоли сервера
/ac stats
```

Вы должны увидеть:
```
=== Статистика AntiCheat ===
Онлайн игроков: 5
Всего нарушений: 23
Активных проверок: 6
```

### Смотреть логи

```bash
tail -f server/plugins/Huzuni/violations.log
```

### Включить больше логов

В сервер-коде можно добавить режим отладки.

## 💡 Примеры использования

### Новый администратор

```
1. Дайте admin разрешение игроку:
   /permission group admins add huzuni.admin

2. Проверьте статистику:
   /ac stats

3. Посмотрите на игрока:
   /ac player SuspiciousPlayer

4. Если много нарушений - кикните:
   /acban SuspiciousPlayer "Using hacks - detected by Huzuni"
```

### Тонкая настройка

Если мало ложных срабатываний:
```yaml
violations-threshold: 100         # Увеличьте порог
auto-ban-threshold: 200
```

Если много ложных срабатываний:
```yaml
violations-threshold: 20          # Уменьшите порог
auto-ban-threshold: 50
```

## 📦 Структура jar файла

Внутри `huzuni-anticheat-1.0.0.jar`:

```
plugin.yml                                  ← Манифест
config.yml                                  ← Конфиг
com/huzuni/anticheat/
├── HuzuniPlugin.class
├── check/
│   ├── Check.class
│   ├── CheckManager.class
│   └── impl/
│       ├── AimbotCheck.class
│       ├── SpeedCheck.class
│       ├── KillauraCheck.class
│       ├── NoFallCheck.class
│       ├── FlightCheck.class
│       └── BadPacketsCheck.class
├── player/
│   ├── PlayerData.class
│   └── PlayerManager.class
├── listener/
│   └── PlayerListener.class
├── command/
│   └── CommandHandler.class
├── config/
│   └── ConfigManager.class
└── util/
    ├── Logger.class
    └── MathUtil.class
```

## 🎯 Проверяемые читы

| Чит | Проверка | Чувствительность |
|-----|---------|-----------------|
| Aimbot | AimbotCheck | Средняя |
| Speed | SpeedCheck | Средняя |
| Killaura | KillauraCheck | Высокая |
| NoFall | NoFallCheck | Средняя |
| Flight | FlightCheck | Высокая |
| BadPackets | BadPacketsCheck | Низкая (отключена) |

## ❓ Частые вопросы

### Q: Плагин не загружается
**A:** Проверьте версию Java (`java -version` должна быть 11+)

### Q: Кажется, не работает
**A:** Введите `/ac stats`. Должна быть информация о плагине

### Q: Слишком много ложных срабатываний
**A:** Увеличьте `violations-threshold` в config.yml

### Q: Нет логов
**A:** Проверьте, что `log-to-file: true` в config.yml

### Q: Как добавить свою проверку?
**A:** См. ARCHITECTURE.md, раздел "Добавление новой проверки"

## 🚨 Что дальше?

1. **Протестируйте** - Подключитесь на сервер и проверьте
2. **Отрегулируйте** - Настройте пороги под вашу ситуацию
3. **Мониторьте** - Смотрите логи первые дни
4. **Расширяйте** - Добавляйте свои проверки по необходимости

## 📞 Поддержка

**Проблемы?**
1. Прочитайте ARCHITECTURE.md
2. Проверьте логи: `tail -f plugins/Huzuni/violations.log`
3. Проверьте конфиг: `cat plugins/Huzuni/config.yml`

**Хотите расширить?**
1. Посмотрите ARCHITECTURE.md
2. Создайте новый класс Check
3. Зарегистрируйте в CheckManager

## 🎉 Готово!

Ваш сервер теперь защищен от читов! 🛡️

Для получения дополнительной информации:
- README.md - Общая информация
- DEPLOYMENT.md - Детальное развертывание
- ARCHITECTURE.md - Разработка и расширение

---

**Версия:** 1.0.0  
**Для Minecraft:** 1.16.5  
**Paper:** 1.16.5+
