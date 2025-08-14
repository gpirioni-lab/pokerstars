package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

public final class zzetg implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;

    public zzetg(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5, zzgzg zzgzg6, zzgzg zzgzg7) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
        this.zzf = zzgzg6;
        this.zzg = zzgzg7;
    }

    public static zzete zza(zzbza zzbza, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i10, boolean z10, boolean z11) {
        return new zzete(zzbza, context, scheduledExecutorService, executor, i10, z10, z11);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return new zzete(new zzbza(), ((zzchj) this.zzb).zza(), (ScheduledExecutorService) this.zzc.zzb(), zzfyo, ((zzevl) this.zze).zzb().intValue(), ((zzevm) this.zzf).zzb().booleanValue(), ((zzevo) this.zzg).zzb().booleanValue());
    }
}
