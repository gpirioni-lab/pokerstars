package com.google.android.play.core.assetpacks;

public final /* synthetic */ class zzdk implements Runnable {
    public final /* synthetic */ zzdo zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzdk(zzdo zzdo, int i10, String str) {
        this.zza = zzdo;
        this.zzb = i10;
        this.zzc = str;
    }

    public final void run() {
        this.zza.zzn(this.zzb, this.zzc);
    }
}
