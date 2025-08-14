package kl;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.x;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.e;
import pl.j1;
import pl.k1;
import pl.l;
import pl.m;
import pl.u0;
import pl.x0;
import pm.g;
import tm.c;

public final class i {
    public static final Object a(Object obj, @NotNull b bVar) {
        g0 e10;
        Class<?> h10;
        Method f10;
        if (((bVar instanceof u0) && g.e((k1) bVar)) || (e10 = e(bVar)) == null || (h10 = h(e10)) == null || (f10 = f(h10, bVar)) == null) {
            return obj;
        }
        return f10.invoke(obj, new Object[0]);
    }

    @NotNull
    public static final <M extends Member> e<M> b(@NotNull e<? extends M> eVar, @NotNull b bVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13 = true;
        if (!g.a(bVar)) {
            List<j1> h10 = bVar.h();
            if (!(h10 instanceof Collection) || !h10.isEmpty()) {
                Iterator<T> it = h10.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (g.c(((j1) it.next()).getType())) {
                            z11 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            z11 = false;
            if (!z11) {
                g0 returnType = bVar.getReturnType();
                if (returnType == null || !g.c(returnType)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (!z12 && ((eVar instanceof d) || !g(bVar))) {
                    z13 = false;
                }
            }
        }
        if (z13) {
            return new h(bVar, eVar, z10);
        }
        return eVar;
    }

    public static /* synthetic */ e c(e eVar, b bVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return b(eVar, bVar, z10);
    }

    @NotNull
    public static final Method d(@NotNull Class<?> cls, @NotNull b bVar) {
        try {
            return cls.getDeclaredMethod("box-impl", new Class[]{f(cls, bVar).getReturnType()});
        } catch (NoSuchMethodException unused) {
            throw new x("No box method found in inline class: " + cls + " (calling " + bVar + ')');
        }
    }

    private static final g0 e(b bVar) {
        e eVar;
        x0 L = bVar.L();
        x0 I = bVar.I();
        if (L != null) {
            return L.getType();
        }
        if (I == null) {
            return null;
        }
        if (bVar instanceof l) {
            return I.getType();
        }
        m b10 = bVar.b();
        if (b10 instanceof e) {
            eVar = (e) b10;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            return eVar.n();
        }
        return null;
    }

    @NotNull
    public static final Method f(@NotNull Class<?> cls, @NotNull b bVar) {
        try {
            return cls.getDeclaredMethod("unbox-impl", new Class[0]);
        } catch (NoSuchMethodException unused) {
            throw new x("No unbox method found in inline class: " + cls + " (calling " + bVar + ')');
        }
    }

    private static final boolean g(b bVar) {
        g0 e10 = e(bVar);
        return e10 != null && g.c(e10);
    }

    public static final Class<?> h(@NotNull g0 g0Var) {
        Class<?> i10 = i(g0Var.K0().n());
        if (i10 == null) {
            return null;
        }
        if (!r1.l(g0Var)) {
            return i10;
        }
        g0 g10 = g.g(g0Var);
        if (g10 != null && !r1.l(g10) && !h.s0(g10)) {
            return i10;
        }
        return null;
    }

    public static final Class<?> i(m mVar) {
        if (!(mVar instanceof e) || !g.b(mVar)) {
            return null;
        }
        e eVar = (e) mVar;
        Class<?> p10 = kotlin.reflect.jvm.internal.g0.p(eVar);
        if (p10 != null) {
            return p10;
        }
        throw new x("Class object for the class " + eVar.getName() + " cannot be found (classId=" + c.k((pl.h) mVar) + ')');
    }
}
