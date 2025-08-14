package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzcoi implements Runnable {
    public final /* synthetic */ zzcon zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzcoi(zzcon zzcon, int i10, int i11) {
        this.zza = zzcon;
        this.zzb = i10;
        this.zzc = i11;
    }

    public final void run() {
        this.zza.zzn(this.zzb, this.zzc);
    }
}
