package com.google.android.gms.internal.ads;

import android.os.Binder;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzdwd {
    private final ScheduledExecutorService zza;
    private final zzfyo zzb;
    private final zzfyo zzc;
    private final zzdwu zzd;
    private final zzgyn zze;

    public zzdwd(ScheduledExecutorService scheduledExecutorService, zzfyo zzfyo, zzfyo zzfyo2, zzdwu zzdwu, zzgyn zzgyn) {
        this.zza = scheduledExecutorService;
        this.zzb = zzfyo;
        this.zzc = zzfyo2;
        this.zzd = zzdwu;
        this.zze = zzgyn;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zza(zzbun zzbun, int i10, Throwable th2) throws Exception {
        return ((zzdzo) this.zze.zzb()).zzd(zzbun, i10);
    }

    public final ListenableFuture zzb(zzbun zzbun) {
        ListenableFuture listenableFuture;
        String str = zzbun.zzd;
        zzt.zzp();
        if (zzs.zzz(str)) {
            listenableFuture = zzfye.zzg(new zzdxh(1));
        } else {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzhs)).booleanValue()) {
                listenableFuture = this.zzc.zzb(new zzdwb(this, zzbun));
            } else {
                listenableFuture = this.zzd.zzb(zzbun);
            }
        }
        int callingUid = Binder.getCallingUid();
        return zzfye.zzf((zzfxv) zzfye.zzo(zzfxv.zzu(listenableFuture), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzfr)).intValue(), TimeUnit.SECONDS, this.zza), Throwable.class, new zzdwc(this, zzbun, callingUid), this.zzb);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ InputStream zzc(zzbun zzbun) throws Exception {
        return (InputStream) this.zzd.zzb(zzbun).get((long) ((Integer) zzba.zzc().zzb(zzbbr.zzfr)).intValue(), TimeUnit.SECONDS);
    }
}
