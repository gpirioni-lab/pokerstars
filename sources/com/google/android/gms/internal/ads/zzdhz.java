package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzdhz {
    @Nullable
    private zzbet zza;

    public zzdhz(zzdhl zzdhl) {
        this.zza = zzdhl;
    }

    @Nullable
    public final synchronized zzbet zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbet zzbet) {
        this.zza = zzbet;
    }
}
