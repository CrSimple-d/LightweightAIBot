package net.crsimple.tai;

import net.crsimple.tai.config.BotConfig;
import net.crsimple.tai.service.CommandHandler;
import net.crsimple.tai.service.MessageHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class TelegramBotInstance extends AbstractTelegramBot {
    private final MessageHandler messageHandler;
    private final CommandHandler commandHandler;

    @Autowired
    public TelegramBotInstance(BotConfig botConfig, MessageHandler messageHandler, CommandHandler commandHandler) {
        super(botConfig);
        this.messageHandler = messageHandler;
        this.commandHandler = commandHandler;
    }

    @Override
    public void onUpdateReceived(Update u) {
        if (u.hasMessage() && u.getMessage().hasText()) {
            String text = u.getMessage().getText();
            if(text.startsWith("/")) {
                commandHandler.onStart(u.getMessage().getChat());
            } else {
                messageHandler.onMessageReceived(u.getMessage().getChat(), u.getMessage());
            }
        }
    }
}
