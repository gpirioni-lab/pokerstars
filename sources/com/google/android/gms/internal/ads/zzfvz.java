package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

public final class zzfvz {
    static int zza(Set set) {
        int i10;
        int i11 = 0;
        for (Object next : set) {
            if (next != null) {
                i10 = next.hashCode();
            } else {
                i10 = 0;
            }
            i11 += i10;
        }
        return i11;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.util.Collection, java.util.Set] */
    public static Set zzb(Set set, zzfrj zzfrj) {
        if (set instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) set;
            if (sortedSet instanceof zzfvw) {
                zzfvw zzfvw = (zzfvw) sortedSet;
                return new zzfvx((SortedSet) zzfvw.zza, zzfrm.zza(zzfvw.zzb, zzfrj));
            }
            sortedSet.getClass();
            return new zzfvx(sortedSet, zzfrj);
        } else if (set instanceof zzfvw) {
            zzfvw zzfvw2 = (zzfvw) set;
            return new zzfvw(zzfvw2.zza, zzfrm.zza(zzfvw2.zzb, zzfrj));
        } else {
            set.getClass();
            return new zzfvw(set, zzfrj);
        }
    }

    static boolean zzc(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() != set2.size() || !set.containsAll(set2)) {
                    return false;
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    static boolean zzd(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof zzfvj) {
            collection = ((zzfvj) collection).zza();
        }
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            return zze(set, collection.iterator());
        }
        Iterator it = set.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    static boolean zze(Set set, Iterator it) {
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= set.remove(it.next());
        }
        return z10;
    }
}
