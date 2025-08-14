package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.zzg;
import java.util.concurrent.ScheduledExecutorService;

public final class zzetb implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;

    public zzetb(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzg zza2 = ((zzchh) this.zza).zzb();
        Context zza3 = ((zzchj) this.zzb).zza();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return new zzesy(zza2, zza3, zzfyo, (ScheduledExecutorService) this.zzd.zzb(), ((zzedm) this.zze).zzb());
    }
}
