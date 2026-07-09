package net.crsimple.tai.service;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

import java.util.function.UnaryOperator;

public interface TextMessageService {
    default void sendMessage(SuperGroupData data, String text) {
        sendMessage(data,text,msg -> msg);
    }
    void sendMessage(SuperGroupData data, String text, UnaryOperator<SendMessage> preparing);
}
