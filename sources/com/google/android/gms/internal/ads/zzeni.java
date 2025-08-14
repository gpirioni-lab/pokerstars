package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzeni implements zzesj {
    private final Executor zza;
    private final zzbzj zzb;

    zzeni(Executor executor, zzbzj zzbzj) {
        this.zza = executor;
        this.zzb = zzbzj;
    }

    public final int zza() {
        return 10;
    }

    public final ListenableFuture zzb() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzcx)).booleanValue()) {
            return zzfye.zzh((Object) null);
        }
        return zzfye.zzm(this.zzb.zzj(), zzeng.zza, this.zza);
    }
}
