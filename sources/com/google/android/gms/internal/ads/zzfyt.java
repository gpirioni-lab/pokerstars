package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

final class zzfyt extends zzfyq implements ScheduledExecutorService {
    final ScheduledExecutorService zza;

    zzfyt(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        scheduledExecutorService.getClass();
        this.zza = scheduledExecutorService;
    }

    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        zzfzd zze = zzfzd.zze(runnable, (Object) null);
        return new zzfyr(zze, this.zza.schedule(zze, j10, timeUnit));
    }

    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        zzfys zzfys = new zzfys(runnable);
        return new zzfyr(zzfys, this.zza.scheduleAtFixedRate(zzfys, j10, j11, timeUnit));
    }

    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        zzfys zzfys = new zzfys(runnable);
        return new zzfyr(zzfys, this.zza.scheduleWithFixedDelay(zzfys, j10, j11, timeUnit));
    }

    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        zzfzd zzfzd = new zzfzd(callable);
        return new zzfyr(zzfzd, this.zza.schedule(zzfzd, j10, timeUnit));
    }
}
