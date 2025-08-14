package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeoutException;

public final /* synthetic */ class zzdwg implements zzfxl {
    public static final /* synthetic */ zzdwg zza = new zzdwg();

    private /* synthetic */ zzdwg() {
    }

    public final ListenableFuture zza(Object obj) {
        TimeoutException timeoutException = (TimeoutException) obj;
        return zzfye.zzg(new zzdve(5));
    }
}
