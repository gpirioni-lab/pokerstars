package com.google.android.gms.internal.ads;

final class zzfqc extends zzfpy {
    final /* synthetic */ zzfqi zza;

    zzfqc(zzfqi zzfqi) {
        this.zza = zzfqi;
    }

    public final void zza() {
        synchronized (this.zza.zzg) {
            if (this.zza.zzl.get() > 0) {
                if (this.zza.zzl.decrementAndGet() > 0) {
                    this.zza.zzc.zzc("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
            }
            zzfqi zzfqi = this.zza;
            if (zzfqi.zzn != null) {
                zzfqi.zzc.zzc("Unbind from service.", new Object[0]);
                zzfqi zzfqi2 = this.zza;
                zzfqi2.zzb.unbindService(zzfqi2.zzm);
                this.zza.zzh = false;
                this.zza.zzn = null;
                this.zza.zzm = null;
            }
            this.zza.zzw();
        }
    }
}
