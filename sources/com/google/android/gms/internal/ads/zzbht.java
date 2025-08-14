package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzbht implements zzfxl {
    public final /* synthetic */ zzcob zza;

    public /* synthetic */ zzbht(zzcob zzcob) {
        this.zza = zzcob;
    }

    public final ListenableFuture zza(Object obj) {
        zzcob zzcob = this.zza;
        String str = (String) obj;
        zzbir zzbir = zzbiq.zza;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjo)).booleanValue() || zzcob == null) {
            return zzfye.zzh(str);
        }
        return zzcob.zzc(str, zzay.zze());
    }
}
