package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

final class zzfzd extends zzfxu implements RunnableFuture {
    private volatile zzfyn zza;

    zzfzd(zzfxk zzfxk) {
        this.zza = new zzfzb(this, zzfxk);
    }

    static zzfzd zze(Runnable runnable, Object obj) {
        return new zzfzd(Executors.callable(runnable, obj));
    }

    public final void run() {
        zzfyn zzfyn = this.zza;
        if (zzfyn != null) {
            zzfyn.run();
        }
        this.zza = null;
    }

    /* access modifiers changed from: protected */
    public final String zza() {
        zzfyn zzfyn = this.zza;
        if (zzfyn == null) {
            return super.zza();
        }
        String obj = zzfyn.toString();
        return "task=[" + obj + "]";
    }

    /* access modifiers changed from: protected */
    public final void zzb() {
        zzfyn zzfyn;
        if (zzt() && (zzfyn = this.zza) != null) {
            zzfyn.zzh();
        }
        this.zza = null;
    }

    zzfzd(Callable callable) {
        this.zza = new zzfzc(this, callable);
    }
}
