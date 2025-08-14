package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;

public final class zzbwp extends zzbwc {
    private final RewardedInterstitialAdLoadCallback zza;
    private final zzbwq zzb;

    public zzbwp(RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback, zzbwq zzbwq) {
        this.zza = rewardedInterstitialAdLoadCallback;
        this.zzb = zzbwq;
    }

    public final void zze(int i10) {
    }

    public final void zzf(zze zze) {
        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback = this.zza;
        if (rewardedInterstitialAdLoadCallback != null) {
            rewardedInterstitialAdLoadCallback.onAdFailedToLoad(zze.zzb());
        }
    }

    public final void zzg() {
        zzbwq zzbwq;
        RewardedInterstitialAdLoadCallback rewardedInterstitialAdLoadCallback = this.zza;
        if (rewardedInterstitialAdLoadCallback != null && (zzbwq = this.zzb) != null) {
            rewardedInterstitialAdLoadCallback.onAdLoaded(zzbwq);
        }
    }
}
