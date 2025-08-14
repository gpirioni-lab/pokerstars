package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzt;

public final class zzcie implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzcie(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    /* renamed from: zza */
    public final zzbuy zzb() {
        Context zza2 = ((zzchj) this.zza).zza();
        zzfhu zzfhu = (zzfhu) this.zzb.zzb();
        zzbni zzb2 = zzt.zzf().zzb(zza2, zzcag.zza(), zzfhu);
        zzbnc zzbnc = zzbnf.zza;
        zzb2.zza("google.afma.request.getAdDictionary", zzbnc, zzbnc);
        return new zzbux(zza2, zzt.zzf().zzb(zza2, zzcag.zza(), zzfhu).zza("google.afma.sdkConstants.getSdkConstants", zzbnc, zzbnc));
    }
}
