package com.google.android.gms.internal.ads;

final class zzfhp implements zzfya {
    final /* synthetic */ zzfhr zza;
    final /* synthetic */ zzfhg zzb;

    zzfhp(zzfhr zzfhr, zzfhg zzfhg) {
        this.zza = zzfhr;
        this.zzb = zzfhg;
    }

    public final void zza(Throwable th2) {
        zzfhr zzfhr = this.zza;
        zzfhg zzfhg = this.zzb;
        zzfhg.zzg(th2);
        zzfhg.zzf(false);
        zzfhr.zza(zzfhg);
    }

    public final void zzb(Object obj) {
    }
}
