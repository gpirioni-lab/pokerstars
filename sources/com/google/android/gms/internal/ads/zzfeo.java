package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzfeo implements zzfxl {
    public final /* synthetic */ zzfep zza;
    public final /* synthetic */ zzfeh zzb;

    public /* synthetic */ zzfeo(zzfep zzfep, zzfeh zzfeh) {
        this.zza = zzfep;
        this.zzb = zzfeh;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, (Exception) obj);
    }
}
