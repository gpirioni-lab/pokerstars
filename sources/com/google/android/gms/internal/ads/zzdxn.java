package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;

public final /* synthetic */ class zzdxn implements zzfxl {
    public final /* synthetic */ zzbun zza;

    public /* synthetic */ zzdxn(zzbun zzbun) {
        this.zza = zzbun;
    }

    public final ListenableFuture zza(Object obj) {
        zzbun zzbun = this.zza;
        zzbun.zzj = new String(zzfwg.zza((InputStream) obj), zzfqu.zzc);
        return zzfye.zzh(zzbun);
    }
}
