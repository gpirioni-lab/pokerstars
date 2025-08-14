package rm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public abstract class g<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f46356a;

    public g(T t10) {
        this.f46356a = t10;
    }

    @NotNull
    public abstract g0 a(@NotNull h0 h0Var);

    public T b() {
        return this.f46356a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            Object b10 = b();
            Object obj2 = null;
            g gVar = obj instanceof g ? (g) obj : null;
            if (gVar != null) {
                obj2 = gVar.b();
            }
            return Intrinsics.a(b10, obj2);
        }
    }

    public int hashCode() {
        Object b10 = b();
        if (b10 != null) {
            return b10.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return String.valueOf(b());
    }
}
