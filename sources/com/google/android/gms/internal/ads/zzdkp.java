package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzbo;
import com.google.android.gms.common.util.Clock;

public final class zzdkp implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzdkp(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return new zzdko((zzbo) this.zza.zzb(), (Clock) this.zzb.zzb(), zzfyo);
    }
}
