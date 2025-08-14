package com.google.android.gms.internal.measurement;

import java.util.Iterator;

final class zzmd implements Iterator<String> {
    private Iterator<String> zza;
    private final /* synthetic */ zzmb zzb;

    zzmd(zzmb zzmb) {
        this.zzb = zzmb;
        this.zza = zzmb.zza.iterator();
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* synthetic */ Object next() {
        return this.zza.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
