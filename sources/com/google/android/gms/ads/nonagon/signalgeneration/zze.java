package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import com.google.android.gms.internal.ads.zzdrc;
import com.google.android.gms.internal.ads.zzdrm;

public final /* synthetic */ class zze implements Runnable {
    public final /* synthetic */ zzdrm zza;
    public final /* synthetic */ zzdrc zzb;
    public final /* synthetic */ String zzc;
    public final /* synthetic */ Pair[] zzd;

    public /* synthetic */ zze(zzdrm zzdrm, zzdrc zzdrc, String str, Pair[] pairArr) {
        this.zza = zzdrm;
        this.zzb = zzdrc;
        this.zzc = str;
        this.zzd = pairArr;
    }

    public final void run() {
        zzf.zzd(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
