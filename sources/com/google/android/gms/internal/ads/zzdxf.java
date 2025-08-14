package com.google.android.gms.internal.ads;

import java.util.Map;

public final class zzdxf implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzdxf(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    /* renamed from: zza */
    public final zzdxe zzb() {
        Map zzd = ((zzgza) this.zza).zzd();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return new zzdxe(zzd, zzfyo, ((zzczc) this.zzc).zzb());
    }
}
