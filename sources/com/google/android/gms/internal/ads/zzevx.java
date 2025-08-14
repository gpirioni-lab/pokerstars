package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzevx implements zzesj {
    private final zzbzj zza;
    private final boolean zzb;
    private final boolean zzc;
    private final ScheduledExecutorService zzd;
    private final zzfyo zze;
    private final String zzf;
    private final zzbyy zzg;

    zzevx(zzbzj zzbzj, boolean z10, boolean z11, zzbyy zzbyy, zzfyo zzfyo, String str, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzbzj;
        this.zzb = z10;
        this.zzc = z11;
        this.zzg = zzbyy;
        this.zze = zzfyo;
        this.zzf = str;
        this.zzd = scheduledExecutorService;
    }

    public final int zza() {
        return 50;
    }

    public final ListenableFuture zzb() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzha)).booleanValue() && this.zzc) {
            return zzfye.zzh((Object) null);
        }
        if (!this.zzb) {
            return zzfye.zzh((Object) null);
        }
        return zzfye.zze(zzfye.zzo(zzfye.zzm(zzfye.zzh((Object) null), zzevv.zza, this.zze), ((Long) zzbdx.zzc.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzd), Exception.class, new zzevw(this), this.zze);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzevy zzc(Exception exc) {
        this.zza.zzu(exc, "TrustlessTokenSignal");
        return null;
    }
}
