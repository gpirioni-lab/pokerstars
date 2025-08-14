package kotlin.collections;

import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

class t0 extends s0 {
    @NotNull
    public static <T> Set<T> e() {
        return d0.f39082a;
    }

    @NotNull
    public static <T> LinkedHashSet<T> f(@NotNull T... tArr) {
        return (LinkedHashSet) m.k0(tArr, new LinkedHashSet(m0.e(tArr.length)));
    }

    @NotNull
    public static <T> Set<T> g(@NotNull T... tArr) {
        return (Set) m.k0(tArr, new LinkedHashSet(m0.e(tArr.length)));
    }

    @NotNull
    public static final <T> Set<T> h(@NotNull Set<? extends T> set) {
        int size = set.size();
        if (size == 0) {
            return e();
        }
        if (size != 1) {
            return set;
        }
        return s0.d(set.iterator().next());
    }

    @NotNull
    public static <T> Set<T> i(@NotNull T... tArr) {
        return tArr.length > 0 ? m.E0(tArr) : e();
    }
}
