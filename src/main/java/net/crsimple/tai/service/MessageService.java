package net.crsimple.tai.service;

import lombok.extern.slf4j.Slf4j;
import net.crsimple.tai.TelegramBotInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Chat;
import org.telegram.telegrambots.meta.api.objects.Message;

@Slf4j
@Service
public class MessageService {
    private TelegramBotInstance telegramBot;

    @Autowired
    public MessageService(@Lazy TelegramBotInstance telegramBot) {
        this.telegramBot = telegramBot;
    }

    public void sendMessage(Chat chat, Message message) {
        sendMessage(chat.getId(), message);
    }
    public void sendMessage(long chat, Message message) {
        sendMessage(chat, message.getText());
    }
    public void sendMessage(Chat chat, String message) {
        sendMessage(chat.getId(), message);
    }
    public void sendMessage(long chat, String text) {
        try {
            SendMessage msg = SendMessage.builder()
                    .chatId(chat)
                    .text(text)
                    .build();
            msg.enableMarkdown(true);
            telegramBot.execute(msg);
        } catch (Exception e) {
            log.error("Failed to send message", e);
        }
    }
}
