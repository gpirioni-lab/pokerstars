package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

final class zzfyp implements Executor {
    final /* synthetic */ Executor zza;
    final /* synthetic */ zzfws zzb;

    zzfyp(Executor executor, zzfws zzfws) {
        this.zza = executor;
        this.zzb = zzfws;
    }

    public final void execute(Runnable runnable) {
        try {
            this.zza.execute(runnable);
        } catch (RejectedExecutionException e10) {
            this.zzb.zzd(e10);
        }
    }
}
