package com.google.android.gms.internal.ads;

import android.content.Context;

final class zzcjj implements zzewf {
    private final zzciz zza;
    private final zzcjj zzb = this;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;

    /* synthetic */ zzcjj(zzciz zzciz, Context context, String str, zzcji zzcji) {
        this.zza = zzciz;
        zzgyt zza2 = zzgyu.zza(context);
        this.zzc = zza2;
        zzgyt zza3 = zzgyu.zza(str);
        this.zzd = zza3;
        zzeyx zzeyx = new zzeyx(zza2, zzciz.zzaF, zzciz.zzaG);
        this.zze = zzeyx;
        zzgzg zzc2 = zzgys.zzc(new zzexd(zzciz.zzaF));
        this.zzf = zzc2;
        zzgzg zzgzg = zzc2;
        zzgzg zzc3 = zzgys.zzc(new zzexf(zza2, zzciz.zzo, zzciz.zzU, zzeyx, zzgzg, zzfcc.zza(), zzciz.zzh));
        this.zzg = zzc3;
        this.zzh = zzgys.zzc(new zzexl(zzciz.zzU, zza2, zza3, zzc3, zzgzg, zzciz.zzh, zzciz.zzZ));
    }

    public final zzexk zza() {
        return (zzexk) this.zzh.zzb();
    }
}
