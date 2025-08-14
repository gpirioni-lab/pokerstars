package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qn.d0;
import qn.l0;
import rn.a;
import rn.b;

final /* synthetic */ class k {
    @NotNull
    public static final <T> t0<T> a(@NotNull m0 m0Var, @NotNull CoroutineContext coroutineContext, @NotNull o0 o0Var, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2) {
        u0 u0Var;
        CoroutineContext e10 = i0.e(m0Var, coroutineContext);
        if (o0Var.isLazy()) {
            u0Var = new i2(e10, function2);
        } else {
            u0Var = new u0(e10, true);
        }
        u0Var.U0(o0Var, u0Var, function2);
        return u0Var;
    }

    public static /* synthetic */ t0 b(m0 m0Var, CoroutineContext coroutineContext, o0 o0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = g.f39114a;
        }
        if ((i10 & 2) != 0) {
            o0Var = o0.DEFAULT;
        }
        return i.a(m0Var, coroutineContext, o0Var, function2);
    }

    @NotNull
    public static final y1 c(@NotNull m0 m0Var, @NotNull CoroutineContext coroutineContext, @NotNull o0 o0Var, @NotNull Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2) {
        a aVar;
        CoroutineContext e10 = i0.e(m0Var, coroutineContext);
        if (o0Var.isLazy()) {
            aVar = new j2(e10, function2);
        } else {
            aVar = new t2(e10, true);
        }
        aVar.U0(o0Var, aVar, function2);
        return aVar;
    }

    public static /* synthetic */ y1 d(m0 m0Var, CoroutineContext coroutineContext, o0 o0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = g.f39114a;
        }
        if ((i10 & 2) != 0) {
            o0Var = o0.DEFAULT;
        }
        return i.c(m0Var, coroutineContext, o0Var, function2);
    }

    /* JADX INFO: finally extract failed */
    public static final <T> Object e(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        Object obj;
        CoroutineContext context = dVar.getContext();
        CoroutineContext d10 = i0.d(context, coroutineContext);
        c2.i(d10);
        if (d10 == context) {
            d0 d0Var = new d0(d10, dVar);
            obj = b.c(d0Var, d0Var, function2);
        } else {
            e.b bVar = e.V;
            if (Intrinsics.a(d10.get(bVar), context.get(bVar))) {
                e3 e3Var = new e3(d10, dVar);
                CoroutineContext context2 = e3Var.getContext();
                Object c10 = l0.c(context2, (Object) null);
                try {
                    Object c11 = b.c(e3Var, e3Var, function2);
                    l0.a(context2, c10);
                    obj = c11;
                } catch (Throwable th2) {
                    l0.a(context2, c10);
                    throw th2;
                }
            } else {
                y0 y0Var = new y0(d10, dVar);
                a.e(function2, y0Var, y0Var, (Function1) null, 4, (Object) null);
                obj = y0Var.V0();
            }
        }
        if (obj == d.f()) {
            h.c(dVar);
        }
        return obj;
    }
}
