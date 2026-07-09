package net.crsimple.tai.service;

import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;

import java.io.InputStream;
import java.util.function.UnaryOperator;

public interface ImageMessageService {
    default void sendImage(SuperGroupData data, InputStream media) {
        sendImage(data,media,builder -> builder);
    }
    void sendImage(SuperGroupData data, InputStream media, UnaryOperator<SendPhoto.SendPhotoBuilder> preparing);
}
