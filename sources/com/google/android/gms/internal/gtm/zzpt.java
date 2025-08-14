package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzpt {
    private zzph zza;

    public final zzph zza() {
        return this.zza;
    }

    public final zzpt zzb(zzph zzph) throws IllegalArgumentException {
        Preconditions.checkNotNull(zzph);
        this.zza = zzph;
        return this;
    }

    public final String zzc() {
        zzph zzph = this.zza;
        return zzph == null ? "" : zzph.zzb();
    }
}
