package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzeul implements zzesj {
    private final Context zza;
    private final zzbzj zzb;
    private final ScheduledExecutorService zzc;
    private final Executor zzd;
    private final String zze;
    private final zzbza zzf;

    public zzeul(zzbza zzbza, int i10, Context context, zzbzj zzbzj, ScheduledExecutorService scheduledExecutorService, Executor executor, String str) {
        this.zzf = zzbza;
        this.zza = context;
        this.zzb = zzbzj;
        this.zzc = scheduledExecutorService;
        this.zzd = executor;
        this.zze = str;
    }

    public final int zza() {
        return 44;
    }

    public final ListenableFuture zzb() {
        return zzfye.zze((zzfxv) zzfye.zzo(zzfye.zzm(zzfxv.zzu(zzfye.zzk(new zzeui(this), this.zzd)), zzeuj.zza, this.zzd), ((Long) zzba.zzc().zzb(zzbbr.zzaT)).longValue(), TimeUnit.MILLISECONDS, this.zzc), Exception.class, new zzeuk(this), zzfyu.zzb());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzeum zzc(Exception exc) {
        this.zzb.zzu(exc, "AttestationTokenSignal");
        return null;
    }
}
