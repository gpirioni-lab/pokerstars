package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

final class zzfzc extends zzfyn {
    final /* synthetic */ zzfzd zza;
    private final Callable zzb;

    zzfzc(zzfzd zzfzd, Callable callable) {
        this.zza = zzfzd;
        callable.getClass();
        this.zzb = callable;
    }

    /* access modifiers changed from: package-private */
    public final Object zza() throws Exception {
        return this.zzb.call();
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
    public final void zze(Object obj) {
        this.zza.zzc(obj);
    }

    /* access modifiers changed from: package-private */
    public final boolean zzg() {
        return this.zza.isDone();
    }
}
