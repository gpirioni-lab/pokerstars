package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

final class zzjo<K> implements Iterator<Map.Entry<K, Object>> {
    private Iterator<Map.Entry<K, Object>> zza;

    public zzjo(Iterator<Map.Entry<K, Object>> it) {
        this.zza = it;
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* synthetic */ Object next() {
        Map.Entry next = this.zza.next();
        if (next.getValue() instanceof zzjj) {
            return new zzjm(next);
        }
        return next;
    }

    public final void remove() {
        this.zza.remove();
    }
}
