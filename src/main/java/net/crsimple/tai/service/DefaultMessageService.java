package net.crsimple.tai.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.crsimple.tai.TelegramBotInstance;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.Chat;
import org.telegram.telegrambots.meta.api.objects.InputFile;

import java.io.InputStream;
import java.util.UUID;
import java.util.function.UnaryOperator;

@Slf4j
@Service
@Primary
@RequiredArgsConstructor
public class DefaultMessageService implements TextMessageService, ImageMessageService {
    private final TelegramBotInstance telegramBot;

    //SEND TEXT MESSAGE

    public void sendMessage(Chat chat, String message) {
        sendMessage(chat.getId(), message);
    }
    public void sendMessage(long chat, String message) {
        sendMessage(chat, message, msg -> msg);
    }
    @Override
    public void sendMessage(SuperGroupData data, String text, UnaryOperator<SendMessage> preparing) {
        sendMessage(data.chatId(),text,preparing);
    }
    public void sendMessage(long chat, String text, UnaryOperator<SendMessage> preparing) {
        try {
            //creating message
            SendMessage msg = SendMessage.builder()
                    .chatId(chat)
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

    //SEND IMAGE

    public void sendImage(Chat chat, InputStream media) {
        sendImage(chat.getId(),media,builder -> builder);
    }
    public void sendImage(long chat, InputStream media) {
        sendImage(chat,media,builder -> builder);
    }
    @Override
    public void sendImage(SuperGroupData data, InputStream media, UnaryOperator<SendPhoto.SendPhotoBuilder> preparing) {
        sendImage(data.chatId(),media,preparing);
    }
    public void sendImage(long chat, InputStream media, UnaryOperator<SendPhoto.SendPhotoBuilder> preparing) {
        try {
            //builder preparing
            SendPhoto.SendPhotoBuilder builder = SendPhoto.builder();
            preparing.apply(builder);

            //creating message
            SendPhoto msg = builder
                    .chatId(chat)
                    .photo(new InputFile(media, UUID.randomUUID().toString()))
                    .build();

            //message sending
            telegramBot.execute(msg);
        } catch (Exception e) {
            log.error("Failed to send message", e);
        }
    }
}
