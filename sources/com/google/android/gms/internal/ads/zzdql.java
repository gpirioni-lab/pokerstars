package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

public final class zzdql implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;

    public zzdql(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set set;
        String str = (String) this.zza.zzb();
        Context zza2 = ((zzchj) this.zzb).zza();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        Map zzd2 = ((zzgyx) this.zzd).zzb();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeL)).booleanValue()) {
            zzaxe zzaxe = new zzaxe(new zzaxk(zza2));
            zzaxe.zzb(new zzdqm(str));
            set = Collections.singleton(new zzddo(new zzdqo(zzaxe, zzd2), zzfyo));
        } else {
            set = Collections.emptySet();
        }
        zzgzb.zzb(set);
        return set;
    }
}
