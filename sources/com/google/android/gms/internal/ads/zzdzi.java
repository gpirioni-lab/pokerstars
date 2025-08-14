package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;

public final /* synthetic */ class zzdzi implements zzfxl {
    public final /* synthetic */ zzdzo zza;

    public /* synthetic */ zzdzi(zzdzo zzdzo) {
        this.zza = zzdzo;
    }

    public final ListenableFuture zza(Object obj) {
        return zzfye.zzh(zzfda.zza((InputStream) obj));
    }
}
