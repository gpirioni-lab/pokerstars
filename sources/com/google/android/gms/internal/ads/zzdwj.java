package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

public final class zzdwj implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;

    public zzdwj(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5, zzgzg zzgzg6, zzgzg zzgzg7) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
        this.zzf = zzgzg6;
        this.zzg = zzgzg7;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Context zza2 = ((zzchj) this.zza).zza();
        zzfca zza3 = ((zzcvz) this.zzb).zza();
        zzdvi zza4 = ((zzdvj) this.zzc).zzb();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return new zzdwi(zza2, zza3, zza4, zzfyo, (ScheduledExecutorService) this.zze.zzb(), (zzebe) this.zzf.zzb(), (zzfhr) this.zzg.zzb());
    }
}
