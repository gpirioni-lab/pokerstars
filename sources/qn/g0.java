package qn;

import a.a;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class g0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final StackTraceElement f45850a = new a().a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f45851b;

    /* renamed from: c  reason: collision with root package name */
    private static final String f45852c;

    static {
        Object obj;
        Object obj2;
        try {
            t.a aVar = t.f39789b;
            obj = t.b(Class.forName("kotlin.coroutines.jvm.internal.a").getCanonicalName());
        } catch (Throwable th2) {
            t.a aVar2 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        if (t.e(obj) != null) {
            obj = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f45851b = (String) obj;
        try {
            obj2 = t.b(g0.class.getCanonicalName());
        } catch (Throwable th3) {
            t.a aVar3 = t.f39789b;
            obj2 = t.b(u.a(th3));
        }
        if (t.e(obj2) != null) {
            obj2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f45852c = (String) obj2;
    }

    @NotNull
    public static final <E extends Throwable> E a(@NotNull E e10) {
        return e10;
    }
}
