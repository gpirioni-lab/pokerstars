package ul;

import em.a;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class c0 extends z implements em.c0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final WildcardType f46594b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Collection<a> f46595c = r.j();

    /* renamed from: d  reason: collision with root package name */
    private final boolean f46596d;

    public c0(@NotNull WildcardType wildcardType) {
        this.f46594b = wildcardType;
    }

    public boolean C() {
        return this.f46596d;
    }

    public boolean K() {
        return !Intrinsics.a(m.F(O().getUpperBounds()), Object.class);
    }

    /* renamed from: P */
    public z w() {
        Type[] upperBounds = O().getUpperBounds();
        Type[] lowerBounds = O().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + O());
        } else if (lowerBounds.length == 1) {
            return z.f46634a.a((Type) m.g0(lowerBounds));
        } else {
            if (upperBounds.length != 1) {
                return null;
            }
            Type type = (Type) m.g0(upperBounds);
            if (!Intrinsics.a(type, Object.class)) {
                return z.f46634a.a(type);
            }
            return null;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: Q */
    public WildcardType O() {
        return this.f46594b;
    }

    @NotNull
    public Collection<a> getAnnotations() {
        return this.f46595c;
    }
}
