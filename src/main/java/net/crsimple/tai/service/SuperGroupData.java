package net.crsimple.tai.service;

import org.telegram.telegrambots.meta.api.objects.Chat;

public record SuperGroupData(long chatId, int threadId) {
    public static SuperGroupData of(long chatId, int threadId) {
        return new SuperGroupData(chatId,threadId);
    }
    public static SuperGroupData of(Chat chatId, int threadId) {
        return new SuperGroupData(chatId.getId(),threadId);
    }
    public boolean hasThreadId() {
        return threadId != -1;
    }
    public SuperGroupData withThreadId(int threadId) {
        return of(chatId,threadId);
    }
}
