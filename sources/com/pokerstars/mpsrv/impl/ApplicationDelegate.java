package com.pokerstars.mpsrv.impl;

import android.app.Application;
import android.content.Context;
import org.jetbrains.annotations.NotNull;

public interface ApplicationDelegate {

    public static final class DefaultImpls {
        public static void onApplicationRestart(@NotNull ApplicationDelegate applicationDelegate) {
        }
    }

    @NotNull
    Context getApplicationContext();

    @NotNull
    Application getApplicationInstance();

    void onApplicationRestart();
}
