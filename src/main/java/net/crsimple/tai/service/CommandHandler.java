package net.crsimple.tai.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Chat;

@Service
public class CommandHandler {
    private final DefaultMessageService messageService;

    public CommandHandler(@Lazy DefaultMessageService messageService) {
        this.messageService = messageService;
    }

    public void onStart(Chat chat) {
        if (!chat.isUserChat()) return;
        messageService.sendMessage(chat,"Приветствую! \nДанный бот предоставляет бесплатного ИИ агента!\nПиши в чат и развлекайся :3");
    }
}
