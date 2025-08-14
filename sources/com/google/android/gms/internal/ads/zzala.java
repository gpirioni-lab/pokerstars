package com.google.android.gms.internal.ads;

final class zzala implements Runnable {
    final /* synthetic */ zzalp zza;
    final /* synthetic */ zzalb zzb;

    zzala(zzalb zzalb, zzalp zzalp) {
        this.zzb = zzalb;
        this.zza = zzalp;
    }

    public final void run() {
        try {
            this.zzb.zzc.put(this.zza);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
