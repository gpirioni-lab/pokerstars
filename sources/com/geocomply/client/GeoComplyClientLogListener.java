package com.geocomply.client;

@Deprecated
public interface GeoComplyClientLogListener {

    public enum LogLevel {
        INFO,
        WARNING,
        ERROR
    }

    void onLogUpdated(LogLevel logLevel, String str);
}
