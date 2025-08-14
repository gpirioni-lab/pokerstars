package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

@Deprecated
public final class zzgup extends AbstractList implements RandomAccess, zzgsi {
    /* access modifiers changed from: private */
    public final zzgsi zza;

    public zzgup(zzgsi zzgsi) {
        this.zza = zzgsi;
    }

    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((zzgsh) this.zza).get(i10);
    }

    public final Iterator iterator() {
        return new zzguo(this);
    }

    public final ListIterator listIterator(int i10) {
        return new zzgun(this, i10);
    }

    public final int size() {
        return this.zza.size();
    }

    public final zzgsi zze() {
        return this;
    }

    public final Object zzf(int i10) {
        return this.zza.zzf(i10);
    }

    public final List zzh() {
        return this.zza.zzh();
    }

    public final void zzi(zzgqi zzgqi) {
        throw new UnsupportedOperationException();
    }
}
