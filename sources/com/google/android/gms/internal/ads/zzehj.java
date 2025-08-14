package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;

public final class zzehj {
    @Nullable
    private zzehc zza;

    zzehj() {
    }

    private zzehj(zzehc zzehc) {
        this.zza = zzehc;
    }

    public static zzehj zzb(zzehc zzehc) {
        return new zzehj(zzehc);
    }

    public final zzehc zza(Clock clock, zzehd zzehd, zzeds zzeds, zzfik zzfik) {
        zzehc zzehc = this.zza;
        return zzehc != null ? zzehc : new zzehc(clock, zzehd, zzeds, zzfik);
    }
}
