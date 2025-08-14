package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.Collections;
import java.util.Set;

public final class zzdpw implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzdpw(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        zzdqo zza2 = ((zzdqp) this.zzb).zzb();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeL)).booleanValue()) {
            set = Collections.singleton(new zzddo(zza2, zzfyo));
        } else {
            set = Collections.emptySet();
        }
        zzgzb.zzb(set);
        return set;
    }
}
