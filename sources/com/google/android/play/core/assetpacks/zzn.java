package com.google.android.play.core.assetpacks;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class zzn implements ThreadFactory {
    public static final /* synthetic */ zzn zza = new zzn();

    private /* synthetic */ zzn() {
    }

    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "AssetPackBackgroundExecutor");
    }
}
