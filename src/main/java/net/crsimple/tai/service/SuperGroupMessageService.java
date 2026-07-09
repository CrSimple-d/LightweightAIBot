package net.crsimple.tai.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.crsimple.tai.TelegramBotInstance;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;

import java.io.InputStream;
import java.util.UUID;
import java.util.function.UnaryOperator;

@Slf4j
@Service
@Qualifier("supergroup")
@RequiredArgsConstructor
public class SuperGroupMessageService implements TextMessageService, ImageMessageService {
    private final TelegramBotInstance telegramBot;

    //SEND TEXT MESSAGE

    @Override
    public void sendMessage(SuperGroupData data, String text, UnaryOperator<SendMessage> preparing) {
        if(!checkChatData(data)) return;
        try {
            //creating message
            SendMessage msg = SendMessage.builder()
                    .chatId(data.chatId())
                    .messageThreadId(data.threadId())
                    .text(text)
                    .build();

            //Message preparing
            preparing.apply(msg);

            //message sending
            telegramBot.execute(msg);
        } catch (Exception e) {
            log.error("Failed to send message", e);
        }
    }

    //SEND IMAGE MESSAGE

    @Override
    public void sendImage(SuperGroupData data, InputStream media, UnaryOperator<SendPhoto.SendPhotoBuilder> preparing) {
        if (!checkChatData(data)) return;
        try {
            //builder preparing
            SendPhoto.SendPhotoBuilder builder = SendPhoto.builder();
            preparing.apply(builder);

            //creating message
            SendPhoto msg = builder
                    .chatId(data.chatId())
                    .messageThreadId(data.threadId())
                    .photo(new InputFile(media, UUID.randomUUID().toString()))
                    .build();

            //message sending
            telegramBot.execute(msg);
        } catch (Exception e) {
            log.error("Failed to send message", e);
        }
    }

    /**
     * @return true if {@code data} is correct
     */
    private boolean checkChatData(SuperGroupData data) {
        if (!data.hasThreadId()) {
            log.error("Failed to send message: hasn't message thread id");
            return false;
        }
        return true;
    }
}
