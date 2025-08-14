package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

final class zzbkj implements zzfxl {
    final /* synthetic */ zzbkb zza;

    zzbkj(zzbkn zzbkn, zzbkb zzbkb) {
        this.zza = zzbkb;
    }

    public final /* bridge */ /* synthetic */ ListenableFuture zza(Object obj) throws Exception {
        zzcas zzcas = new zzcas();
        ((zzbkh) obj).zze(this.zza, new zzbki(this, zzcas));
        return zzcas;
    }
}
