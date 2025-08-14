package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

public final /* synthetic */ class zzdvg implements zzfxl {
    public static final /* synthetic */ zzdvg zza = new zzdvg();

    private /* synthetic */ zzdvg() {
    }

    public final ListenableFuture zza(Object obj) {
        return zzfye.zzg(((ExecutionException) obj).getCause());
    }
}
