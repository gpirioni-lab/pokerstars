package wk;

import java.io.Serializable;
import java.lang.Enum;
import org.jetbrains.annotations.NotNull;

final class c<T extends Enum<T>> extends kotlin.collections.c<T> implements a<T>, Serializable {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final T[] f40791b;

    public c(@NotNull T[] tArr) {
        this.f40791b = tArr;
    }

    private final Object writeReplace() {
        return new d(this.f40791b);
    }

    public int b() {
        return this.f40791b.length;
    }

    public boolean c(@NotNull T t10) {
        return ((Enum) m.M(this.f40791b, t10.ordinal())) == t10;
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        return c((Enum) obj);
    }

    @NotNull
    /* renamed from: d */
    public T get(int i10) {
        kotlin.collections.c.f39074a.b(i10, this.f40791b.length);
        return this.f40791b[i10];
    }

    public int e(@NotNull T t10) {
        int ordinal = t10.ordinal();
        if (((Enum) m.M(this.f40791b, ordinal)) == t10) {
            return ordinal;
        }
        return -1;
    }

    public int f(@NotNull T t10) {
        return indexOf(t10);
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return e((Enum) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return f((Enum) obj);
    }
}
