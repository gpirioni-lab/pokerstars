package com.google.android.gms.analytics;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

final class zzn extends ThreadPoolExecutor {
    final /* synthetic */ zzr zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzn(zzr zzr) {
        super(1, 1, 1, TimeUnit.MINUTES, new LinkedBlockingQueue());
        this.zza = zzr;
        setThreadFactory(new zzp((zzo) null));
        allowCoreThreadTimeOut(true);
    }

    /* access modifiers changed from: protected */
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new zzm(this, runnable, obj);
    }
}
