package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

class u0 extends t0 {
    @NotNull
    public static <T> Set<T> j(@NotNull Set<? extends T> set, @NotNull Iterable<? extends T> iterable) {
        Collection<? extends T> B = w.B(iterable);
        if (B.isEmpty()) {
            return z.X0(set);
        }
        if (B instanceof Set) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (T next : set) {
                if (!B.contains(next)) {
                    linkedHashSet.add(next);
                }
            }
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(set);
        linkedHashSet2.removeAll(B);
        return linkedHashSet2;
    }

    @NotNull
    public static <T> Set<T> k(@NotNull Set<? extends T> set, T t10) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(m0.e(set.size()));
        boolean z10 = false;
        for (T next : set) {
            boolean z11 = true;
            if (!z10 && Intrinsics.a(next, t10)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                linkedHashSet.add(next);
            }
        }
        return linkedHashSet;
    }

    @NotNull
    public static <T> Set<T> l(@NotNull Set<? extends T> set, @NotNull Iterable<? extends T> iterable) {
        int i10;
        Integer v10 = s.v(iterable);
        if (v10 != null) {
            i10 = set.size() + v10.intValue();
        } else {
            i10 = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(m0.e(i10));
        linkedHashSet.addAll(set);
        boolean unused = w.z(linkedHashSet, iterable);
        return linkedHashSet;
    }

    @NotNull
    public static <T> Set<T> m(@NotNull Set<? extends T> set, T t10) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(m0.e(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t10);
        return linkedHashSet;
    }
}
