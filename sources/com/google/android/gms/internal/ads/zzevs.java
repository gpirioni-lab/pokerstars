package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import java.util.concurrent.ScheduledExecutorService;

public final class zzevs {
    public static zzesj zza(zzeuw zzeuw, zzeqj zzeqj, ScheduledExecutorService scheduledExecutorService, int i10) {
        return i10 == 0 ? new zzeqr(zzeqj, 0, scheduledExecutorService) : new zzeqr(zzeuw, 0, scheduledExecutorService);
    }

    public static zzesj zzb(zzevg zzevg, ScheduledExecutorService scheduledExecutorService) {
        return new zzeqr(zzevg, ((Long) zzba.zzc().zzb(zzbbr.zzdU)).longValue(), scheduledExecutorService);
    }

    public static zzesj zzc(zzewb zzewb, ScheduledExecutorService scheduledExecutorService) {
        return new zzeqr(zzewb, 0, scheduledExecutorService);
    }
}
