package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import org.json.JSONObject;

public final class zzcpb implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzcpb(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        zzcoy zzcoy = (zzcoy) this.zza.zzb();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        if (((JSONObject) this.zzc.zzb()) == null) {
            set = Collections.emptySet();
        } else {
            set = Collections.singleton(new zzddo(zzcoy, zzfyo));
        }
        zzgzb.zzb(set);
        return set;
    }
}
