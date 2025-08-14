package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;

public final class zzeak implements zzczd, zzcxw, zzcwl {
    private final zzfgn zza;
    private final zzfgo zzb;
    private final zzbzn zzc;

    public zzeak(zzfgn zzfgn, zzfgo zzfgo, zzbzn zzbzn) {
        this.zza = zzfgn;
        this.zzb = zzfgo;
        this.zzc = zzbzn;
    }

    public final void zzbF(zze zze) {
        zzfgn zzfgn = this.zza;
        zzfgn.zza("action", "ftl");
        zzfgn.zza("ftl", String.valueOf(zze.zza));
        zzfgn.zza("ed", zze.zzc);
        this.zzb.zzb(this.zza);
    }

    public final void zzbr(zzbun zzbun) {
        this.zza.zzi(zzbun.zza);
    }

    public final void zzbs(zzfbr zzfbr) {
        this.zza.zzh(zzfbr, this.zzc);
    }

    public final void zzr() {
        zzfgo zzfgo = this.zzb;
        zzfgn zzfgn = this.zza;
        zzfgn.zza("action", "loaded");
        zzfgo.zzb(zzfgn);
    }
}
