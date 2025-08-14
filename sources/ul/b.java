package ul;

import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f46580a = new b();

    /* renamed from: b  reason: collision with root package name */
    private static a f46581b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46582a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f46583b;

        /* renamed from: c  reason: collision with root package name */
        private final Method f46584c;

        /* renamed from: d  reason: collision with root package name */
        private final Method f46585d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f46582a = method;
            this.f46583b = method2;
            this.f46584c = method3;
            this.f46585d = method4;
        }

        public final Method a() {
            return this.f46583b;
        }

        public final Method b() {
            return this.f46585d;
        }

        public final Method c() {
            return this.f46584c;
        }

        public final Method d() {
            return this.f46582a;
        }
    }

    private b() {
    }

    private final a a() {
        Class<Class> cls = Class.class;
        try {
            return new a(cls.getMethod("isSealed", new Class[0]), cls.getMethod("getPermittedSubclasses", new Class[0]), cls.getMethod("isRecord", new Class[0]), cls.getMethod("getRecordComponents", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new a((Method) null, (Method) null, (Method) null, (Method) null);
        }
    }

    private final a b() {
        a aVar = f46581b;
        if (aVar != null) {
            return aVar;
        }
        a a10 = a();
        f46581b = a10;
        return a10;
    }

    public final Class<?>[] c(@NotNull Class<?> cls) {
        Method a10 = b().a();
        if (a10 == null) {
            return null;
        }
        return (Class[]) a10.invoke(cls, new Object[0]);
    }

    public final Object[] d(@NotNull Class<?> cls) {
        Method b10 = b().b();
        if (b10 == null) {
            return null;
        }
        return (Object[]) b10.invoke(cls, new Object[0]);
    }

    public final Boolean e(@NotNull Class<?> cls) {
        Method c10 = b().c();
        if (c10 == null) {
            return null;
        }
        return (Boolean) c10.invoke(cls, new Object[0]);
    }

    public final Boolean f(@NotNull Class<?> cls) {
        Method d10 = b().d();
        if (d10 == null) {
            return null;
        }
        return (Boolean) d10.invoke(cls, new Object[0]);
    }
}
