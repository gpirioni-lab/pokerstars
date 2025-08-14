package ul;

import em.w;
import em.x;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

public final class y extends t implements w {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Object f46633a;

    public y(@NotNull Object obj) {
        this.f46633a = obj;
    }

    @NotNull
    public Member P() {
        Method c10 = a.f46575a.c(this.f46633a);
        if (c10 != null) {
            return c10;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public boolean b() {
        return false;
    }

    @NotNull
    public x getType() {
        Class<?> d10 = a.f46575a.d(this.f46633a);
        if (d10 != null) {
            return new n(d10);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
