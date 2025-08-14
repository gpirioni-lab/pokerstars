package com.google.android.gms.analytics;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.FutureTask;

final class zzm extends FutureTask {
    final /* synthetic */ zzn zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzm(zzn zzn, Runnable runnable, Object obj) {
        super(runnable, obj);
        this.zza = zzn;
    }

    /* access modifiers changed from: protected */
    public final void setException(Throwable th2) {
        Thread.UncaughtExceptionHandler zze = this.zza.zza.zzg;
        if (zze != null) {
            zze.uncaughtException(Thread.currentThread(), th2);
        } else if (Log.isLoggable("GAv4", 6)) {
            Log.e("GAv4", "MeasurementExecutor: job failed with ".concat(String.valueOf(th2)));
        }
        super.setException(th2);
    }
}
