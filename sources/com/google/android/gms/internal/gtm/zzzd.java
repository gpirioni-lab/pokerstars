package com.google.android.gms.internal.gtm;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class zzzd {
    private static final zzzd zza = new zzzd();
    private final zzzi zzb = new zzym();
    private final ConcurrentMap zzc = new ConcurrentHashMap();

    private zzzd() {
    }

    public static zzzd zza() {
        return zza;
    }

    public final zzzh zzb(Class cls) {
        zzxs.zzc(cls, "messageType");
        zzzh zzzh = (zzzh) this.zzc.get(cls);
        if (zzzh == null) {
            zzzh = this.zzb.zza(cls);
            zzxs.zzc(cls, "messageType");
            zzzh zzzh2 = (zzzh) this.zzc.putIfAbsent(cls, zzzh);
            if (zzzh2 == null) {
                return zzzh;
            }
            return zzzh2;
        }
        return zzzh;
    }
}
