package com.google.android.gms.tagmanager;

final class zzba implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbd zzb;

    zzba(zzbd zzbd, String str) {
        this.zzb = zzbd;
        this.zza = str;
    }

    public final void run() {
        zzbd.zzg(this.zzb, this.zza);
    }
}
