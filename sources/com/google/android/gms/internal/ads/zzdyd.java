package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

public final class zzdyd {
    private final zzfyo zza;
    private final zzfyo zzb;
    private final zzdyv zzc;

    zzdyd(zzfyo zzfyo, zzfyo zzfyo2, zzdyv zzdyv) {
        this.zza = zzfyo;
        this.zzb = zzfyo2;
        this.zzc = zzdyv;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zza(zzbtr zzbtr) throws Exception {
        return this.zzc.zza(zzbtr, ((Long) zzba.zzc().zzb(zzbbr.zzko)).longValue());
    }

    public final ListenableFuture zzb(zzbtr zzbtr) {
        ListenableFuture listenableFuture;
        String str = zzbtr.zzb;
        zzt.zzp();
        if (zzs.zzz(str)) {
            listenableFuture = zzfye.zzg(new zzdxh(1, "Ads signal service force local"));
        } else {
            listenableFuture = zzfye.zzf(zzfye.zzk(new zzdxz(this, zzbtr), this.zza), ExecutionException.class, zzdya.zza, this.zzb);
        }
        return zzfye.zzn(zzfye.zzf(zzfxv.zzu(listenableFuture), zzdxh.class, zzdyb.zza, this.zzb), zzdyc.zza, this.zzb);
    }
}
