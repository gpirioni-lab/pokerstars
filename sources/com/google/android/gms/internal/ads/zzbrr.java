package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

public final class zzbrr extends zzbgj {
    private final NativeAd.OnNativeAdLoadedListener zza;

    public zzbrr(NativeAd.OnNativeAdLoadedListener onNativeAdLoadedListener) {
        this.zza = onNativeAdLoadedListener;
    }

    public final void zze(zzbgt zzbgt) {
        this.zza.onNativeAdLoaded(new zzbrk(zzbgt));
    }
}
