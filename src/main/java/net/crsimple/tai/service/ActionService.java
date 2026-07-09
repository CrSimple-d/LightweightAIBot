package net.crsimple.tai.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.crsimple.tai.TelegramBotInstance;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.function.UnaryOperator;

@Slf4j
@Service
@RequiredArgsConstructor
public class ActionService {

    private final TelegramBotInstance telegramBotInstance;

    public void setTyping(long chatId) {
        setAction(chatId,Action.TYPING);
    }
    public void setTyping(SuperGroupData data) {
        setAction(data,Action.TYPING);
    }

    public void setAction(long chatId, Action action) {
        setAction(chatId,action.id, builder -> builder);
    }
    public void setAction(SuperGroupData data, Action action) {
        setAction(data.chatId(),action.id,builder -> builder.messageThreadId(data.threadId()));
    }

    private void setAction(long chatId, String action, UnaryOperator<SendChatAction.SendChatActionBuilder> preparing) {
        try {
            SendChatAction.SendChatActionBuilder builder = SendChatAction.builder();
            preparing.apply(builder);

            SendChatAction act = builder
                    .chatId(chatId)
                    .action(action)
                    .build();

            telegramBotInstance.execute(act);

        } catch (TelegramApiException e) {
            log.info("failed to set action");
        }
    }

    @RequiredArgsConstructor
    public enum Action {
        TYPING("typing"),
        PHOTO_UPLOADING("upload_photo"),
        VIDEO_RECORDING("record_video"),
        VIDEO_UPLOADING("upload_video"),
        VOICE_RECORDING("record_voice"),
        VOICE_UPLOADING("upload_voice"),
        DOCUMENT_UPLOADING("upload_document"),
        STICKER_CHOOSING("choose_sticker"),
        LOCATION_CHOOSING("choose_sticker");

        private final String id;
    }
}
