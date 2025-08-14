package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

abstract class zzgyp implements zzgyt {
    private final Map zza;

    zzgyp(Map map) {
        this.zza = Collections.unmodifiableMap(map);
    }

    /* access modifiers changed from: package-private */
    public final Map zza() {
        return this.zza;
    }
}
