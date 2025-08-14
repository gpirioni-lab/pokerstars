package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzq;

final class zzckr implements zzezk {
    private final zzciz zza;
    private final zzckr zzb = this;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;
    private final zzgzg zzi;

    /* synthetic */ zzckr(zzciz zzciz, Context context, String str, zzq zzq, zzckq zzckq) {
        this.zza = zzciz;
        zzgyt zza2 = zzgyu.zza(context);
        this.zzc = zza2;
        zzgyt zza3 = zzgyu.zza(zzq);
        this.zzd = zza3;
        zzgyt zza4 = zzgyu.zza(str);
        this.zze = zza4;
        zzgzg zzc2 = zzgys.zzc(new zzeky(zzciz.zzn));
        this.zzf = zzc2;
        zzgzg zzc3 = zzgys.zzc(new zzfai(zzciz.zzaF));
        this.zzg = zzc3;
        zzgzg zzgzg = zzc2;
        zzgzg zzgzg2 = zzc3;
        zzgzg zzc4 = zzgys.zzc(new zzezi(zza2, zzciz.zzo, zzciz.zzU, zzgzg, zzgzg2, zzfcc.zza()));
        this.zzh = zzc4;
        this.zzi = zzgys.zzc(new zzelg(zza2, zza3, zza4, zzc4, zzgzg, zzgzg2, zzciz.zzh, zzciz.zzV, zzciz.zzZ));
    }

    public final zzelf zza() {
        return (zzelf) this.zzi.zzb();
    }
}
