package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzev implements Runnable {
    public final /* synthetic */ zzez zza;
    public final /* synthetic */ zzxv zzb;

    public /* synthetic */ zzev(zzez zzez, zzxv zzxv) {
        this.zza = zzez;
        this.zzb = zzxv;
    }

    public final void run() {
        zzez zzez = this.zza;
        zzxv zzxv = this.zzb;
        zzxv.zza.zzk(zzez.zza());
    }
}
