package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class zzesy implements zzesj {
    private final zzg zza;
    private final Context zzb;
    private final zzfyo zzc;
    private final ScheduledExecutorService zzd;
    private final zzedl zze;

    zzesy(zzg zzg, Context context, zzfyo zzfyo, ScheduledExecutorService scheduledExecutorService, zzedl zzedl) {
        this.zza = zzg;
        this.zzb = context;
        this.zzc = zzfyo;
        this.zzd = scheduledExecutorService;
        this.zze = zzedl;
    }

    public final int zza() {
        return 56;
    }

    public final ListenableFuture zzb() {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjw)).booleanValue() || !this.zza.zzR()) {
            return zzfye.zzh(new zzeta("", -1, (zzesz) null));
        }
        return zzfye.zzf(zzfye.zzn(zzfxv.zzu(zzfye.zzo(this.zze.zza(false), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzjx)).intValue(), TimeUnit.MILLISECONDS, this.zzd)), zzesw.zza, this.zzc), Throwable.class, new zzesx(this), this.zzc);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(Throwable th2) throws Exception {
        zzeta zzeta;
        zzbtf.zza(this.zzb).zzf(th2, "TopicsSignal.fetchTopicsSignal");
        if (th2 instanceof SecurityException) {
            zzeta = new zzeta("", 2, (zzesz) null);
        } else if (th2 instanceof IllegalStateException) {
            zzeta = new zzeta("", 3, (zzesz) null);
        } else if (th2 instanceof IllegalArgumentException) {
            zzeta = new zzeta("", 4, (zzesz) null);
        } else if (th2 instanceof TimeoutException) {
            zzeta = new zzeta("", 5, (zzesz) null);
        } else {
            zzeta = new zzeta("", 0, (zzesz) null);
        }
        return zzfye.zzh(zzeta);
    }
}
