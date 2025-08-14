package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzevg implements zzesj {
    final ScheduledExecutorService zza;
    final Context zzb;
    final zzbsg zzc;

    public zzevg(zzbsg zzbsg, ScheduledExecutorService scheduledExecutorService, Context context) {
        this.zzc = zzbsg;
        this.zza = scheduledExecutorService;
        this.zzb = context;
    }

    public final int zza() {
        return 49;
    }

    public final ListenableFuture zzb() {
        return zzfye.zzm(zzfye.zzo(zzfye.zzh(new Bundle()), ((Long) zzba.zzc().zzb(zzbbr.zzdU)).longValue(), TimeUnit.MILLISECONDS, this.zza), zzevf.zza, zzcan.zza);
    }
}
