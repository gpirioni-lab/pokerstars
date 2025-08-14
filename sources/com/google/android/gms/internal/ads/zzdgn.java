package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

public final class zzdgn implements zzgyt {
    private final zzgzg zza;

    public zzdgn(zzgzg zzgzg) {
        this.zza = zzgzg;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        if (((zzdgk) this.zza).zza().zze() != null) {
            set = Collections.singleton("banner");
        } else {
            set = Collections.emptySet();
        }
        zzgzb.zzb(set);
        return set;
    }
}
