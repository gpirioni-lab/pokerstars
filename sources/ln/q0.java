package ln;

import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import qn.j;
import sk.t;
import sk.u;

public final class q0 {
    @NotNull
    public static final String a(@NotNull Object obj) {
        return obj.getClass().getSimpleName();
    }

    @NotNull
    public static final String b(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @NotNull
    public static final String c(@NotNull d<?> dVar) {
        Object obj;
        if (dVar instanceof j) {
            return dVar.toString();
        }
        try {
            t.a aVar = t.f39789b;
            obj = t.b(dVar + '@' + b(dVar));
        } catch (Throwable th2) {
            t.a aVar2 = t.f39789b;
            obj = t.b(u.a(th2));
        }
        Throwable e10 = t.e(obj);
        String str = obj;
        if (e10 != null) {
            str = dVar.getClass().getName() + '@' + b(dVar);
        }
        return (String) str;
    }
}
