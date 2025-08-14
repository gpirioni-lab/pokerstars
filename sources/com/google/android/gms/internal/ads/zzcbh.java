package com.google.android.gms.internal.ads;

final class zzcbh implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcbn zzc;

    zzcbh(zzcbn zzcbn, String str, String str2) {
        this.zzc = zzcbn;
        this.zza = str;
        this.zzb = str2;
    }

    public final void run() {
        zzcbn zzcbn = this.zzc;
        if (zzcbn.zzq != null) {
            zzcbn.zzq.zzb(this.zza, this.zzb);
        }
    }
}
