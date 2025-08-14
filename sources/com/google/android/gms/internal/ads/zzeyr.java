package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

final class zzeyr {
    private final zzfdn zza;
    private final zzcvp zzb;
    private final Executor zzc;
    /* access modifiers changed from: private */
    public zzeyq zzd;

    public zzeyr(zzfdn zzfdn, zzcvp zzcvp, Executor executor) {
        this.zza = zzfdn;
        this.zzb = zzcvp;
        this.zzc = executor;
    }

    /* access modifiers changed from: private */
    @Deprecated
    public final zzfdx zze() {
        zzfca zzg = this.zzb.zzg();
        return this.zza.zzc(zzg.zzd, zzg.zzf, zzg.zzj);
    }

    public final ListenableFuture zzc() {
        ListenableFuture listenableFuture;
        zzeyq zzeyq = this.zzd;
        if (zzeyq != null) {
            return zzfye.zzh(zzeyq);
        }
        if (!((Boolean) zzbdq.zza.zze()).booleanValue()) {
            zzeyq zzeyq2 = new zzeyq((zzbun) null, zze(), (zzeyp) null);
            this.zzd = zzeyq2;
            listenableFuture = zzfye.zzh(zzeyq2);
        } else {
            listenableFuture = zzfye.zze(zzfye.zzm(zzfxv.zzu(this.zzb.zzb().zze(this.zza.zza())), new zzeyo(this), this.zzc), zzdxh.class, new zzeyn(this), this.zzc);
        }
        return zzfye.zzm(listenableFuture, zzeym.zza, this.zzc);
    }
}
