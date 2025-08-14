package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zzcvf implements zzcwi, zzddf, zzdba, zzcwy, zzauf {
    /* access modifiers changed from: private */
    public final zzcxa zza;
    private final zzfbe zzb;
    private final ScheduledExecutorService zzc;
    private final Executor zzd;
    private final zzfyw zze = zzfyw.zze();
    private ScheduledFuture zzf;
    private final AtomicBoolean zzg = new AtomicBoolean();
    @Nullable
    private final String zzh;

    zzcvf(zzcxa zzcxa, zzfbe zzfbe, ScheduledExecutorService scheduledExecutorService, Executor executor, @Nullable String str) {
        this.zza = zzcxa;
        this.zzb = zzfbe;
        this.zzc = scheduledExecutorService;
        this.zzd = executor;
        this.zzh = str;
    }

    private final boolean zzm() {
        return this.zzh.equals("com.google.ads.mediation.admob.AdMobAdapter");
    }

    public final void zza() {
    }

    public final void zzb() {
    }

    public final void zzbt(zzaue zzaue) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzki)).booleanValue() && zzm() && zzaue.zzj && this.zzg.compareAndSet(false, true) && this.zzb.zzf != 3) {
            zze.zza("Full screen 1px impression occurred");
            this.zza.zza();
        }
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
    }

    public final void zzc() {
        zzfbe zzfbe = this.zzb;
        if (zzfbe.zzf != 3) {
            int i10 = zzfbe.zzZ;
            if (i10 == 0 || i10 == 1) {
                if (!((Boolean) zzba.zzc().zzb(zzbbr.zzki)).booleanValue() || !zzm()) {
                    this.zza.zza();
                }
            }
        }
    }

    public final void zze() {
    }

    public final void zzf() {
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh() {
        synchronized (this) {
            if (!this.zze.isDone()) {
                this.zze.zzc(Boolean.TRUE);
            }
        }
    }

    public final void zzi() {
    }

    public final synchronized void zzj() {
        if (!this.zze.isDone()) {
            ScheduledFuture scheduledFuture = this.zzf;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.zze.zzc(Boolean.TRUE);
        }
    }

    public final void zzk() {
        if (this.zzb.zzf != 3) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzbt)).booleanValue()) {
                zzfbe zzfbe = this.zzb;
                if (zzfbe.zzZ != 2) {
                    return;
                }
                if (zzfbe.zzr == 0) {
                    this.zza.zza();
                    return;
                }
                zzfye.zzr(this.zze, new zzcve(this), this.zzd);
                this.zzf = this.zzc.schedule(new zzcvd(this), (long) this.zzb.zzr, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void zzl() {
    }

    public final synchronized void zzp(com.google.android.gms.ads.internal.client.zze zze2) {
        if (!this.zze.isDone()) {
            ScheduledFuture scheduledFuture = this.zzf;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.zze.zzd(new Exception());
        }
    }
}
