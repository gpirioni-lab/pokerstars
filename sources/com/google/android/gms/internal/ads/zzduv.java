package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

final class zzduv extends AdListener {
    final /* synthetic */ String zza;
    final /* synthetic */ zzduy zzb;

    zzduv(zzduy zzduy, String str) {
        this.zzb = zzduy;
        this.zza = str;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.zzb.zzm(zzduy.zzl(loadAdError), this.zza);
    }
}
