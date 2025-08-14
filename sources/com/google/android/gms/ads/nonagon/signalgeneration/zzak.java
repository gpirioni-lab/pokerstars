package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbun;
import com.google.android.gms.internal.ads.zzdwd;
import com.google.android.gms.internal.ads.zzfxl;
import com.google.android.gms.internal.ads.zzfye;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzak implements zzfxl {
    private final Executor zza;
    private final zzdwd zzb;

    public zzak(Executor executor, zzdwd zzdwd) {
        this.zza = executor;
        this.zzb = zzdwd;
    }

    public final /* bridge */ /* synthetic */ ListenableFuture zza(Object obj) throws Exception {
        zzbun zzbun = (zzbun) obj;
        return zzfye.zzn(this.zzb.zzb(zzbun), new zzaj(zzbun), this.zza);
    }
}
