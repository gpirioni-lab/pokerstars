package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

class zzfsv extends zzfst implements List {
    final /* synthetic */ zzfsw zzf;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzfsv(zzfsw zzfsw, Object obj, List list, zzfst zzfst) {
        super(zzfsw, obj, list, zzfst);
        this.zzf = zzfsw;
    }

    public final void add(int i10, Object obj) {
        zzb();
        boolean isEmpty = this.zzb.isEmpty();
        ((List) this.zzb).add(i10, obj);
        zzfsw zzfsw = this.zzf;
        zzfsw.zzb = zzfsw.zzb + 1;
        if (isEmpty) {
            zza();
        }
    }

    public final boolean addAll(int i10, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.zzb).addAll(i10, collection);
        if (!addAll) {
            return addAll;
        }
        int size2 = this.zzb.size();
        zzfsw zzfsw = this.zzf;
        zzfsw.zzb = zzfsw.zzb + (size2 - size);
        if (size != 0) {
            return addAll;
        }
        zza();
        return true;
    }

    public final Object get(int i10) {
        zzb();
        return ((List) this.zzb).get(i10);
    }

    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.zzb).indexOf(obj);
    }

    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.zzb).lastIndexOf(obj);
    }

    public final ListIterator listIterator() {
        zzb();
        return new zzfsu(this);
    }

    public final Object remove(int i10) {
        zzb();
        Object remove = ((List) this.zzb).remove(i10);
        zzfsw zzfsw = this.zzf;
        zzfsw.zzb = zzfsw.zzb - 1;
        zzc();
        return remove;
    }

    public final Object set(int i10, Object obj) {
        zzb();
        return ((List) this.zzb).set(i10, obj);
    }

    public final List subList(int i10, int i11) {
        zzb();
        zzfsw zzfsw = this.zzf;
        Object obj = this.zza;
        List subList = ((List) this.zzb).subList(i10, i11);
        zzfst zzfst = this.zzc;
        if (zzfst == null) {
            zzfst = this;
        }
        return zzfsw.zzh(obj, subList, zzfst);
    }

    public final ListIterator listIterator(int i10) {
        zzb();
        return new zzfsu(this, i10);
    }
}
