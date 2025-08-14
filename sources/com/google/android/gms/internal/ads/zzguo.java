package com.google.android.gms.internal.ads;

import java.util.Iterator;

final class zzguo implements Iterator {
    final Iterator zza;
    final /* synthetic */ zzgup zzb;

    zzguo(zzgup zzgup) {
        this.zzb = zzgup;
        this.zza = zzgup.zza.iterator();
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
