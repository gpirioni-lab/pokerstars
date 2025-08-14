package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

public final class zzdwe implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;

    public zzdwe(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
    }

    /* renamed from: zza */
    public final zzdwd zzb() {
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        zzfyo zzfyo2 = zzcan.zzb;
        zzgzb.zzb(zzfyo2);
        return new zzdwd((ScheduledExecutorService) this.zza.zzb(), zzfyo, zzfyo2, ((zzdwv) this.zzd).zzb(), zzgys.zza(this.zze));
    }
}
