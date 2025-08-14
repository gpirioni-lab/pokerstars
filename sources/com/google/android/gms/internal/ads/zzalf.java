package com.google.android.gms.internal.ads;

final class zzalf implements Runnable {
    private final zzalp zza;
    private final zzalv zzb;
    private final Runnable zzc;

    public zzalf(zzalp zzalp, zzalv zzalv, Runnable runnable) {
        this.zza = zzalp;
        this.zzb = zzalv;
        this.zzc = runnable;
    }

    public final void run() {
        this.zza.zzw();
        zzalv zzalv = this.zzb;
        if (zzalv.zzc()) {
            this.zza.zzo(zzalv.zza);
        } else {
            this.zza.zzn(zzalv.zzc);
        }
        if (this.zzb.zzd) {
            this.zza.zzm("intermediate-response");
        } else {
            this.zza.zzp("done");
        }
        Runnable runnable = this.zzc;
        if (runnable != null) {
            runnable.run();
        }
    }
}
