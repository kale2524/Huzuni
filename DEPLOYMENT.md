# Руководство по развертыванию

## Быстрый старт

### 1. Сборка проекта

Использовать Maven:
```bash
cd /workspaces/Huzuni
mvn clean package -DskipTests
```

Готовый JAR: `target/huzuni-anticheat-1.0.0.jar`

### 2. Установка на Paper сервер

1. Скопируйте JAR файл в папку `plugins/`:
```bash
cp target/huzuni-anticheat-1.0.0.jar /path/to/server/plugins/
```

2. Перезагрузите сервер:
```
/reload confirm
```

или перезапустите сервер полностью.

### 3. Проверка установки

В консоли сервера должно появиться:
```
[Huzuni] Loading AntiCheat System...
[Huzuni] Registered 6 anticheat checks
[Huzuni] Config loaded successfully
[Huzuni] AntiCheat System loaded successfully!
```

### 4. Использование команд

```bash
# Просмотр статистики
/ac stats

# Информация об игроке
/ac player <имя>

# Перезагрузить конфиг
/ac reload

# Сбросить нарушения игрока
/ac reset <имя>
```

## Структура файлов

После первого запуска создастся папка `plugins/Huzuni/`:

```
plugins/Huzuni/
├── config.yml           # Конфигурация плагина
├── violations.log       # Логи нарушений
└── (остальные файлы)
```

## Системные требования

| Компонент | Требование |
|-----------|-----------|
| ОС | Linux, Windows, macOS |
| Java | 11+ (для запуска) |
| Paper | 1.16.5+ |
| Память | 256MB+ |

## Системные требования для разработки

| Компонент | Версия |
|-----------|--------|
| Java JDK | 11+ |
| Maven | 3.6.0+ |
| Git | 2.0+ |

## Устранение неполадок

### Плагин не загружается

1. Проверьте консоль на ошибки
2. Убедитесь, что версия Java >= 11
3. Проверьте, что файл находится в `plugins/`
4. Перезагрузитесь

### Проверки не работают

1. Проверьте конфиг: `/ac reload`
2. Убедитесь, что проверки включены в `config.yml`
3. Проверьте логи: `tail -f plugins/Huzuni/violations.log`

### Слишком много ложных срабатываний

Уменьшите чувствительность в `config.yml`:
```yaml
anticheat:
  violations-threshold: 100  # Увеличьте значение
  auto-ban-threshold: 200    # Увеличьте значение
```

## Настройка параметров

### config.yml

```yaml
anticheat:
  # Включить/отключить систему
  enabled: true
  
  # Порог для предупреждения игрока
  violations-threshold: 50
  
  # Порог для автоматического кика
  auto-ban-threshold: 100
  
  # Как быстро снижаются нарушения (в тиках)
  violation-decay-ticks: 200
  
  # Отправлять ли уведомления админам
  notify-admins: true
  
  # Логировать ли в файл
  log-to-file: true
```

## Проверка работы

### Тест в игре

1. Подключитесь к серверу
2. Введите команду:
```
/ac stats
```

Вы должны увидеть статистику системы.

3. Проверьте свои нарушения:
```
/ac player <ваше имя>
```

### Тест логирования

```bash
tail -f plugins/Huzuni/violations.log
```

Должны видны записи об обнаруженных нарушениях.

## Производительность

Рекомендуемые настройки для разных размеров серверов:

### Малый сервер (< 20 игроков)
```yaml
violations-threshold: 30
auto-ban-threshold: 50
violation-decay-ticks: 100
```

### Средний сервер (20-100 игроков)
```yaml
violations-threshold: 50        # Default
auto-ban-threshold: 100         # Default
violation-decay-ticks: 200      # Default
```

### Большой сервер (> 100 игроков)
```yaml
violations-threshold: 100
auto-ban-threshold: 200
violation-decay-ticks: 300
```

## Обновление

Для обновления плагина:

1. Остановите сервер
2. Замените JAR файл на новый
3. Удалите старый конфиг (если нужны новые параметры)
4. Перезагрузите сервер

## Обратная связь

При возникновении проблем, создавайте issue в репозитории с:
- Версией Paper
- Версией Java
- Полные логи ошибок
- Описание проблемы

## Лицензия

Хузуни © 2024. MIT License

