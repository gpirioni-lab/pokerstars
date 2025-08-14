package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

public final class zzcwx implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;

    public zzcwx(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcwu zza2 = ((zzcww) this.zza).zzb();
        Set zzc2 = ((zzgze) this.zzb).zzb();
        zzfyo zzfyo = zzcan.zza;
        zzgzb.zzb(zzfyo);
        return new zzcwv(zza2, zzc2, zzfyo, (ScheduledExecutorService) this.zzd.zzb());
    }
}
