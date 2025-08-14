package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Map;

final class zzyp {
    zzyp() {
    }

    public static final int zza(int i10, Object obj, Object obj2) {
        zzyo zzyo = (zzyo) obj;
        zzyn zzyn = (zzyn) obj2;
        if (zzyo.isEmpty()) {
            return 0;
        }
        Iterator it = zzyo.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean zzb(Object obj) {
        return !((zzyo) obj).zze();
    }

    public static final Object zzc(Object obj, Object obj2) {
        zzyo zzyo = (zzyo) obj;
        zzyo zzyo2 = (zzyo) obj2;
        if (!zzyo2.isEmpty()) {
            if (!zzyo.zze()) {
                zzyo = zzyo.zzb();
            }
            zzyo.zzd(zzyo2);
        }
        return zzyo;
    }
}
