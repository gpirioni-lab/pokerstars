package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

final class zzful extends zzfwd {
    boolean zza;
    final /* synthetic */ Object zzb;

    zzful(Object obj) {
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
