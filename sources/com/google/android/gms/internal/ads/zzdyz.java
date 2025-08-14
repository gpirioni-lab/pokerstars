package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdyz implements zzfxl {
    public final /* synthetic */ zzeth zza;

    public /* synthetic */ zzdyz(zzeth zzeth) {
        this.zza = zzeth;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzb().zza(zzay.zzb().zzh((Bundle) obj));
    }
}
