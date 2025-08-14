package qn;

import org.jetbrains.annotations.NotNull;
import qn.e0;

public final class f0<S extends e0<S>> {
    @NotNull
    public static <S extends e0<S>> Object a(Object obj) {
        return obj;
    }

    @NotNull
    public static final S b(Object obj) {
        if (obj != d.f45842a) {
            return (e0) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean c(Object obj) {
        return obj == d.f45842a;
    }
}
