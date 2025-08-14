package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

final class zzfzb extends zzfyn {
    final /* synthetic */ zzfzd zza;
    private final zzfxk zzb;

    zzfzb(zzfzd zzfzd, zzfxk zzfxk) {
        this.zza = zzfzd;
        this.zzb = zzfxk;
    }

    /* access modifiers changed from: package-private */
    public final /* bridge */ /* synthetic */ Object zza() throws Exception {
        ListenableFuture zza2 = this.zzb.zza();
        zzfri.zzd(zza2, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.zzb);
        return zza2;
    }

    /* access modifiers changed from: package-private */
    public final String zzb() {
        return this.zzb.toString();
    }

    /* access modifiers changed from: package-private */
    public final void zzd(Throwable th2) {
        this.zza.zzd(th2);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zze(Object obj) {
        this.zza.zzs((ListenableFuture) obj);
    }

    /* access modifiers changed from: package-private */
    public final boolean zzg() {
        return this.zza.isDone();
    }
}
