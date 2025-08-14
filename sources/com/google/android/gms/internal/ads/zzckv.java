package com.google.android.gms.internal.ads;

import android.content.Context;

final class zzckv implements zzfay {
    private final zzciz zza;
    private final zzckv zzb = this;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;
    private final zzgzg zzi;
    private final zzgzg zzj;

    /* synthetic */ zzckv(zzciz zzciz, Context context, String str, zzcku zzcku) {
        this.zza = zzciz;
        zzgyt zza2 = zzgyu.zza(context);
        this.zzc = zza2;
        zzeyy zzeyy = new zzeyy(zza2, zzciz.zzaF, zzciz.zzaG);
        this.zzd = zzeyy;
        zzgzg zzc2 = zzgys.zzc(new zzfai(zzciz.zzaF));
        this.zze = zzc2;
        zzgzg zzc3 = zzgys.zzc(zzfbx.zza());
        this.zzf = zzc3;
        zzgzg zzc4 = zzgys.zzc(new zzfas(zza2, zzciz.zzo, zzciz.zzU, zzeyy, zzc2, zzfcc.zza(), zzc3));
        this.zzg = zzc4;
        this.zzh = zzgys.zzc(new zzfbc(zzc4, zzc2, zzc3));
        zzgyt zzc5 = zzgyu.zzc(str);
        this.zzi = zzc5;
        this.zzj = zzgys.zzc(new zzfaw(zzc5, zzc4, zza2, zzc2, zzc3, zzciz.zzh, zzciz.zzV, zzciz.zzZ));
    }

    public final zzfav zza() {
        return (zzfav) this.zzj.zzb();
    }

    public final zzfbb zzb() {
        return (zzfbb) this.zzh.zzb();
    }
}
