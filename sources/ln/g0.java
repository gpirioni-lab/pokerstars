package ln;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

public final class g0 {
    @NotNull
    public static final <T> Object a(Object obj, @NotNull d<? super T> dVar) {
        if (!(obj instanceof c0)) {
            return t.b(obj);
        }
        t.a aVar = t.f39789b;
        return t.b(u.a(((c0) obj).f43726a));
    }

    public static final <T> Object b(@NotNull Object obj, Function1<? super Throwable, Unit> function1) {
        Throwable e10 = t.e(obj);
        if (e10 != null) {
            return new c0(e10, false, 2, (DefaultConstructorMarker) null);
        }
        if (function1 != null) {
            return new d0(obj, function1);
        }
        return obj;
    }

    public static final <T> Object c(@NotNull Object obj, @NotNull o<?> oVar) {
        Throwable e10 = t.e(obj);
        if (e10 == null) {
            return obj;
        }
        return new c0(e10, false, 2, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Object d(Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return b(obj, function1);
    }
}
