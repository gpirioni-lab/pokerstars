package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

class zzfss implements Iterator {
    final Iterator zza;
    final Collection zzb;
    final /* synthetic */ zzfst zzc;

    zzfss(zzfst zzfst) {
        Iterator it;
        this.zzc = zzfst;
        Collection collection = zzfst.zzb;
        this.zzb = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.zza = it;
    }

    zzfss(zzfst zzfst, Iterator it) {
        this.zzc = zzfst;
        this.zzb = zzfst.zzb;
        this.zza = it;
    }

    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    public final Object next() {
        zza();
        return this.zza.next();
    }

    public final void remove() {
        this.zza.remove();
        zzfsw zzfsw = this.zzc.zze;
        zzfsw.zzb = zzfsw.zzb - 1;
        this.zzc.zzc();
    }

    /* access modifiers changed from: package-private */
    public final void zza() {
        this.zzc.zzb();
        if (this.zzc.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }
}
