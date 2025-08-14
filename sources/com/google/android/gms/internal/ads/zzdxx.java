package com.google.android.gms.internal.ads;

import android.os.Binder;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

public final class zzdxx {
    private final zzfyo zza;
    private final zzfyo zzb;
    private final zzdys zzc;
    private final zzgyn zzd;

    zzdxx(zzfyo zzfyo, zzfyo zzfyo2, zzdys zzdys, zzgyn zzgyn) {
        this.zza = zzfyo;
        this.zzb = zzfyo2;
        this.zzc = zzdys;
        this.zzd = zzgyn;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zza(zzbtv zzbtv) throws Exception {
        return this.zzc.zza(zzbtv, ((Long) zzba.zzc().zzb(zzbbr.zzkp)).longValue());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzb(zzbtv zzbtv, int i10, zzdxh zzdxh) throws Exception {
        return ((zzdzy) this.zzd.zzb()).zzb(zzbtv, i10);
    }

    public final ListenableFuture zzc(zzbtv zzbtv) {
        ListenableFuture listenableFuture;
        String str = zzbtv.zzf;
        zzt.zzp();
        if (zzs.zzz(str)) {
            listenableFuture = zzfye.zzg(new zzdxh(1, "Ads service proxy force local"));
        } else {
            listenableFuture = zzfye.zzf(zzfye.zzk(new zzdxu(this, zzbtv), this.zza), ExecutionException.class, zzdxv.zza, this.zzb);
        }
        return zzfye.zzf(listenableFuture, zzdxh.class, new zzdxw(this, zzbtv, Binder.getCallingUid()), this.zzb);
    }
}
