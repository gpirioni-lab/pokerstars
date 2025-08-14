package com.google.android.gms.internal.gtm;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

@Deprecated
public final class zzaad extends AbstractList implements RandomAccess, zzyc {
    /* access modifiers changed from: private */
    public final zzyc zza;

    public zzaad(zzyc zzyc) {
        this.zza = zzyc;
    }

    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((zzyb) this.zza).get(i10);
    }

    public final Iterator iterator() {
        return new zzaac(this);
    }

    public final ListIterator listIterator(int i10) {
        return new zzaab(this, i10);
    }

    public final int size() {
        return this.zza.size();
    }

    public final zzyc zze() {
        return this;
    }

    public final Object zzf(int i10) {
        return this.zza.zzf(i10);
    }

    public final List zzh() {
        return this.zza.zzh();
    }

    public final void zzi(zzud zzud) {
        throw new UnsupportedOperationException();
    }
}
