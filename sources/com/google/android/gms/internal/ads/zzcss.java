package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzcss {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final ListenableFuture zzc;
    private volatile boolean zzd = true;

    public zzcss(Executor executor, ScheduledExecutorService scheduledExecutorService, ListenableFuture listenableFuture) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = listenableFuture;
    }

    static /* bridge */ /* synthetic */ void zzb(zzcss zzcss, List list, zzfya zzfya) {
        if (list == null || list.isEmpty()) {
            zzcss.zza.execute(new zzcsm(zzfya));
            return;
        }
        ListenableFuture zzh = zzfye.zzh((Object) null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzh = zzfye.zzn(zzfye.zzf(zzh, Throwable.class, new zzcsn(zzfya), zzcss.zza), new zzcso(zzcss, zzfya, (ListenableFuture) it.next()), zzcss.zza);
        }
        zzfye.zzr(zzh, new zzcsr(zzcss, zzfya), zzcss.zza);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zza(zzfya zzfya, ListenableFuture listenableFuture, zzcse zzcse) throws Exception {
        if (zzcse != null) {
            zzfya.zzb(zzcse);
        }
        return zzfye.zzo(listenableFuture, ((Long) zzbdw.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd() {
        this.zzd = false;
    }

    public final void zze(zzfya zzfya) {
        zzfye.zzr(this.zzc, new zzcsq(this, zzfya), this.zza);
    }

    public final boolean zzf() {
        return this.zzd;
    }
}
