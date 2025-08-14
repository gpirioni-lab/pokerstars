package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzfen implements zzfxl {
    public final /* synthetic */ zzfep zza;
    public final /* synthetic */ zzfeh zzb;
    public final /* synthetic */ zzfdn zzc;
    public final /* synthetic */ zzfei zzd;

    public /* synthetic */ zzfen(zzfep zzfep, zzfeh zzfeh, zzfdn zzfdn, zzfei zzfei) {
        this.zza = zzfep;
        this.zzb = zzfeh;
        this.zzc = zzfdn;
        this.zzd = zzfei;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzb(this.zzb, this.zzc, this.zzd, (zzfdw) obj);
    }
}
