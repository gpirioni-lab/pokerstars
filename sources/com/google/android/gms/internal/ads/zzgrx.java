package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.List;

public final class zzgrx extends AbstractList {
    private final List zza;
    private final zzgrw zzb;

    public zzgrx(List list, zzgrw zzgrw) {
        this.zza = list;
        this.zzb = zzgrw;
    }

    public final Object get(int i10) {
        zzayc zzb2 = zzayc.zzb(((Integer) this.zza.get(i10)).intValue());
        if (zzb2 == null) {
            return zzayc.AD_FORMAT_TYPE_UNSPECIFIED;
        }
        return zzb2;
    }

    public final int size() {
        return this.zza.size();
    }
}
