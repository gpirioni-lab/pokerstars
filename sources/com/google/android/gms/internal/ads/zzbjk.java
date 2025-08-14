package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

public final class zzbjk implements zzbir {
    private final zzdue zza;

    public zzbjk(zzdue zzdue) {
        Preconditions.checkNotNull(zzdue, "The Inspector Manager must not be null");
        this.zza = zzdue;
    }

    public final void zza(Object obj, Map map) {
        if (map != null && map.containsKey("extras")) {
            long j10 = Long.MAX_VALUE;
            if (map.containsKey("expires")) {
                try {
                    j10 = Long.parseLong((String) map.get("expires"));
                } catch (NumberFormatException unused) {
                }
            }
            this.zza.zzi((String) map.get("extras"), j10);
        }
    }
}
