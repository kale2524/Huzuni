# Архитектура и разработка

## Структура проекта

```
Huzuni/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/huzuni/anticheat/
│   │   │       ├── HuzuniPlugin.java              # Главный класс плагина
│   │   │       ├── check/                         # Система проверок
│   │   │       │   ├── Check.java                 # Интерфейс проверки
│   │   │       │   ├── CheckManager.java          # Менеджер проверок
│   │   │       │   └── impl/                      # Реализации проверок
│   │   │       │       ├── AimbotCheck.java
│   │   │       │       ├── SpeedCheck.java
│   │   │       │       ├── KillauraCheck.java
│   │   │       │       ├── NoFallCheck.java
│   │   │       │       ├── FlightCheck.java
│   │   │       │       └── BadPacketsCheck.java
│   │   │       ├── player/                        # Управление данными игроков
│   │   │       │   ├── PlayerData.java            # Данные нарушений
│   │   │       │   └── PlayerManager.java         # Менеджер игроков
│   │   │       ├── listener/                      # Обработчики событий
│   │   │       │   └── PlayerListener.java
│   │   │       ├── command/                       # Команды
│   │   │       │   └── CommandHandler.java
│   │   │       ├── config/                        # Конфигурация
│   │   │       │   └── ConfigManager.java
│   │   │       └── util/                          # Утилиты
│   │   │           ├── Logger.java                # Логирование
│   │   │           └── MathUtil.java              # Математические функции
│   │   └── resources/
│   │       ├── plugin.yml                         # Манифест плагина
│   │       └── config.yml                         # Конфиг по умолчанию
│   └── test/                                      # Тесты
├── pom.xml                                        # Maven конфигурация
├── build.gradle                                   # Gradle конфигурация (альтернатива)
├── README.md                                      # Основная документация
├── DEPLOYMENT.md                                  # Руководство развертывания
└── ARCHITECTURE.md                                # Этот файл

```

## Основные компоненты

### 1. HuzuniPlugin.java
Главный класс плагина, отвечает за:
- Инициализацию системы
- Загрузку конфигурации
- Регистрацию слушателей событий
- Управление жизненным циклом плагина

```java
public class HuzuniPlugin extends JavaPlugin {
    private CheckManager checkManager;
    private PlayerManager playerManager;
    private ConfigManager configManager;
}
```

### 2. Check Interface
Интерфейс для всех проверок:

```java
public interface Check {
    String getName();
    String getDescription();
    void check(Player player, PlayerData data);
    boolean isEnabled();
    int getSensitivity();
}
```

Каждая проверка должна реализовать этот интерфейс.

### 3. CheckManager
Управляет всеми активными проверками:
- Регистрация новых проверок
- Планирование периодических проверок
- Управление жизненным циклом проверок

### 4. PlayerData & PlayerManager
Хранят информацию о нарушениях игроков:

```java
public class PlayerData {
    private UUID uuid;
    private int violations;              // Общее количество нарушений
    private Map<String, Integer> checkViolations;  // По типам проверок
    private double averageViolations;    // Среднее значение
}
```

### 5. PlayerListener
Обработчик событий Bukkit:
- Присоединение игрока
- Движение
- Урон от энтити
- Изменение скорости

## Поток данных

```
Event (PlayerMoveEvent, etc)
    ↓
PlayerListener (обработчик события)
    ↓
CheckManager.check(player)
    ↓
Все активные Check-и
    ↓
PlayerData.addViolation()
    ↓
Logger.logViolation()
    ├─→ Консоль
    ├─→ Файл
    ├─→ Уведомление админам
    └─→ Проверка порогов (kick/warn)
```

## Добавление новой проверки

### Шаг 1: Создать класс проверки

```java
package com.huzuni.anticheat.check.impl;

import org.bukkit.entity.Player;
import com.huzuni.anticheat.check.Check;
import com.huzuni.anticheat.player.PlayerData;

public class MyNewCheck implements Check {
    
    @Override
    public String getName() {
        return "MyNewCheck";
    }
    
    @Override
    public String getDescription() {
        return "Описание проверки";
    }
    
    @Override
    public void check(Player player, PlayerData data) {
        // Логика проверки
        if (suspiciousActivity) {
            data.addViolation(getName(), violationAmount);
        }
    }
    
    @Override
    public boolean isEnabled() {
        return true;  // или false для отключения
    }
    
    @Override
    public int getSensitivity() {
        return 2;  // 0-3, где 3 - максимальная чувствительность
    }
}
```

### Шаг 2: Зарегистрировать в CheckManager

В файле `CheckManager.java`, в методе `registerChecks()`:

