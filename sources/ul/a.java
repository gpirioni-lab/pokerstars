package ul;

import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;

final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46575a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static C0865a f46576b;

    /* renamed from: ul.a$a  reason: collision with other inner class name */
    public static final class C0865a {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46577a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f46578b;

        public C0865a(Method method, Method method2) {
            this.f46577a = method;
            this.f46578b = method2;
        }

        public final Method a() {
            return this.f46578b;
        }

        public final Method b() {
            return this.f46577a;
        }
    }

    private a() {
    }

    private final C0865a a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new C0865a(cls.getMethod("getType", new Class[0]), cls.getMethod("getAccessor", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new C0865a((Method) null, (Method) null);
        }
    }

    private final C0865a b(Object obj) {
        C0865a aVar = f46576b;
        if (aVar != null) {
            return aVar;
        }
        C0865a a10 = a(obj);
        f46576b = a10;
        return a10;
    }

    public final Method c(@NotNull Object obj) {
        Method a10 = b(obj).a();
        if (a10 == null) {
            return null;
        }
        return (Method) a10.invoke(obj, new Object[0]);
    }

    public final Class<?> d(@NotNull Object obj) {
        Method b10 = b(obj).b();
        if (b10 == null) {
            return null;
        }
        return (Class) b10.invoke(obj, new Object[0]);
    }
}
