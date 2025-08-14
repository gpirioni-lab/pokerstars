package com.google.android.gms.ads;

import com.google.android.gms.internal.ads.zzbtf;

public final /* synthetic */ class zzc implements Runnable {
    public final /* synthetic */ BaseAdView zza;
    public final /* synthetic */ AdRequest zzb;

    public /* synthetic */ zzc(BaseAdView baseAdView, AdRequest adRequest) {
        this.zza = baseAdView;
        this.zzb = adRequest;
    }

    public final void run() {
        BaseAdView baseAdView = this.zza;
        try {
            baseAdView.zza.zzm(this.zzb.zza);
        } catch (IllegalStateException e10) {
            zzbtf.zza(baseAdView.getContext()).zzf(e10, "BaseAdView.loadAd");
        }
    }
}
