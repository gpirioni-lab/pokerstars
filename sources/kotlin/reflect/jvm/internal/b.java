package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f42596a;

    static {
        Object obj;
        try {
            t.a aVar = t.f39789b;
            obj = t.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            t.a aVar2 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        if (t.h(obj)) {
            Class cls = (Class) obj;
            obj = Boolean.TRUE;
        }
        Object b10 = t.b(obj);
        Boolean bool = Boolean.FALSE;
        if (t.g(b10)) {
            b10 = bool;
        }
        f42596a = ((Boolean) b10).booleanValue();
    }

    @NotNull
    public static final <V> a<V> a(@NotNull Function1<? super Class<?>, ? extends V> function1) {
        return f42596a ? new d(function1) : new f(function1);
    }
}
