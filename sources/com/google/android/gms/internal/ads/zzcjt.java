package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzq;

final class zzcjt implements zzext {
    private final Context zza;
    private final zzq zzb;
    private final String zzc;
    private final zzciz zzd;
    private final zzcjt zze = this;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;
    private final zzgzg zzi;
    private final zzgzg zzj;
    private final zzgzg zzk;

    /* synthetic */ zzcjt(zzciz zzciz, Context context, String str, zzq zzq, zzcjs zzcjs) {
        this.zzd = zzciz;
        this.zza = context;
        this.zzb = zzq;
        this.zzc = str;
        zzgyt zza2 = zzgyu.zza(context);
        this.zzf = zza2;
        zzgyt zza3 = zzgyu.zza(zzq);
        this.zzg = zza3;
        zzgzg zzc2 = zzgys.zzc(new zzeky(zzciz.zzn));
        this.zzh = zzc2;
        zzgzg zzc3 = zzgys.zzc(zzeld.zza());
        this.zzi = zzc3;
        zzgzg zzc4 = zzgys.zzc(zzdbg.zza());
        this.zzj = zzc4;
        this.zzk = zzgys.zzc(new zzexr(zza2, zzciz.zzo, zza3, zzciz.zzU, zzc2, zzc3, zzfcc.zza(), zzc4));
    }

    public final zzekd zza() {
        zzcag zzd2 = this.zzd.zza.zzd();
        zzgzb.zzb(zzd2);
        return new zzekd(this.zza, this.zzb, this.zzc, (zzexq) this.zzk.zzb(), (zzekx) this.zzh.zzb(), zzd2, (zzdrh) this.zzd.zzZ.zzb());
    }
}
