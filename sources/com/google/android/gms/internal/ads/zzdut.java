package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

final class zzdut extends RewardedAdLoadCallback {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzduy zzc;

    zzdut(zzduy zzduy, String str, String str2) {
        this.zzc = zzduy;
        this.zza = str;
        this.zzb = str2;
    }

    public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
        this.zzc.zzm(zzduy.zzl(loadAdError), this.zzb);
    }

    public final /* bridge */ /* synthetic */ void onAdLoaded(@NonNull Object obj) {
        this.zzc.zzg(this.zza, (RewardedAd) obj, this.zzb);
    }
}
