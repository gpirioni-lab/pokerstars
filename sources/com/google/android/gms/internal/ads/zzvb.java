package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;

final class zzvb implements zzxo {
    public long zza;
    public long zzb;
    @Nullable
    public zzxn zzc;
    @Nullable
    public zzvb zzd;

    public zzvb(long j10, int i10) {
        zze(j10, 65536);
    }

    public final int zza(long j10) {
        long j11 = j10 - this.zza;
        int i10 = this.zzc.zzb;
        return (int) j11;
    }

    public final zzvb zzb() {
        this.zzc = null;
        zzvb zzvb = this.zzd;
        this.zzd = null;
        return zzvb;
    }

    public final zzxn zzc() {
        zzxn zzxn = this.zzc;
        zzxn.getClass();
        return zzxn;
    }

    @Nullable
    public final zzxo zzd() {
        zzvb zzvb = this.zzd;
        if (zzvb == null || zzvb.zzc == null) {
            return null;
        }
        return zzvb;
    }

    public final void zze(long j10, int i10) {
        zzdy.zzf(this.zzc == null);
        this.zza = j10;
        this.zzb = j10 + PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
    }
}
