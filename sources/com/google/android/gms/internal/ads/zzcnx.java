package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzcnx implements zzfxl {
    public final /* synthetic */ Uri.Builder zza;

    public /* synthetic */ zzcnx(Uri.Builder builder) {
        this.zza = builder;
    }

    public final ListenableFuture zza(Object obj) {
        Uri.Builder builder = this.zza;
        builder.appendQueryParameter((String) zzba.zzc().zzb(zzbbr.zzjr), "12");
        return zzfye.zzh(builder.toString());
    }
}
