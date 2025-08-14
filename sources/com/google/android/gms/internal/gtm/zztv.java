package com.google.android.gms.internal.gtm;

import com.google.common.primitives.UnsignedBytes;
import java.util.Comparator;

final class zztv implements Comparator {
    zztv() {
    }

    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzud zzud = (zzud) obj;
        zzud zzud2 = (zzud) obj2;
        zztu zztu = new zztu(zzud);
        zztu zztu2 = new zztu(zzud2);
        while (zztu.hasNext() && zztu2.hasNext()) {
            int compareTo = Integer.valueOf(zztu.zza() & UnsignedBytes.MAX_VALUE).compareTo(Integer.valueOf(zztu2.zza() & UnsignedBytes.MAX_VALUE));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(zzud.zzd()).compareTo(Integer.valueOf(zzud2.zzd()));
    }
}
