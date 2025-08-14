package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.concurrent.ScheduledExecutorService;

public final class zzcqb implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzcqb(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    /* renamed from: zza */
    public final zzcyx zzb() {
        return new zzcyx((ScheduledExecutorService) this.zza.zzb(), (Clock) this.zzb.zzb());
    }
}
