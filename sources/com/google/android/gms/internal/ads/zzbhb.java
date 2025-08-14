package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.formats.NativeCustomTemplateAd;

public final class zzbhb {
    /* access modifiers changed from: private */
    public final NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener zza;
    /* access modifiers changed from: private */
    @Nullable
    public final NativeCustomTemplateAd.OnCustomClickListener zzb;
    @Nullable
    private NativeCustomTemplateAd zzc;

    public zzbhb(NativeCustomTemplateAd.OnCustomTemplateAdLoadedListener onCustomTemplateAdLoadedListener, @Nullable NativeCustomTemplateAd.OnCustomClickListener onCustomClickListener) {
        this.zza = onCustomTemplateAdLoadedListener;
        this.zzb = onCustomClickListener;
    }

    /* access modifiers changed from: private */
    public final synchronized NativeCustomTemplateAd zzf(zzbfq zzbfq) {
        NativeCustomTemplateAd nativeCustomTemplateAd = this.zzc;
        if (nativeCustomTemplateAd != null) {
            return nativeCustomTemplateAd;
        }
        zzbfr zzbfr = new zzbfr(zzbfq);
        this.zzc = zzbfr;
        return zzbfr;
    }

    @Nullable
    public final zzbga zzd() {
        if (this.zzb == null) {
            return null;
        }
        return new zzbgy(this, (zzbgx) null);
    }

    public final zzbgd zze() {
        return new zzbha(this, (zzbgz) null);
    }
}
