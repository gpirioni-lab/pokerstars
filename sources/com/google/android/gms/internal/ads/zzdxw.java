package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdxw implements zzfxl {
    public final /* synthetic */ zzdxx zza;
    public final /* synthetic */ zzbtv zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzdxw(zzdxx zzdxx, zzbtv zzbtv, int i10) {
        this.zza = zzdxx;
        this.zzb = zzbtv;
        this.zzc = i10;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzb(this.zzb, this.zzc, (zzdxh) obj);
    }
}
