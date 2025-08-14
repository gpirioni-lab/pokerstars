package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.urbanairship.remotedata.RemoteData;

public final class zzvy {
    private final zzdz zza = zzdz.zza;

    /* access modifiers changed from: protected */
    public final zzvz zza(zzcy zzcy, int[] iArr, int i10, zzxt zzxt, zzfud zzfud) {
        return new zzvz(zzcy, iArr, 0, zzxt, RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS, 25000, 25000, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0.7f, 0.75f, zzfud, this.zza);
    }
}
