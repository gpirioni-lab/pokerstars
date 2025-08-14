package com.google.android.gms.internal.gtm;

import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;

@VisibleForTesting
public final class zzrt {
    private final Map zza = new HashMap();
    private zzam zzb;

    private zzrt() {
    }

    public final zzrr zza() {
        return new zzrr(this.zza, this.zzb, (zzrq) null);
    }

    public final zzrt zzb(String str, zzam zzam) {
        this.zza.put(str, zzam);
        return this;
    }

    public final zzrt zzc(zzam zzam) {
        this.zzb = zzam;
        return this;
    }

    /* synthetic */ zzrt(zzrs zzrs) {
    }
}
