package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.signalgeneration.zzae;
import com.google.android.gms.ads.nonagon.signalgeneration.zzg;
import com.google.android.gms.ads.nonagon.signalgeneration.zzh;

final class zzcld implements zzg {
    private final zzciz zza;
    private zzcvs zzb;
    private zzae zzc;

    /* synthetic */ zzcld(zzciz zzciz, zzclc zzclc) {
        this.zza = zzciz;
    }

    public final /* synthetic */ zzg zza(zzcvs zzcvs) {
        this.zzb = zzcvs;
        return this;
    }

    public final /* synthetic */ zzg zzb(zzae zzae) {
        this.zzc = zzae;
        return this;
    }

    public final zzh zzc() {
        zzgzb.zzc(this.zzb, zzcvs.class);
        zzgzb.zzc(this.zzc, zzae.class);
        return new zzclf(this.zza, this.zzc, new zzctn(), new zzdru(), this.zzb, (zzeyz) null, (zzeyc) null, (zzcle) null);
    }
}
