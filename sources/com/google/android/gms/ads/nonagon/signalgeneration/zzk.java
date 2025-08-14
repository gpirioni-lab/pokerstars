package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzdnb;
import com.google.android.gms.internal.ads.zzfxl;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzk implements zzfxl {
    public final /* synthetic */ zzaa zza;
    public final /* synthetic */ zzdnb[] zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzk(zzaa zzaa, zzdnb[] zzdnbArr, String str) {
        this.zza = zzaa;
        this.zzb = zzdnbArr;
        this.zzc = str;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzv(this.zzb, this.zzc, (zzdnb) obj);
    }
}
