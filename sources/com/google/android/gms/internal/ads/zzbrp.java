package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;

public final class zzbrp {
    /* access modifiers changed from: private */
    public final NativeCustomFormatAd.OnCustomFormatAdLoadedListener zza;
    /* access modifiers changed from: private */
    @Nullable
    public final NativeCustomFormatAd.OnCustomClickListener zzb;
    @Nullable
    private NativeCustomFormatAd zzc;

    public zzbrp(NativeCustomFormatAd.OnCustomFormatAdLoadedListener onCustomFormatAdLoadedListener, @Nullable NativeCustomFormatAd.OnCustomClickListener onCustomClickListener) {
        this.zza = onCustomFormatAdLoadedListener;
        this.zzb = onCustomClickListener;
    }

    /* access modifiers changed from: private */
    public final synchronized NativeCustomFormatAd zzf(zzbfq zzbfq) {
        NativeCustomFormatAd nativeCustomFormatAd = this.zzc;
        if (nativeCustomFormatAd != null) {
            return nativeCustomFormatAd;
        }
        zzbrq zzbrq = new zzbrq(zzbfq);
        this.zzc = zzbrq;
        return zzbrq;
    }

    @Nullable
    public final zzbga zza() {
        if (this.zzb == null) {
            return null;
        }
        return new zzbrm(this, (zzbrl) null);
    }

    public final zzbgd zzb() {
        return new zzbro(this, (zzbrn) null);
    }
}
