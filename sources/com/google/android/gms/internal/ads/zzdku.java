package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdku implements zzfxl {
    public final /* synthetic */ zzdlf zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzdku(zzdlf zzdlf, String str) {
        this.zza = zzdlf;
        this.zzb = str;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, obj);
    }
}
