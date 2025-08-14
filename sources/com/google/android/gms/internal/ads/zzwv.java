package com.google.android.gms.internal.ads;

import android.media.Spatializer;

final class zzwv implements Spatializer.OnSpatializerStateChangedListener {
    final /* synthetic */ zzxd zza;

    zzwv(zzww zzww, zzxd zzxd) {
        this.zza = zzxd;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
        this.zza.zzu();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
        this.zza.zzu();
    }
}
