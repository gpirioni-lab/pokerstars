package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;

public final /* synthetic */ class zzdzq implements zzfxl {
    public final /* synthetic */ zzdzy zza;

    public /* synthetic */ zzdzq(zzdzy zzdzy) {
        this.zza = zzdzy;
    }

    public final ListenableFuture zza(Object obj) {
        return zzfye.zzh(zzfda.zza((InputStream) obj));
    }
}
