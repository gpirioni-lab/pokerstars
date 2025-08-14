package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzm;
import com.google.android.gms.ads.internal.zzt;

final class zzbqt implements Runnable {
    final /* synthetic */ AdOverlayInfoParcel zza;
    final /* synthetic */ zzbqu zzb;

    zzbqt(zzbqu zzbqu, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.zzb = zzbqu;
        this.zza = adOverlayInfoParcel;
    }

    public final void run() {
        zzt.zzi();
        zzm.zza(this.zzb.zza, this.zza, true);
    }
}
