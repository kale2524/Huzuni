# Huzuni AntiCheat - Paper 1.16.5

Продвинутая система защиты от читеров для Minecraft сервера Paper версии 1.16.5 на Java 16.

## Возможности

### Проверки (Checks)
- **Aimbot Detection** - Обнаружение ботов для прицеливания и aim-assist
- **Speed Detection** - Выявление модов на ускорение
- **Killaura Detection** - Обнаружение килауры и reach хаков
- **NoFall Detection** - Защита от no-fall damage читов
- **Flight Detection** - Обнаружение полета в режиме выживания
- **BadPackets Detection** - Проверка на деформированные пакеты (требует ProtocolLib)

### Функции
- ✅ Система накопления нарушений
- ✅ Автоматический кик при превышении порога
- ✅ Логирование в файл
- ✅ Уведомление админов в реальном времени
- ✅ Команды управления (reload, stats, player info)
- ✅ Настраиваемые пороги и чувствительность
- ✅ Система обхода для администраторов (permission: huzuni.bypass)

## Требования

- **Java 16+**
- **Paper 1.16.5** (или выше)
- **Gradle** для сборки

## Установка

### Сборка проекта

```bash
gradle build
```

JAR файл будет создан в `build/libs/Huzuni-AntiCheat-1.0.0.jar`

### Установка на сервер

1. Скопируйте JAR файл в папку `plugins/` на вашем сервере
2. Перезагрузите сервер: `/reload` или перезапустите его
3. AntiCheat автоматически создаст конфиг в `plugins/Huzuni/config.yml`

## Команды

| Команда | Описание | Permission |
|---------|---------|-----------|
| `/ac reload` | Перезагрузить конфиг | huzuni.admin |
| `/ac stats` | Показать статистику | huzuni.admin |
| `/ac player <имя>` | Информация об игроке | huzuni.admin |
| `/ac reset <имя>` | Сбросить нарушения | huzuni.admin |
| `/acwarn <игрок> <причина>` | Предупредить игрока | huzuni.warn |
| `/acban <игрок> <причина>` | Забанить игрока | huzuni.ban |

## Конфигурация

### config.yml

```yaml
anticheat:
  enabled: true
  violations-threshold: 50        # Порог для предупреждения
  auto-ban-threshold: 100         # Порог для автокика
  violation-decay-ticks: 200      # Тики для снижения нарушений
  notify-admins: true             # Уведомлять ли админов
  log-to-file: true               # Логировать ли в файл
  
  checks:
    aimbot:
      enabled: true
      sensitivity: 2
    speed:
      enabled: true
      sensitivity: 2
    killaura:
      enabled: true
      sensitivity: 3
    # ... и т.д.
```

## Permissions

```
huzuni.admin     - Доступ к команде /ac
huzuni.warn      - Может предупреждать игроков
huzuni.ban       - Может банить игроков
huzuni.bypass    - Обход проверок
huzuni.notify    - Получать уведомления о нарушениях
```

## Разработка

### Структура проекта

```
src/
├── main/
│   ├── java/com/huzuni/anticheat/
│   │   ├── HuzuniPlugin.java          # Главный класс плагина
│   │   ├── check/                     # Система проверок
│   │   │   ├── Check.java             # Интерфейс для проверок
│   │   │   ├── CheckManager.java      # Управление проверками
│   │   │   └── impl/                  # Реализация проверок
│   │   ├── player/                    # Управление данными игроков
│   │   │   ├── PlayerData.java        # Данные о нарушениях
│   │   │   └── PlayerManager.java     # Менеджер игроков
│   │   ├── listener/                  # Обработчики событий
│   │   ├── command/                   # Команды
│   │   ├── config/                    # Конфигурация
│   │   └── util/                      # Утилиты
│   └── resources/
│       ├── plugin.yml                 # Манифест плагина
│       └── config.yml                 # Конфиг по умолчанию
└── build.gradle                       # Gradle конфигурация
```

### Добавление новой проверки

1. Создайте класс, реализующий `Check`:

```java
public class MyCheck implements Check {
    @Override
    public String getName() {
        return "MyCheck";
    }
    
    @Override
    public String getDescription() {
        return "Описание проверки";
    }
    
    @Override
    public void check(Player player, PlayerData data) {
        // Логика проверки
        if (suspiciousActivity) {
            data.addViolation(getName(), 1);
        }
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
    
    @Override
    public int getSensitivity() {
        return 2;
    }
}
```

2. Зарегистрируйте проверку в `CheckManager.registerChecks()`

## Логирование

Логи хранятся в `plugins/Huzuni/violations.log` с форматом:
```
[2024-01-15 14:30:45] Speed detected 15 violations for PlayerName (Total: 75)
```

## Производительность

- ✅ Оптимизирована для серверов с 100+ игроков
- ✅ Проверки выполняются асинхронно
- ✅ Минимальное использование памяти благодаря HashMap кэшированию

## Лицензия

MIT License - Свободно используйте в своих целях

## Поддержка

По вопросам и предложениям создавайте Issue или Pull Request в репозитории.

## Заметки

- Система не банит автоматически, а только кикает при критическом пороге
- Для полной функциональности рекомендуется установить ProtocolLib
- Система хорошо работает на Paper, может быть несовместима с другими форками Spigot

---

**Версия:** 1.0.0  
**Для Minecraft:** 1.16.5  
**Java требуемая:** 16+
