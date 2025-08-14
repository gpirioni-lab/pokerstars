package com.google.android.gms.internal.ads;

import android.os.Binder;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public final class zzdvi {
    private final zzfyo zza;
    private final zzfyo zzb;
    private final zzdwq zzc;
    private final zzgyn zzd;

    public zzdvi(zzfyo zzfyo, zzfyo zzfyo2, zzdwq zzdwq, zzgyn zzgyn) {
        this.zza = zzfyo;
        this.zzb = zzfyo2;
        this.zzc = zzdwq;
        this.zzd = zzgyn;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zza(zzbun zzbun, int i10, zzdxh zzdxh) throws Exception {
        return ((zzdzo) this.zzd.zzb()).zzc(zzbun, i10);
    }

    public final ListenableFuture zzb(zzbun zzbun) {
        ListenableFuture listenableFuture;
        String str = zzbun.zzd;
        zzt.zzp();
        if (zzs.zzz(str)) {
            listenableFuture = zzfye.zzg(new zzdxh(1));
        } else {
            listenableFuture = zzfye.zzf(this.zza.zzb(new zzdvf(this, zzbun)), ExecutionException.class, zzdvg.zza, this.zzb);
        }
        return zzfye.zzf(listenableFuture, zzdxh.class, new zzdvh(this, zzbun, Binder.getCallingUid()), this.zzb);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ InputStream zzc(zzbun zzbun) throws Exception {
        zzcas zzcas;
        zzdwq zzdwq = this.zzc;
        synchronized (zzdwq.zzb) {
            if (zzdwq.zzc) {
                zzcas = zzdwq.zza;
            } else {
                zzdwq.zzc = true;
                zzdwq.zze = zzbun;
                zzdwq.zzf.checkAvailabilityAndConnect();
                zzdwq.zza.addListener(new zzdwp(zzdwq), zzcan.zzf);
                zzcas = zzdwq.zza;
            }
        }
        return (InputStream) zzcas.get((long) ((Integer) zzba.zzc().zzb(zzbbr.zzfr)).intValue(), TimeUnit.SECONDS);
    }
}
