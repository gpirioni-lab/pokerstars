package com.google.android.gms.internal.gtm;

import java.util.NoSuchElementException;

final class zzsy extends zzti {
    boolean zza;
    final /* synthetic */ Object zzb;

    zzsy(Object obj) {
        this.zzb = obj;
    }

    public final boolean hasNext() {
        return !this.zza;
    }

    public final Object next() {
        if (!this.zza) {
            this.zza = true;
            return this.zzb;
        }
        throw new NoSuchElementException();
    }
}
