package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Map;

final class zzxy implements Iterator {
    private final Iterator zza;

    public zzxy(Iterator it) {
        this.zza = it;
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        if (entry.getValue() instanceof zzxz) {
            return new zzxx(entry, (zzxw) null);
        }
        return entry;
    }

    public final void remove() {
        this.zza.remove();
    }
}
