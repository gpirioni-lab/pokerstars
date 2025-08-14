package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

abstract class zzfti implements Iterator {
    int zzb;
    int zzc;
    int zzd = -1;
    final /* synthetic */ zzftm zze;

    /* synthetic */ zzfti(zzftm zzftm, zzfth zzfth) {
        this.zze = zzftm;
        this.zzb = zzftm.zzf;
        this.zzc = zzftm.zze();
    }

    private final void zzb() {
        if (this.zze.zzf != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    public final Object next() {
        zzb();
        if (hasNext()) {
            int i10 = this.zzc;
            this.zzd = i10;
            Object zza = zza(i10);
            this.zzc = this.zze.zzf(this.zzc);
            return zza;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        boolean z10;
        zzb();
        if (this.zzd >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzfri.zzj(z10, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        zzftm zzftm = this.zze;
        int i10 = this.zzd;
        Object[] objArr = zzftm.zzb;
        objArr.getClass();
        zzftm.remove(objArr[i10]);
        this.zzc--;
        this.zzd = -1;
    }

    /* access modifiers changed from: package-private */
    public abstract Object zza(int i10);
}
