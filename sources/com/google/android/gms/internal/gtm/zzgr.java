package com.google.android.gms.internal.gtm;

final class zzgr implements Runnable {
    final /* synthetic */ zzgs zza;
    private final zzpv zzb;

    zzgr(zzgs zzgs, zzpv zzpv) {
        this.zza = zzgs;
        this.zzb = zzpv;
    }

    public final void run() {
        zzqj zzc = this.zzb.zzb().zzc();
        zzqs zzc2 = this.zzb.zzc();
        zzgs zzgs = this.zza;
        zzic zzf = zzgs.zzl;
        zzgs.zzl = zzgs.zze.zza(zzc, zzc2);
        this.zza.zzm = 2;
        String zzi = this.zza.zzb;
        zzho.zzd("Container " + zzi + " loaded during runtime initialization.");
        zzgs zzgs2 = this.zza;
        if (zzgs2.zzn != null) {
            for (zzgz zzgz : zzgs2.zzn) {
                zzho.zzd("Evaluating tags for pending event ".concat(String.valueOf(zzgz.zzb())));
                this.zza.zzl.zzf(zzgz);
            }
            this.zza.zzn = null;
        }
        this.zza.zzl.zze();
        zzho.zzd("Runtime initialized successfully for container ".concat(String.valueOf(this.zza.zzb)));
        long zza2 = this.zzb.zzb().zza() + this.zza.zzk.zzb();
        if (zzf == null) {
            zzgs zzgs3 = this.zza;
            if (zzgs3.zzp && this.zzb.zza() == 1 && zza2 < zzgs3.zzj.currentTimeMillis()) {
                zzgs zzgs4 = this.zza;
                zzgs.zzr(zzgs4, zzgs4.zzk.zza());
                return;
            }
        }
        zzgs zzgs5 = this.zza;
        zzgs.zzr(zzgs5, Math.max(900000, zza2 - zzgs5.zzj.currentTimeMillis()));
    }
}
