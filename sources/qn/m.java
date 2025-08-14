package qn;

import sk.t;
import sk.u;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f45871a;

    static {
        Object obj;
        try {
            t.a aVar = t.f39789b;
            obj = t.b(Class.forName("android.os.Build"));
        } catch (Throwable th2) {
            t.a aVar2 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        f45871a = t.h(obj);
    }

    public static final boolean a() {
        return f45871a;
    }
}
