import io.github.cdimascio.dotenv.Dotenv
import org.telegram.telegrambots.bots.TelegramLongPollingBot
import org.telegram.telegrambots.meta.TelegramBotsApi
import org.telegram.telegrambots.meta.api.methods.send.SendMessage
import org.telegram.telegrambots.meta.api.objects.Update
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession

class PanicBot extends TelegramLongPollingBot {

    static void main(String[] args) {
        def dotenv = Dotenv.load()
        def api = new TelegramBotsApi(DefaultBotSession)
        api.registerBot(new PanicBot(dotenv.get("BOT_TOKEN")))
        println "🤖 PanicHelperBot запущен..."
    }

    private final String token
    private final String username = "panichelper_bot"

    PanicBot(String token) {
        this.token = token
    }

    @Override
    String getBotUsername() { return username }

    @Override
    String getBotToken() { return token }

    @Override
    void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.message.hasText()) return
        def chatId = update.message.chatId
        def text = update.message.text.trim()

        switch (text) {
            case "/start":
                sendMessage(chatId, "Здравствуйте! 👋 Я бот, который поможет вам разобраться с паническими атаками.\nВыберите интересующий раздел:", mainMenu())
                break

            case "Что такое паническая атака":
                sendMessage(chatId, "Паническая атака — это внезапный эпизод сильного страха или тревоги, сопровождаемый физическими симптомами. Она не опасна, но требует понимания и внимания.")
                break

            case "Симптомы и причины":
                sendMessage(chatId, "Симптомы: сердцебиение, потливость, дрожь, одышка, страх смерти. Причины: стресс, гормональные сбои, усталость, тревожность, наследственность.")
                break

            case "Как справиться самостоятельно":
                sendMessage(chatId, "🧘 Дышите медленно: вдох через нос, выдох через рот. Сфокусируйтесь на реальности — посчитайте 5 предметов вокруг. Помните, атака безопасна и пройдёт.")
                break

            case "Чего не делать":
                sendMessage(chatId, "🚫 Не убегайте, не пейте алкоголь, не гуглите симптомы. Не пытайтесь подавить атаку. Просто наблюдайте и дышите спокойно.")
                break

            case "Порочный круг паники":
                sendMessage(chatId, "⚙️ Паника усиливает тревогу, тревога усиливает панку. Понимание механизма помогает разорвать этот круг.")
                break

            case "Когда нужна терапия":
                sendMessage(chatId, "🧑‍⚕️ Если атаки мешают жить, появляются избегания или депрессия — стоит обратиться к психологу. КПТ и дыхательные техники помогают.")
                break

            case "Контакты":
                sendMessage(chatId, "📞 Для связи и консультации: @MSL72Rph")
                break

            case "Позвать на помощь":
                sendMessage(chatId, "🚨 Помощь рядом. Сделай медленный вдох. Напиши близкому человеку или позвони на горячую линию. Ты не один.")
                break

            default:
                sendMessage(chatId, "Пожалуйста, выберите раздел из меню ниже:", mainMenu())
                break
        }
    }

    private void sendMessage(Long chatId, String text, ReplyKeyboardMarkup keyboard = null) {
        def msg = new SendMessage(chatId.toString(), text)
        if (keyboard != null) msg.setReplyMarkup(keyboard)
        execute(msg)
    }

    private ReplyKeyboardMarkup mainMenu() {
        def keyboard = new ReplyKeyboardMarkup()
        keyboard.resizeKeyboard = true

        def rows = [
                ["Что такое паническая атака", "Симптомы и причины"],
                ["Как справиться самостоятельно", "Чего не делать"],
                ["Порочный круг паники", "Когда нужна терапия"],
                ["Контакты", "Позвать на помощь"]
        ]

        keyboard.keyboard = rows.collect { row ->
            def keyboardRow = new KeyboardRow()
            row.each { keyboardRow.add(it) }
            keyboardRow
        }

        return keyboard
    }
}
