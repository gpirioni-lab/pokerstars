package com.google.android.gms.internal.gtm;

import java.util.AbstractList;
import java.util.List;

public final class zzxq extends AbstractList {
    private final List zza;
    private final zzxp zzb;

    public zzxq(List list, zzxp zzxp) {
        this.zza = list;
        this.zzb = zzxp;
    }

    public final Object get(int i10) {
        return this.zzb.zzb(this.zza.get(i10));
    }

    public final int size() {
        return this.zza.size();
    }
}
