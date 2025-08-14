package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.Collections;
import java.util.Set;

public final class zzchp implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzchp(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        zzdtl zzdtl = (zzdtl) this.zza.zzb();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbA)).booleanValue()) {
            set = Collections.singleton(new zzddo(zzdtl, zzfyo));
        } else {
            set = Collections.emptySet();
        }
        zzgzb.zzb(set);
        return set;
    }
}