```java
private void registerChecks() {
    checks.add(new AimbotCheck());
    checks.add(new MyNewCheck());  // ← добавьте сюда
    // ... остальные
}
```

### Шаг 3: Обновить конфиг

В `config.yml`:

```yaml
  checks:
    myNewCheck:
      enabled: true
      sensitivity: 2
```

## Система событий

Плагин слушает следующие события:

| События | Обработчик | Назначение |
|---------|-----------|-----------|
| PlayerJoinEvent | PlayerListener | Инициализация игрока |
| PlayerQuitEvent | PlayerListener | Очистка данных |
| PlayerMoveEvent | PlayerListener | Проверка движения |
| EntityDamageByEntityEvent | PlayerListener | Проверка атак |
| PlayerVelocityEvent | PlayerListener | Проверка скорости |

## Конфигурационная система

Конфиг загружается из `plugins/Huzuni/config.yml`:

```yaml
anticheat:
  enabled: true                      # Глобальное включение
  violations-threshold: 50           # Порог предупреждения
  auto-ban-threshold: 100            # Порог кика
  violation-decay-ticks: 200         # Снижение нарушений
  notify-admins: true                # Уведомления
  log-to-file: true                  # Файловое логирование
  
  checks:
    aimbot:
      enabled: true
      sensitivity: 2
    # ... остальные проверки
```

## Система разрешений (Permissions)

| Permission | Описание |
|-----------|---------|
| `huzuni.admin` | Доступ ко всем команда |
| `huzuni.warn` | Предупреждение игроков |
| `huzuni.ban` | Бан игроков |
| `huzuni.bypass` | Обход всех проверок |
| `huzuni.notify` | Получение уведомлений |

## Логирование

### Уровни логирования

- **INFO**: Инициализация, загрузка конфига
- **WARNING**: Обнаруженные нарушения
- **SEVERE**: Критические ошибки

### Файловое логирование

Логи сохраняются в `plugins/Huzuni/violations.log`:

```
[2024-01-15 14:30:45] Speed detected 15 violations for PlayerName (Total: 75)
[2024-01-15 14:31:20] Aimbot detected 10 violations for PlayerName (Total: 85)
```

## Производительность и оптимизация

### Оптимизации реализованные:

1. **Кэширование данных игроков**
   - HashMap для быстрого доступа O(1)

2. **Асинхронные проверки**
   - Проверки выполняются каждый тик в отдельной задаче

3. **Ограничение вероятности**
   - Некоторые проверки используют вероятностный механизм (random < 0.1)
   - Снижает нагрузку на CPU

4. **Lazy loading конфига**
   - Конфиг загружается только при необходимости

## Тестирование

### Unit тесты

```bash
mvn test
```

### Интеграционное тестирование

1. Создайте локальный Paper сервер
2. Установите плагин
3. Подключитесь и протестируйте:

```
/ac stats
/ac player <ваше_имя>
```

## Отладка

### Включение режима отладки

В `config.yml`:
```yaml
anticheat:
  debug: true  # (если реализовано)
```

### Чтение логов

```bash
tail -f plugins/Huzuni/violations.log
```

### Проверка активных проверок

```
/ac stats
```

## Расширения

### Интеграция с ProtocolLib

Для проверки `BadPacketsCheck` требуется ProtocolLib:

```xml
<dependency>
    <groupId>com.comphenix.protocol</groupId>
    <artifactId>ProtocolLib</artifactId>
    <version>4.7.0</version>
</dependency>
```

### Интеграция с другими плагинами

Можно добавить слушатель для других плагинов:

```java
public void onCustomEvent(CustomPluginEvent event) {
    // Обработка события
}
```

## Безопасность

### Проверки безопасности:

1. ✅ Проверка разрешений перед выполнением команд
2. ✅ Валидация входных данных
3. ✅ Защита от null pointer exceptions
4. ✅ Безопасное логирование

## Версионирование

Следуем семантическому версионированию: `MAJOR.MINOR.PATCH`

- **1.0.0** - Начальный релиз

## Соответствие кодексу

### Соглашения по именованию:

- **Классы**: PascalCase (ClassName)
- **Методы**: camelCase (methodName)
- **Константы**: UPPER_SNAKE_CASE
- **Пакеты**: com.huzuni.anticheat.module

### Форматирование кода:

- 4 spaces для отступа
- Максимум 100 символов на линии
- JavaDoc для публичных методов

## Документирование кода

Добавляйте комментарии для сложной логики:

```java
/**
 * Проверяет расстояние атаки игрока
 * 
 * @param attacker Атакующий игрок
 * @param data     Данные игрока
 * @param target   Цель атаки
 */
private void checkReachViolations(Player attacker, PlayerData data, Entity target) {
    // ...
}
```

