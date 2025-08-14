package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

final class zzftl extends AbstractCollection {
    final /* synthetic */ zzftm zza;

    zzftl(zzftm zzftm) {
        this.zza = zzftm;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final Iterator iterator() {
        zzftm zzftm = this.zza;
        Map zzj = zzftm.zzj();
        if (zzj != null) {
            return zzj.values().iterator();
        }
        return new zzftf(zzftm);
    }

    public final int size() {
        return this.zza.size();
    }
}
