package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.zzo;

final class zzbqs implements zzo {
    final /* synthetic */ zzbqu zza;

    zzbqs(zzbqu zzbqu) {
        this.zza = zzbqu;
    }

    public final void zzbL() {
        zzcaa.zze("AdMobCustomTabsAdapter overlay is resumed.");
    }

    public final void zzbo() {
        zzcaa.zze("AdMobCustomTabsAdapter overlay is paused.");
    }

    public final void zzbu() {
        zzcaa.zze("Delay close AdMobCustomTabsAdapter overlay.");
    }

    public final void zzbv() {
        zzcaa.zze("Opening AdMobCustomTabsAdapter overlay.");
        zzbqu zzbqu = this.zza;
        zzbqu.zzb.onAdOpened(zzbqu);
    }

    public final void zzbx() {
    }

    public final void zzby(int i10) {
        zzcaa.zze("AdMobCustomTabsAdapter overlay is closed.");
        zzbqu zzbqu = this.zza;
        zzbqu.zzb.onAdClosed(zzbqu);
    }
}
