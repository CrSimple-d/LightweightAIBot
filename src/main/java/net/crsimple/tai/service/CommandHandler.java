package net.crsimple.tai.service;

import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Chat;

@Service
public class CommandHandler {
    private final MessageService messageService;

    public CommandHandler(MessageService messageService) {
        this.messageService = messageService;
    }

    public void onStart(Chat chat) {
        messageService.sendMessage(chat,"Приветствую! \nДанный бот предоставляет бесплатного ИИ агента!\nПиши в чат и развлекайся :3");
    }
}
