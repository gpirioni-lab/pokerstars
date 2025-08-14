package com.google.android.gms.internal.gtm;

import java.util.Iterator;

final class zzaac implements Iterator {
    final Iterator zza;
    final /* synthetic */ zzaad zzb;

    zzaac(zzaad zzaad) {
        this.zzb = zzaad;
        this.zza = zzaad.zza.iterator();
    }

    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.zza.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
