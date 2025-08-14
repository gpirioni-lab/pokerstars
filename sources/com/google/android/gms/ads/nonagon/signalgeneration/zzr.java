package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import com.google.android.gms.internal.ads.zzfxl;
import com.google.android.gms.internal.ads.zzfye;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzr implements zzfxl {
    public final /* synthetic */ zzaa zza;

    public /* synthetic */ zzr(zzaa zzaa) {
        this.zza = zzaa;
    }

    public final ListenableFuture zza(Object obj) {
        return zzfye.zzm(this.zza.zzR("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzm(this.zza, (Uri) obj), this.zza.zzk);
    }
}
