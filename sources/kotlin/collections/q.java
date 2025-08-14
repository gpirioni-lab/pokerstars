package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tk.b;

class q {
    @NotNull
    public static <E> List<E> a(@NotNull List<E> list) {
        return ((b) list).i();
    }

    @NotNull
    public static final <T> Object[] b(@NotNull T[] tArr, boolean z10) {
        Class<Object[]> cls = Object[].class;
        if (!z10 || !Intrinsics.a(tArr.getClass(), cls)) {
            return Arrays.copyOf(tArr, tArr.length, cls);
        }
        return tArr;
    }

    @NotNull
    public static <E> List<E> c() {
        return new b();
    }

    @NotNull
    public static <E> List<E> d(int i10) {
        return new b(i10);
    }

    @NotNull
    public static <T> List<T> e(T t10) {
        return Collections.singletonList(t10);
    }
}
