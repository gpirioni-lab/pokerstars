package ul;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f46590a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static a f46591b;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Method f46592a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f46593b;

        public a(Method method, Method method2) {
            this.f46592a = method;
            this.f46593b = method2;
        }

        public final Method a() {
            return this.f46593b;
        }

        public final Method b() {
            return this.f46592a;
        }
    }

    private c() {
    }

    @NotNull
    public final a a(@NotNull Member member) {
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", new Class[0]), d.e(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return new a((Method) null, (Method) null);
        }
    }

    public final List<String> b(@NotNull Member member) {
        Method a10;
        a aVar = f46591b;
        if (aVar == null) {
            synchronized (this) {
                aVar = f46591b;
                if (aVar == null) {
                    aVar = f46590a.a(member);
                    f46591b = aVar;
                }
            }
        }
        Method b10 = aVar.b();
        if (b10 == null || (a10 = aVar.a()) == null) {
            return null;
        }
        Object[] objArr = (Object[]) b10.invoke(member, new Object[0]);
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object invoke : objArr) {
            arrayList.add((String) a10.invoke(invoke, new Object[0]));
        }
        return arrayList;
    }
}
