package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzeqr implements zzesj {
    private final zzesj zza;
    private final long zzb;
    private final ScheduledExecutorService zzc;

    public zzeqr(zzesj zzesj, long j10, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzesj;
        this.zzb = j10;
        this.zzc = scheduledExecutorService;
    }

    public final int zza() {
        return this.zza.zza();
    }

    public final ListenableFuture zzb() {
        ListenableFuture zzb2 = this.zza.zzb();
        long j10 = this.zzb;
        if (j10 > 0) {
            zzb2 = zzfye.zzo(zzb2, j10, TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzfye.zzf(zzb2, Throwable.class, zzeqq.zza, zzcan.zzf);
    }
}
