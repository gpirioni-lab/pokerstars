package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzbnn implements zzfxl {
    public final /* synthetic */ String zza;
    public final /* synthetic */ zzbir zzb;

    public /* synthetic */ zzbnn(String str, zzbir zzbir) {
        this.zza = str;
        this.zzb = zzbir;
    }

    public final ListenableFuture zza(Object obj) {
        zzbmv zzbmv = (zzbmv) obj;
        zzbmv.zzq(this.zza, this.zzb);
        return zzfye.zzh(zzbmv);
    }
}
