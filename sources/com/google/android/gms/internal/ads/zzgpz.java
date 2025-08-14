package com.google.android.gms.internal.ads;

import com.google.common.primitives.UnsignedBytes;
import java.util.Comparator;

final class zzgpz implements Comparator {
    zzgpz() {
    }

    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzgqi zzgqi = (zzgqi) obj;
        zzgqi zzgqi2 = (zzgqi) obj2;
        zzgqc zzs = zzgqi.iterator();
        zzgqc zzs2 = zzgqi2.iterator();
        while (zzs.hasNext() && zzs2.hasNext()) {
            int compareTo = Integer.valueOf(zzs.zza() & UnsignedBytes.MAX_VALUE).compareTo(Integer.valueOf(zzs2.zza() & UnsignedBytes.MAX_VALUE));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(zzgqi.zzd()).compareTo(Integer.valueOf(zzgqi2.zzd()));
    }
}
