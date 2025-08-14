package ul;

import em.a;
import em.f;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;

public final class k extends z implements f {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Type f46608b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final z f46609c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Collection<a> f46610d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f46611e;

    public k(@NotNull Type type) {
        z a10;
        this.f46608b = type;
        Type O = O();
        if (O instanceof GenericArrayType) {
            a10 = z.f46634a.a(((GenericArrayType) O).getGenericComponentType());
        } else {
            if (O instanceof Class) {
                Class cls = (Class) O;
                a10 = cls.isArray() ? z.f46634a.a(cls.getComponentType()) : a10;
            }
            throw new IllegalArgumentException("Not an array type (" + O().getClass() + "): " + O());
        }
        this.f46609c = a10;
        this.f46610d = r.j();
    }

    public boolean C() {
        return this.f46611e;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Type O() {
        return this.f46608b;
    }

    @NotNull
    /* renamed from: P */
    public z n() {
        return this.f46609c;
    }

    @NotNull
    public Collection<a> getAnnotations() {
        return this.f46610d;
    }
}
