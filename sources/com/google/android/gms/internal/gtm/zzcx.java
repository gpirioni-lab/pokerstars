package com.google.android.gms.internal.gtm;

import android.os.Looper;

final class zzcx implements Runnable {
    final /* synthetic */ zzcy zza;

    zzcx(zzcy zzcy) {
        this.zza = zzcy;
    }

    public final void run() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.zza.zzb.zzd().zzi(this);
            return;
        }
        boolean zzh = this.zza.zzh();
        this.zza.zzd = 0;
        if (zzh) {
            this.zza.zza();
        }
    }
}
