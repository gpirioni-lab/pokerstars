package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.ads.internal.zzf;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zzeiy implements zzf {
    final AtomicBoolean zza = new AtomicBoolean(false);
    private final zzcwg zzb;
    private final zzcxa zzc;
    private final zzddy zzd;
    private final zzddq zze;
    private final zzcoy zzf;

    zzeiy(zzcwg zzcwg, zzcxa zzcxa, zzddy zzddy, zzddq zzddq, zzcoy zzcoy) {
        this.zzb = zzcwg;
        this.zzc = zzcxa;
        this.zzd = zzddy;
        this.zze = zzddq;
        this.zzf = zzcoy;
    }

    public final synchronized void zza(View view) {
        if (this.zza.compareAndSet(false, true)) {
            this.zzf.zzq();
            this.zze.zza(view);
        }
    }

    public final void zzb() {
        if (this.zza.get()) {
            this.zzb.onAdClicked();
        }
    }

    public final void zzc() {
        if (this.zza.get()) {
            this.zzc.zza();
            this.zzd.zza();
        }
    }
}
