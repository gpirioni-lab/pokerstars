package com.google.android.gms.measurement.internal;

import com.google.android.exoplayer2.ExoPlayer;

final class zzjh extends zzaw {
    private final /* synthetic */ zziq zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzjh(zziq zziq, zzif zzif) {
        super(zzif);
        this.zza = zziq;
    }

    public final void zzb() {
        if (this.zza.zzu.zzah()) {
            this.zza.zzn.zza(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }
}
