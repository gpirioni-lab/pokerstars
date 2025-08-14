package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

final class zzgtq implements Iterator {
    private final ArrayDeque zza;
    private zzgqd zzb;

    /* synthetic */ zzgtq(zzgqi zzgqi, zzgtp zzgtp) {
        if (zzgqi instanceof zzgts) {
            zzgts zzgts = (zzgts) zzgqi;
            ArrayDeque arrayDeque = new ArrayDeque(zzgts.zzf());
            this.zza = arrayDeque;
            arrayDeque.push(zzgts);
            this.zzb = zzb(zzgts.zzd);
            return;
        }
        this.zza = null;
        this.zzb = (zzgqd) zzgqi;
    }

    private final zzgqd zzb(zzgqi zzgqi) {
        while (zzgqi instanceof zzgts) {
            zzgts zzgts = (zzgts) zzgqi;
            this.zza.push(zzgts);
            zzgqi = zzgts.zzd;
        }
        return (zzgqd) zzgqi;
    }

    public final boolean hasNext() {
        return this.zzb != null;
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: zza */
    public final zzgqd next() {
        zzgqd zzgqd;
        zzgqd zzgqd2 = this.zzb;
        if (zzgqd2 != null) {
            do {
                ArrayDeque arrayDeque = this.zza;
                zzgqd = null;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    this.zzb = zzgqd;
                } else {
                    zzgqd = zzb(((zzgts) this.zza.pop()).zze);
                }
            } while (zzgqd.zzd() == 0);
            this.zzb = zzgqd;
            return zzgqd2;
        }
        throw new NoSuchElementException();
    }
}
