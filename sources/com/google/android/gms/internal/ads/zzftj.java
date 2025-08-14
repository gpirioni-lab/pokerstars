package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

final class zzftj extends AbstractSet {
    final /* synthetic */ zzftm zza;

    zzftj(zzftm zzftm) {
        this.zza = zzftm;
    }

    public final void clear() {
        this.zza.clear();
    }

    public final boolean contains(Object obj) {
        return this.zza.containsKey(obj);
    }

    public final Iterator iterator() {
        zzftm zzftm = this.zza;
        Map zzj = zzftm.zzj();
        if (zzj != null) {
            return zzj.keySet().iterator();
        }
        return new zzftd(zzftm);
    }

    public final boolean remove(Object obj) {
        Map zzj = this.zza.zzj();
        if (zzj != null) {
            return zzj.keySet().remove(obj);
        }
        if (this.zza.zzs(obj) == zzftm.zzd) {
            return false;
        }
        return true;
    }

    public final int size() {
        return this.zza.size();
    }
}
