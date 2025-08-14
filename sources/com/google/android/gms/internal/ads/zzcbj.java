package com.google.android.gms.internal.ads;

final class zzcbj implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzcbn zzc;

    zzcbj(zzcbn zzcbn, int i10, int i11) {
        this.zzc = zzcbn;
        this.zza = i10;
        this.zzb = i11;
    }

    public final void run() {
        zzcbn zzcbn = this.zzc;
        if (zzcbn.zzq != null) {
            zzcbn.zzq.zzj(this.zza, this.zzb);
        }
    }
}
