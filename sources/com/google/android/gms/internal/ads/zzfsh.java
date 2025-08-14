package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

final class zzfsh extends zzfuu {
    final /* synthetic */ zzfsj zza;

    zzfsh(zzfsj zzfsj) {
        this.zza = zzfsj;
    }

    public final boolean contains(Object obj) {
        return zzftc.zza(this.zza.zza.entrySet(), obj);
    }

    public final Iterator iterator() {
        return new zzfsi(this.zza);
    }

    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        zzfsw.zzo(this.zza.zzb, entry.getKey());
        return true;
    }

    /* access modifiers changed from: package-private */
    public final Map zza() {
        return this.zza;
    }
}
