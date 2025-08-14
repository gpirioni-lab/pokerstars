package qn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ln.l0;
import org.jetbrains.annotations.NotNull;

public final class z {

    static final class a extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function1<E, Unit> f45908l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ E f45909m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ CoroutineContext f45910n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Function1<? super E, Unit> function1, E e10, CoroutineContext coroutineContext) {
            super(1);
            this.f45908l = function1;
            this.f45909m = e10;
            this.f45910n = coroutineContext;
        }

        public final void b(@NotNull Throwable th2) {
            z.b(this.f45908l, this.f45909m, this.f45910n);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final <E> Function1<Throwable, Unit> a(@NotNull Function1<? super E, Unit> function1, E e10, @NotNull CoroutineContext coroutineContext) {
        return new a(function1, e10, coroutineContext);
    }

    public static final <E> void b(@NotNull Function1<? super E, Unit> function1, E e10, @NotNull CoroutineContext coroutineContext) {
        q0 c10 = c(function1, e10, (q0) null);
        if (c10 != null) {
            l0.a(coroutineContext, c10);
        }
    }

    public static final <E> q0 c(@NotNull Function1<? super E, Unit> function1, E e10, q0 q0Var) {
        try {
            function1.invoke(e10);
        } catch (Throwable th2) {
            if (q0Var == null || q0Var.getCause() == th2) {
                return new q0("Exception in undelivered element handler for " + e10, th2);
            }
            f.a(q0Var, th2);
        }
        return q0Var;
    }

    public static /* synthetic */ q0 d(Function1 function1, Object obj, q0 q0Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            q0Var = null;
        }
        return c(function1, obj, q0Var);
    }
}
