package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.concurrent.ScheduledExecutorService;

public final class zzfgp implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzfgp(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Object obj;
        zzgyn zza2 = zzgys.zza(this.zza);
        zzgyn zza3 = zzgys.zza(this.zzb);
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zzc.zzb();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzim)).booleanValue()) {
            obj = new zzfgr((zzfgo) zza2.zzb(), scheduledExecutorService);
        } else {
            obj = (zzfgo) zza3.zzb();
        }
        zzgzb.zzb(obj);
        return obj;
    }
}
