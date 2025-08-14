package com.geocomply.interfaces;

public interface ILogger {

    public enum Level {
        INFO,
        WARNING,
        ERROR,
        EXCEPTION,
        CRITICAL
    }

    void BuildConfig(Level level, String str, String str2);

    void getCode(Level level, boolean z10, String str);

    void valueOf(Exception exc, boolean z10, String str, String str2);
}
