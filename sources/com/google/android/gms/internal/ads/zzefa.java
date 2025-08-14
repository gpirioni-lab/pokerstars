package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzefa implements zzfxl {
    public final /* synthetic */ zzefc zza;
    public final /* synthetic */ Uri zzb;
    public final /* synthetic */ zzfbr zzc;
    public final /* synthetic */ zzfbe zzd;

    public /* synthetic */ zzefa(zzefc zzefc, Uri uri, zzfbr zzfbr, zzfbe zzfbe) {
        this.zza = zzefc;
        this.zzb = uri;
        this.zzc = zzfbr;
        this.zzd = zzfbe;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzc(this.zzb, this.zzc, this.zzd, obj);
    }
}
