package net.crsimple.tai.service;

import net.crsimple.tai.service.ai.AIService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Chat;
import org.telegram.telegrambots.meta.api.objects.Message;

@Service
public class MessageHandler {
    private final WhitelistService whitelistService;
    private final DefaultMessageService messageService;
    private final AIService ai;

    private final ActionService actionService;

    public MessageHandler(WhitelistService whitelistService, @Lazy DefaultMessageService messageService, AIService AIService,
                          @Lazy ActionService actionService) {
        this.whitelistService = whitelistService;
        this.messageService = messageService;
        this.ai = AIService;
        this.actionService = actionService;
    }

    public void onMessageReceived(Chat chat, Message msg) {
        String text = msg.getText();
        if (!chat.isUserChat() && !text.startsWith("!")) return;
        else text = text.replaceFirst("!","");

        if(!whitelistService.isAtWhitelist(msg.getFrom().getUserName())) {
            messageService.sendMessage(chat, "Извините, но вы не включены в белый список :(");
            return;
        }

        actionService.setTyping(chat.getId());
        messageService.sendMessage(chat.getId(),ai.sendRequest(text).block().output().get(0).content(),
                $msg -> {$msg.enableMarkdown(true); $msg.setReplyToMessageId(msg.getMessageId()); return $msg;});
    }
}
