package rn;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t0;
import ln.a3;
import ln.c0;
import ln.h2;
import org.jetbrains.annotations.NotNull;
import qn.d0;
import qn.l0;
import sk.t;
import sk.u;

public final class b {
    public static final <T> void a(@NotNull Function1<? super d<? super T>, ? extends Object> function1, @NotNull d<? super T> dVar) {
        CoroutineContext context;
        Object c10;
        d<? super T> a10 = h.a(dVar);
        try {
            context = dVar.getContext();
            c10 = l0.c(context, (Object) null);
            Object invoke = ((Function1) t0.f(function1, 1)).invoke(a10);
            l0.a(context, c10);
            if (invoke != d.f()) {
                a10.resumeWith(t.b(invoke));
            }
        } catch (Throwable th2) {
            t.a aVar = t.f39789b;
            a10.resumeWith(t.b(u.a(th2)));
        }
    }

    public static final <R, T> void b(@NotNull Function2<? super R, ? super d<? super T>, ? extends Object> function2, R r10, @NotNull d<? super T> dVar) {
        CoroutineContext context;
        Object c10;
        d<? super T> a10 = h.a(dVar);
        try {
            context = dVar.getContext();
            c10 = l0.c(context, (Object) null);
            Object invoke = ((Function2) t0.f(function2, 2)).invoke(r10, a10);
            l0.a(context, c10);
            if (invoke != d.f()) {
                a10.resumeWith(t.b(invoke));
            }
        } catch (Throwable th2) {
            t.a aVar = t.f39789b;
            a10.resumeWith(t.b(u.a(th2)));
        }
    }

    public static final <T, R> Object c(@NotNull d0<? super T> d0Var, R r10, @NotNull Function2<? super R, ? super d<? super T>, ? extends Object> function2) {
        Object obj;
        try {
            obj = ((Function2) t0.f(function2, 2)).invoke(r10, d0Var);
        } catch (Throwable th2) {
            obj = new c0(th2, false, 2, (DefaultConstructorMarker) null);
        }
        if (obj == d.f()) {
            return d.f();
        }
        Object t02 = d0Var.t0(obj);
        if (t02 == h2.f43777b) {
            return d.f();
        }
        if (!(t02 instanceof c0)) {
            return h2.h(t02);
        }
        throw ((c0) t02).f43726a;
    }

    public static final <T, R> Object d(@NotNull d0<? super T> d0Var, R r10, @NotNull Function2<? super R, ? super d<? super T>, ? extends Object> function2) {
        Object obj;
        boolean z10 = false;
        try {
            obj = ((Function2) t0.f(function2, 2)).invoke(r10, d0Var);
        } catch (Throwable th2) {
            obj = new c0(th2, false, 2, (DefaultConstructorMarker) null);
        }
        if (obj == d.f()) {
            return d.f();
        }
        Object t02 = d0Var.t0(obj);
        if (t02 == h2.f43777b) {
            return d.f();
        }
        if (t02 instanceof c0) {
            Throwable th3 = ((c0) t02).f43726a;
            if (!(th3 instanceof a3) || ((a3) th3).f43716a != d0Var) {
                z10 = true;
            }
            if (z10) {
                throw th3;
            } else if (obj instanceof c0) {
                throw ((c0) obj).f43726a;
            }
        } else {
            obj = h2.h(t02);
        }
        return obj;
    }
}
