package kotlin.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.t;

public final class f {
    public static final <T> void a(@NotNull Function1<? super d<? super T>, ? extends Object> function1, @NotNull d<? super T> dVar) {
        d d10 = c.d(c.a(function1, dVar));
        t.a aVar = t.f39789b;
        d10.resumeWith(t.b(Unit.f39065a));
    }

    public static final <R, T> void b(@NotNull Function2<? super R, ? super d<? super T>, ? extends Object> function2, R r10, @NotNull d<? super T> dVar) {
        d d10 = c.d(c.b(function2, r10, dVar));
        t.a aVar = t.f39789b;
        d10.resumeWith(t.b(Unit.f39065a));
    }
}
