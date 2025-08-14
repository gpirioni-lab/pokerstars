package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdzg implements zzfxl {
    public final /* synthetic */ zzesm zza;

    public /* synthetic */ zzdzg(zzesm zzesm) {
        this.zza = zzesm;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zza(zzay.zzb().zzh((Bundle) obj));
    }
}
