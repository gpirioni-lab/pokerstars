package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;

public final class zzcur implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzcur(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdqq zzdqq = (zzdqq) this.zza.zzb();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        zzeai zzeai = (zzeai) this.zzc.zzb();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzil)).booleanValue()) {
            return new zzddo(zzeai, zzfyo);
        }
        return new zzddo(zzdqq, zzfyo);
    }
}
