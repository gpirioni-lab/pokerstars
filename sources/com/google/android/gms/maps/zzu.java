package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;

final class zzu extends com.google.android.gms.maps.internal.zzu {
    final /* synthetic */ GoogleMap.OnCameraMoveStartedListener zza;

    zzu(GoogleMap googleMap, GoogleMap.OnCameraMoveStartedListener onCameraMoveStartedListener) {
        this.zza = onCameraMoveStartedListener;
    }

    public final void zzb(int i10) {
        this.zza.onCameraMoveStarted(i10);
    }
}
