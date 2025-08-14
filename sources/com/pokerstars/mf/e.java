package com.pokerstars.mf;

import org.jetbrains.annotations.NotNull;

public enum e {
    SUCCESS("✅"),
    ERROR("⛔"),
    WARNING("⚠️");
    
    @NotNull
    private final String emojiValue;

    private e(String str) {
        this.emojiValue = str;
    }

    @NotNull
    public final String getEmojiValue() {
        return this.emojiValue;
    }
}
