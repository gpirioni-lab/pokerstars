package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzs;

final class zzccl implements Runnable {
    private final zzcbx zza;
    private boolean zzb = false;

    zzccl(zzcbx zzcbx) {
        this.zza = zzcbx;
    }

    private final void zzc() {
        zzfoe zzfoe = zzs.zza;
        zzfoe.removeCallbacks(this);
        zzfoe.postDelayed(this, 250);
    }

    public final void run() {
        if (!this.zzb) {
            this.zza.zzt();
            zzc();
        }
    }

    public final void zza() {
        this.zzb = true;
        this.zza.zzt();
    }

    public final void zzb() {
        this.zzb = false;
        zzc();
    }
}
