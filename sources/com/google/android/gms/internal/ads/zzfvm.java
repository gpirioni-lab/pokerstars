package com.google.android.gms.internal.ads;

import java.util.Comparator;

public abstract class zzfvm implements Comparator {
    protected zzfvm() {
    }

    public static zzfvm zzb(Comparator comparator) {
        if (comparator instanceof zzfvm) {
            return (zzfvm) comparator;
        }
        return new zzfto(comparator);
    }

    public static zzfvm zzc() {
        return zzfvk.zza;
    }

    public abstract int compare(Object obj, Object obj2);

    public zzfvm zza() {
        return new zzfvv(this);
    }
}
