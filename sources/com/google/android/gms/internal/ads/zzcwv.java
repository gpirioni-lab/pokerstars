package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class zzcwv extends zzdbs implements zzcwm {
    private final ScheduledExecutorService zzb;
    private ScheduledFuture zzc;
    private boolean zzd = false;

    public zzcwv(zzcwu zzcwu, Set set, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.zzb = scheduledExecutorService;
        zzo(zzcwu, executor);
    }

    public final void zza(zze zze) {
        zzt(new zzcwo(zze));
    }

    public final void zzb() {
        zzt(zzcwq.zza);
    }

    public final void zzc(zzdfx zzdfx) {
        if (!this.zzd) {
            ScheduledFuture scheduledFuture = this.zzc;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            zzt(new zzcwn(zzdfx));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd() {
        synchronized (this) {
            zzcaa.zzg("Timeout waiting for show call succeed to be called.");
            zzc(new zzdfx("Timeout for show call succeed."));
            this.zzd = true;
        }
    }

    public final synchronized void zze() {
        ScheduledFuture scheduledFuture = this.zzc;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    public final void zzf() {
        this.zzc = this.zzb.schedule(new zzcwp(this), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzjI)).intValue(), TimeUnit.MILLISECONDS);
    }
}
