package com.google.android.gms.internal.ads;

import android.content.Context;

final class zzckh implements zzdsq {
    /* access modifiers changed from: private */
    public final Context zza;
    private final zzbjp zzb;
    private final zzciz zzc;
    private final zzckh zzd = this;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;

    /* synthetic */ zzckh(zzciz zzciz, Context context, zzbjp zzbjp, zzckg zzckg) {
        this.zzc = zzciz;
        this.zza = context;
        this.zzb = zzbjp;
        zzgyt zza2 = zzgyu.zza(this);
        this.zze = zza2;
        zzgyt zza3 = zzgyu.zza(zzbjp);
        this.zzf = zza3;
        zzdsm zzdsm = new zzdsm(zza3);
        this.zzg = zzdsm;
        this.zzh = zzgys.zzc(new zzdso(zza2, zzdsm));
    }

    public final zzdsh zzb() {
        return new zzckb(this.zzc, this.zzd, (zzcka) null);
    }

    public final zzdsn zzd() {
        return (zzdsn) this.zzh.zzb();
    }
}
