package com.google.android.gms.internal.gtm;

import java.util.concurrent.ThreadFactory;

final class zzjo implements ThreadFactory {
    zzjo() {
    }

    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "google-tag-manager-scheduler-thread");
    }
}
