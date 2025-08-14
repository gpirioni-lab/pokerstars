package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.TaskCompletionSource;

final class zzfqb extends zzfpy {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ zzfpy zzb;
    final /* synthetic */ zzfqi zzc;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzfqb(zzfqi zzfqi, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zzfpy zzfpy) {
        super(taskCompletionSource);
        this.zzc = zzfqi;
        this.zza = taskCompletionSource2;
        this.zzb = zzfpy;
    }

    public final void zza() {
        synchronized (this.zzc.zzg) {
            zzfqi.zzn(this.zzc, this.zza);
            if (this.zzc.zzl.getAndIncrement() > 0) {
                this.zzc.zzc.zzc("Already connected to the service.", new Object[0]);
            }
            zzfqi.zzp(this.zzc, this.zzb);
        }
    }
}
