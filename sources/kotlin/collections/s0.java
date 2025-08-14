package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import tk.j;

class s0 {
    @NotNull
    public static <E> Set<E> a(@NotNull Set<E> set) {
        return ((j) set).c();
    }

    @NotNull
    public static <E> Set<E> b() {
        return new j();
    }

    @NotNull
    public static <E> Set<E> c(int i10) {
        return new j(i10);
    }

    @NotNull
    public static <T> Set<T> d(T t10) {
        return Collections.singleton(t10);
    }
}
