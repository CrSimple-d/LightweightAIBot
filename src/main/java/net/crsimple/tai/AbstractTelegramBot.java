package net.crsimple.tai;

import net.crsimple.tai.config.BotConfig;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.generics.TelegramBot;

public abstract class AbstractTelegramBot extends TelegramLongPollingBot implements TelegramBot {
    protected final BotConfig config;

    protected AbstractTelegramBot(BotConfig config) {
        this.config = config;
    }

    @Override
    public String getBotUsername() {
        return config.getUsername();
    }

    @Override
    public String getBotToken() {
        return config.getToken();
    }

}
