package com.google.android.gms.internal.gtm;

final class zziy implements Runnable {
    final /* synthetic */ zzjh zza;

    zziy(zzjh zzjh) {
        this.zza = zzjh;
    }

    public final void run() {
        this.zza.zzg.execute(new zzix(this));
    }
}
