package dd;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import zc.b;

public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<? super T> f24930a;

    /* renamed from: b  reason: collision with root package name */
    private final Type f24931b;

    /* renamed from: c  reason: collision with root package name */
    private final int f24932c;

    protected a() {
        Type e10 = e();
        this.f24931b = e10;
        this.f24930a = b.k(e10);
        this.f24932c = e10.hashCode();
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    public static a<?> b(Type type) {
        return new a<>(type);
    }

    private Type e() {
        Class<a> cls = a.class;
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == cls) {
                return b.b(parameterizedType.getActualTypeArguments()[0]);
            }
        } else if (genericSuperclass == cls) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public final Class<? super T> c() {
        return this.f24930a;
    }

    public final Type d() {
        return this.f24931b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a) || !b.f(this.f24931b, ((a) obj).f24931b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f24932c;
    }

    public final String toString() {
        return b.t(this.f24931b);
    }

    private a(Type type) {
        Objects.requireNonNull(type);
        Type b10 = b.b(type);
        this.f24931b = b10;
        this.f24930a = b.k(b10);
        this.f24932c = b10.hashCode();
    }
}
