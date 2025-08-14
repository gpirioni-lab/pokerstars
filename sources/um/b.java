package um;

import en.a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.d;
import pl.e;
import pl.f1;
import pl.h;
import pl.j1;
import pl.m;
import pl.t;
import pm.g;
import tm.c;

public final class b {
    private static final boolean a(e eVar) {
        return Intrinsics.a(c.l(eVar), k.f43916r);
    }

    public static final boolean b(@NotNull g0 g0Var) {
        h n10 = g0Var.K0().n();
        return n10 != null && c(n10);
    }

    public static final boolean c(@NotNull m mVar) {
        return g.b(mVar) && !a((e) mVar);
    }

    private static final boolean d(g0 g0Var) {
        f1 f1Var;
        h n10 = g0Var.K0().n();
        if (n10 instanceof f1) {
            f1Var = (f1) n10;
        } else {
            f1Var = null;
        }
        if (f1Var == null) {
            return false;
        }
        return e(a.j(f1Var));
    }

    private static final boolean e(g0 g0Var) {
        return b(g0Var) || d(g0Var);
    }

    public static final boolean f(@NotNull pl.b bVar) {
        d dVar;
        if (bVar instanceof d) {
            dVar = (d) bVar;
        } else {
            dVar = null;
        }
        if (dVar == null || t.g(dVar.getVisibility()) || g.b(dVar.b0()) || pm.e.G(dVar.b0())) {
            return false;
        }
        List<j1> h10 = dVar.h();
        if ((h10 instanceof Collection) && h10.isEmpty()) {
            return false;
        }
        for (j1 type : h10) {
            if (e(type.getType())) {
                return true;
            }
        }
        return false;
    }
}
