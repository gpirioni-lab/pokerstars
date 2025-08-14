package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzcnv implements zzfxl {
    public final /* synthetic */ zzcob zza;
    public final /* synthetic */ Uri.Builder zzb;

    public /* synthetic */ zzcnv(zzcob zzcob, Uri.Builder builder) {
        this.zza = zzcob;
        this.zzb = builder;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zze(this.zzb, (Throwable) obj);
    }
}
