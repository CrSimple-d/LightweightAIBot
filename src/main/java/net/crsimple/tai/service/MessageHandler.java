package net.crsimple.tai.service;

import net.crsimple.tai.service.ai.AIService;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Chat;
import org.telegram.telegrambots.meta.api.objects.Message;

@Service
public class MessageHandler {
    private final WhitelistService whitelistService;
    private final MessageService messageService;
    private final AIService ai;

    public MessageHandler(WhitelistService whitelistService, MessageService messageService, AIService AIService) {
        this.whitelistService = whitelistService;
        this.messageService = messageService;
        this.ai = AIService;
    }

    public void onMessageReceived(Chat chat, Message msg) {
        if(!whitelistService.isAtWhitelist(chat.getUserName())) {
            messageService.sendMessage(chat, "Извините, но вы не включены в белый список :(");
            return;
        }
        messageService.sendMessage(chat,ai.sendRequest(msg.getText()).block().output().get(0).content());
    }
}
