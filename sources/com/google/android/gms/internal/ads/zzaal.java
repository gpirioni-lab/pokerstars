package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;

public final class zzaal {
    public static final zzaal zza = new zzaal(-3, C.TIME_UNSET, -1);
    /* access modifiers changed from: private */
    public final int zzb;
    /* access modifiers changed from: private */
    public final long zzc;
    /* access modifiers changed from: private */
    public final long zzd;

    private zzaal(int i10, long j10, long j11) {
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = j11;
    }

    public static zzaal zzd(long j10, long j11) {
        return new zzaal(-1, j10, j11);
    }

    public static zzaal zze(long j10) {
        return new zzaal(0, C.TIME_UNSET, j10);
    }

    public static zzaal zzf(long j10, long j11) {
        return new zzaal(-2, j10, j11);
    }
}
