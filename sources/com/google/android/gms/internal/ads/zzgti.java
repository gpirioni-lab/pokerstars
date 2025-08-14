package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class zzgti {
    private static final zzgti zza = new zzgti();
    private final zzgtu zzb = new zzgss();
    private final ConcurrentMap zzc = new ConcurrentHashMap();

    private zzgti() {
    }

    public static zzgti zza() {
        return zza;
    }

    public final zzgtt zzb(Class cls) {
        zzgsa.zzc(cls, "messageType");
        zzgtt zzgtt = (zzgtt) this.zzc.get(cls);
        if (zzgtt == null) {
            zzgtt = this.zzb.zza(cls);
            zzgsa.zzc(cls, "messageType");
            zzgtt zzgtt2 = (zzgtt) this.zzc.putIfAbsent(cls, zzgtt);
            if (zzgtt2 == null) {
                return zzgtt;
            }
            return zzgtt2;
        }
        return zzgtt;
    }
}
