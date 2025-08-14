package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.Collections;
import java.util.Set;

public final class zzcho implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzcho(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        zzeam zzeam = (zzeam) this.zza.zzb();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbW)).booleanValue()) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzil)).booleanValue()) {
                set = Collections.singleton(new zzddo(zzeam, zzfyo));
                zzgzb.zzb(set);
                return set;
            }
        }
        set = Collections.emptySet();
        zzgzb.zzb(set);
        return set;
    }
}
