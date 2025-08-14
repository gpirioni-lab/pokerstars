package com.google.android.gms.internal.ads;

import android.os.IBinder;

final class zzfqe extends zzfpy {
    final /* synthetic */ IBinder zza;
    final /* synthetic */ zzfqh zzb;

    zzfqe(zzfqh zzfqh, IBinder iBinder) {
        this.zzb = zzfqh;
        this.zza = iBinder;
    }

    public final void zza() {
        this.zzb.zza.zzn = zzfpt.zzb(this.zza);
        zzfqi.zzq(this.zzb.zza);
        this.zzb.zza.zzh = false;
        for (Runnable run : this.zzb.zza.zze) {
            run.run();
        }
        this.zzb.zza.zze.clear();
    }
}
