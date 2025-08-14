package com.google.android.gms.internal.ads;

final class zzfho implements zzfya {
    final /* synthetic */ zzfhr zza;
    final /* synthetic */ zzfhg zzb;
    final /* synthetic */ boolean zzc;

    zzfho(zzfhr zzfhr, zzfhg zzfhg, boolean z10) {
        this.zza = zzfhr;
        this.zzb = zzfhg;
        this.zzc = z10;
    }

    public final void zza(Throwable th2) {
        zzfhg zzfhg = this.zzb;
        if (zzfhg.zzj()) {
            zzfhr zzfhr = this.zza;
            zzfhg.zzg(th2);
            zzfhg.zzf(false);
            zzfhr.zza(zzfhg);
            if (this.zzc) {
                this.zza.zzg();
            }
        }
    }

    public final void zzb(Object obj) {
        zzfhr zzfhr = this.zza;
        zzfhg zzfhg = this.zzb;
        zzfhg.zzf(true);
        zzfhr.zza(zzfhg);
        if (this.zzc) {
            this.zza.zzg();
        }
    }
}
