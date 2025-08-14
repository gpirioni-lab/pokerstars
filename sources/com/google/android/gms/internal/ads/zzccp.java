package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzccp implements Runnable {
    public final /* synthetic */ zzcdb zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzccp(zzcdb zzcdb, int i10, int i11) {
        this.zza = zzcdb;
        this.zzb = i10;
        this.zzc = i11;
    }

    public final void run() {
        this.zza.zzO(this.zzb, this.zzc);
    }
}
