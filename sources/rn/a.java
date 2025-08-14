package rn;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import qn.k;
import sk.t;
import sk.u;

public final class a {
    private static final void a(d<?> dVar, Throwable th2) {
        t.a aVar = t.f39789b;
        dVar.resumeWith(t.b(u.a(th2)));
        throw th2;
    }

    public static final void b(@NotNull d<? super Unit> dVar, @NotNull d<?> dVar2) {
        try {
            d d10 = c.d(dVar);
            t.a aVar = t.f39789b;
            k.c(d10, t.b(Unit.f39065a), (Function1) null, 2, (Object) null);
        } catch (Throwable th2) {
            a(dVar2, th2);
        }
    }

    public static final <T> void c(@NotNull Function1<? super d<? super T>, ? extends Object> function1, @NotNull d<? super T> dVar) {
        try {
            d d10 = c.d(c.a(function1, dVar));
            t.a aVar = t.f39789b;
            k.c(d10, t.b(Unit.f39065a), (Function1) null, 2, (Object) null);
        } catch (Throwable th2) {
            a(dVar, th2);
        }
    }

    public static final <R, T> void d(@NotNull Function2<? super R, ? super d<? super T>, ? extends Object> function2, R r10, @NotNull d<? super T> dVar, Function1<? super Throwable, Unit> function1) {
        try {
            d d10 = c.d(c.b(function2, r10, dVar));
            t.a aVar = t.f39789b;
            k.b(d10, t.b(Unit.f39065a), function1);
        } catch (Throwable th2) {
            a(dVar, th2);
        }
    }

    public static /* synthetic */ void e(Function2 function2, Object obj, d dVar, Function1 function1, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        d(function2, obj, dVar, function1);
    }
}
