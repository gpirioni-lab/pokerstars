package com.google.android.gms.measurement.internal;

import com.google.android.exoplayer2.ExoPlayer;

final class zzmc {
    final /* synthetic */ zzlx zza;
    private zzmb zzb;

    zzmc(zzlx zzlx) {
        this.zza = zzlx;
    }

    /* access modifiers changed from: package-private */
    public final void zza(long j10) {
        this.zzb = new zzmb(this, this.zza.zzb().currentTimeMillis(), j10);
        this.zza.zzc.postDelayed(this.zzb, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    /* access modifiers changed from: package-private */
    public final void zza() {
        this.zza.zzt();
        if (this.zzb != null) {
            this.zza.zzc.removeCallbacks(this.zzb);
        }
        this.zza.zzk().zzn.zza(false);
        this.zza.zza(false);
    }
}
