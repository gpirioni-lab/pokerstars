package com.google.android.play.core.assetpacks;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class zzo implements ThreadFactory {
    public static final /* synthetic */ zzo zza = new zzo();

    private /* synthetic */ zzo() {
    }

    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "UpdateListenerExecutor");
    }
}
