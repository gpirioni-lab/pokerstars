package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzrz;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzeo implements zzeq {
    final /* synthetic */ Map zza;
    final /* synthetic */ Map zzb;
    final /* synthetic */ Map zzc;
    final /* synthetic */ Map zzd;

    zzeo(zzet zzet, Map map, Map map2, Map map3, Map map4) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = map4;
    }

    public final void zza(zzrz zzrz, Set set, Set set2, zzdn zzdn) {
        List list = (List) this.zza.get(zzrz);
        List list2 = (List) this.zzb.get(zzrz);
        if (list != null) {
            set.addAll(list);
        }
        List list3 = (List) this.zzc.get(zzrz);
        List list4 = (List) this.zzd.get(zzrz);
        if (list3 != null) {
            set2.addAll(list3);
        }
    }
}
