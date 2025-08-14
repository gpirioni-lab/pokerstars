package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

final class zzfuq extends AbstractSequentialList implements Serializable {
    final List zza;
    final zzfqw zzb;

    zzfuq(List list, zzfqw zzfqw) {
        this.zza = list;
        this.zzb = zzfqw;
    }

    public final ListIterator listIterator(int i10) {
        return new zzfup(this, this.zza.listIterator(i10));
    }

    /* access modifiers changed from: protected */
    public final void removeRange(int i10, int i11) {
        this.zza.subList(i10, i11).clear();
    }

    public final int size() {
        return this.zza.size();
    }
}
