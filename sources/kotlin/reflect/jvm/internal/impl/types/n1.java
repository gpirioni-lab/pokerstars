package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.l;
import kotlin.reflect.jvm.internal.impl.types.error.h;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class n1 {
    @NotNull
    public static final o0 a(@NotNull g0 g0Var) {
        u1 N0 = g0Var.N0();
        o0 o0Var = N0 instanceof o0 ? (o0) N0 : null;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalStateException(("This is should be simple type: " + g0Var).toString());
    }

    @NotNull
    public static final g0 b(@NotNull g0 g0Var, @NotNull List<? extends j1> list, @NotNull g gVar) {
        return e(g0Var, list, gVar, (List) null, 4, (Object) null);
    }

    @NotNull
    public static final g0 c(@NotNull g0 g0Var, @NotNull List<? extends j1> list, @NotNull g gVar, @NotNull List<? extends j1> list2) {
        if ((list.isEmpty() || list == g0Var.I0()) && gVar == g0Var.getAnnotations()) {
            return g0Var;
        }
        b1 J0 = g0Var.J0();
        if ((gVar instanceof l) && gVar.isEmpty()) {
            gVar = g.W.b();
        }
        b1 a10 = c1.a(J0, gVar);
        u1 N0 = g0Var.N0();
        if (N0 instanceof a0) {
            a0 a0Var = (a0) N0;
            return h0.d(d(a0Var.S0(), list, a10), d(a0Var.T0(), list2, a10));
        } else if (N0 instanceof o0) {
            return d((o0) N0, list, a10);
        } else {
            throw new r();
        }
    }

    @NotNull
    public static final o0 d(@NotNull o0 o0Var, @NotNull List<? extends j1> list, @NotNull b1 b1Var) {
        if (list.isEmpty() && b1Var == o0Var.J0()) {
            return o0Var;
        }
        if (list.isEmpty()) {
            return o0Var.S0(b1Var);
        }
        if (o0Var instanceof h) {
            return ((h) o0Var).W0(list);
        }
        return h0.j(b1Var, o0Var.K0(), list, o0Var.L0(), (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null);
    }

    public static /* synthetic */ g0 e(g0 g0Var, List<j1> list, g gVar, List<j1> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = g0Var.I0();
        }
        if ((i10 & 2) != 0) {
            gVar = g0Var.getAnnotations();
        }
        if ((i10 & 4) != 0) {
            list2 = list;
        }
        return c(g0Var, list, gVar, list2);
    }

    public static /* synthetic */ o0 f(o0 o0Var, List<j1> list, b1 b1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = o0Var.I0();
        }
        if ((i10 & 2) != 0) {
            b1Var = o0Var.J0();
        }
        return d(o0Var, list, b1Var);
    }
}
