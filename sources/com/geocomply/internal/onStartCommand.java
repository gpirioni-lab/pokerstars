package com.geocomply.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.geocomply.client.getCode;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class onStartCommand implements BaseFinalStageWorker {
    private static onStartCommand BuildConfig = null;
    private static int valueOf = 4;
    private final ExecutorService CancelReason;
    private final ExecutorService getCode;
    private final Executor values;

    private onStartCommand(ExecutorService executorService, ExecutorService executorService2, Executor executor) {
        this.CancelReason = executorService;
        this.getCode = executorService2;
        this.values = executor;
    }

    public static onStartCommand getCode() {
        if (BuildConfig == null) {
            try {
                valueOf = Math.max(((Integer) ((Class) getCode.CancelReason(62 - (ViewConfiguration.getKeyRepeatDelay() >> 16), AndroidCharacter.getMirror('0') + 10979, (char) (30573 - TextUtils.indexOf("", '0')))).getMethod("setLogEventListener", (Class[]) null).invoke((Object) null, (Object[]) null)).intValue(), 2);
                BuildConfig = new onStartCommand();
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        return BuildConfig;
    }

    public final ExecutorService BuildConfig() {
        return this.getCode;
    }

    public final ExecutorService CancelReason() {
        return this.CancelReason;
    }

    public final Executor values() {
        return this.values;
    }

    static class BuildConfig implements Executor {
        private final Handler getCode;

        private BuildConfig() {
            this.getCode = new Handler(Looper.getMainLooper());
        }

        public final void execute(Runnable runnable) {
            this.getCode.post(runnable);
        }

        /* synthetic */ BuildConfig(byte b10) {
            this();
        }
    }

    private onStartCommand() {
        this(Executors.newSingleThreadExecutor(), Executors.newFixedThreadPool(valueOf), new BuildConfig((byte) 0));
    }
}
