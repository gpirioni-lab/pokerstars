package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;

public final class zzgjr {
    private HashMap zza = new HashMap();

    public final zzgjt zza() {
        if (this.zza != null) {
            zzgjt zzgjt = new zzgjt(Collections.unmodifiableMap(this.zza), (zzgjs) null);
            this.zza = null;
            return zzgjt;
        }
        throw new IllegalStateException("cannot call build() twice");
    }
}
