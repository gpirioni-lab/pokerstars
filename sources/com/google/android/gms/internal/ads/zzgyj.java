package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

final class zzgyj implements Iterator {
    int zza = 0;
    final /* synthetic */ zzgyk zzb;

    zzgyj(zzgyk zzgyk) {
        this.zzb = zzgyk;
    }

    public final boolean hasNext() {
        return this.zza < this.zzb.zza.size() || this.zzb.zzb.hasNext();
    }

    public final Object next() {
        if (this.zza < this.zzb.zza.size()) {
            List list = this.zzb.zza;
            int i10 = this.zza;
            this.zza = i10 + 1;
            return list.get(i10);
        }
        zzgyk zzgyk = this.zzb;
        zzgyk.zza.add(zzgyk.zzb.next());
        return next();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
