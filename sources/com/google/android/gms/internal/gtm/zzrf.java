package com.google.android.gms.internal.gtm;

import java.util.Iterator;

final class zzrf implements Iterator {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ Iterator zzb;

    zzrf(zzrg zzrg, Iterator it, Iterator it2) {
        this.zza = it;
        this.zzb = it2;
    }

    public final boolean hasNext() {
        return this.zza.hasNext() || this.zzb.hasNext();
    }

    public final /* bridge */ /* synthetic */ Object next() {
        if (this.zza.hasNext()) {
            return ((zzre) this.zza).next();
        }
        return (zzqz) this.zzb.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
