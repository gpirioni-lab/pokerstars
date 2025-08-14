package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.DefaultLoadControl;

public final class zzald {
    private int zza = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
    private int zzb;

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zza;
    }

    public final void zzc(zzaly zzaly) throws zzaly {
        int i10 = this.zzb + 1;
        this.zzb = i10;
        int i11 = this.zza;
        this.zza = i11 + ((int) ((float) i11));
        if (i10 > 1) {
            throw zzaly;
        }
    }
}
