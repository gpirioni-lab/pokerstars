package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzot implements Runnable {
    public final /* synthetic */ zzox zza;
    public final /* synthetic */ Exception zzb;

    public /* synthetic */ zzot(zzox zzox, Exception exc) {
        this.zza = zzox;
        this.zzb = exc;
    }

    public final void run() {
        this.zza.zzi(this.zzb);
    }
}
