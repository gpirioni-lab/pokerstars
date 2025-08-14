package com.google.android.gms.internal.gtm;

final class zzfn implements zzdb {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzfp zzb;

    zzfn(zzfp zzfp, Runnable runnable) {
        this.zzb = zzfp;
        this.zza = runnable;
    }

    public final void zza(Throwable th2) {
        this.zzb.zzb.post(this.zza);
    }
}
