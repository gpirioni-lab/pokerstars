package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public final class zzoh {
    public static final zzoh zza = (zzfk.zza < 31 ? new zzoh() : new zzoh(zzog.zza));
    @Nullable
    private final zzog zzb;

    public zzoh() {
        this.zzb = null;
        zzdy.zzf(zzfk.zza < 31);
    }

    private zzoh(@Nullable zzog zzog) {
        this.zzb = zzog;
    }

    @RequiresApi
    public final LogSessionId zza() {
        zzog zzog = this.zzb;
        zzog.getClass();
        return zzog.zzb;
    }

    @RequiresApi
    public zzoh(LogSessionId logSessionId) {
        this.zzb = new zzog(logSessionId);
    }
}
