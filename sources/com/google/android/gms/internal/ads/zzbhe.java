package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.formats.UnifiedNativeAd;

public final class zzbhe extends zzbgj {
    private final UnifiedNativeAd.OnUnifiedNativeAdLoadedListener zza;

    public zzbhe(UnifiedNativeAd.OnUnifiedNativeAdLoadedListener onUnifiedNativeAdLoadedListener) {
        this.zza = onUnifiedNativeAdLoadedListener;
    }

    public final void zze(zzbgt zzbgt) {
        this.zza.onUnifiedNativeAdLoaded(new zzbgu(zzbgt));
    }
}
