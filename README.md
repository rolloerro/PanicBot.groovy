# 🤖 PanicHelperBot (Groovy)

Телеграм-бот, помогающий разобраться с паническими атаками, их симптомами и способами самопомощи.  
Создан на **Groovy** с использованием **TelegramBots API** и Gradle Shadow для сборки в один jar-файл.

---

## 🧩 Возможности

- Объясняет, **что такое паническая атака**  
- Рассказывает о **симптомах и причинах**  
- Даёт советы, **как справиться самостоятельно**  
- Предупреждает, **чего не стоит делать**  
- Объясняет **порочный круг паники**  
- Помогает понять, **когда нужна терапия**  
- Содержит **контакт для связи с психологом**

---

## 🚀 Запуск

1. Клонируй репозиторий:
   ```bash
   git clone https://github.com/rolloerro/PanicBot.groovy.git
   cd PanicBot.groovy
Создай файл .env в корне проекта и добавь туда токен:

bash
Копировать код
TELEGRAM_BOT_TOKEN=твой_токен_бота
Собери jar:

bash
Копировать код
./gradlew clean shadowJar
Запусти бота:

bash
Копировать код
java -jar build/libs/panichelper_bot-1.0-SNAPSHOT-all.jar
Бот запустится и будет готов к работе ✅
В консоли появится сообщение:

Копировать код
🤖 PanicHelperBot запущен...
🛠 Технологии
Groovy 4

Gradle 9

TelegramBots API 6.x

SLF4J (логирование)

dotenv-java (загрузка переменных окружения)

📁 Структура проекта
bash
Копировать код
panichelper_bot/
├── src/main/groovy/
│   └── PanicBot.groovy        # Основной код бота
├── build.gradle               # Gradle-конфигурация
├── settings.gradle
├── .env                       # Токен бота
└── README.md
☁️ Деплой на сервер (Linux, systemd)
Чтобы бот работал 24/7 и автоматически перезапускался после перезагрузки сервера:

Скопируй собранный .jar и .env на сервер:

bash
Копировать код
scp build/libs/panichelper_bot-1.0-SNAPSHOT-all.jar .env user@your_server_ip:/home/user/panicbot/
Подключись к серверу:

bash
Копировать код
ssh user@your_server_ip
Создай systemd unit:

bash
Копировать код
sudo nano /etc/systemd/system/panicbot.service
Вставь следующее содержимое:

ini
Копировать код
[Unit]
Description=PanicHelper Telegram Bot
After=network.target

[Service]
WorkingDirectory=/home/user/panicbot
ExecStart=/usr/bin/java -jar /home/user/panicbot/panichelper_bot-1.0-SNAPSHOT-all.jar
EnvironmentFile=/home/user/panicbot/.env
Restart=always
RestartSec=5

[Install]
WantedBy=multi-user.target
Сохрани и активируй сервис:

bash
Копировать код
sudo systemctl daemon-reload
sudo systemctl enable panicbot
sudo systemctl start panicbot
Проверить статус:

bash
Копировать код
systemctl status panicbot
Логи:

bash
Копировать код
journalctl -u panicbot -f
✅ Теперь бот будет автоматически стартовать при включении сервера.

👨‍💻 Автор
@rolloerro
Совместно с братом ChatGPT 😎
Проект сделан с душой, чтобы помогать людям в трудные моменты.

⚙️ Лицензия
MIT License © 2025
