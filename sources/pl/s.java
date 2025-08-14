package pl;

import en.a;
import gn.q;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pm.g;
import wl.b;

public final class s {
    public static final h a(@NotNull m mVar) {
        m b10 = mVar.b();
        if (b10 == null || (mVar instanceof l0)) {
            return null;
        }
        if (!b(b10)) {
            return a(b10);
        }
        if (b10 instanceof h) {
            return (h) b10;
        }
        return null;
    }

    public static final boolean b(@NotNull m mVar) {
        return mVar.b() instanceof l0;
    }

    public static final boolean c(@NotNull y yVar) {
        e eVar;
        o0 n10;
        g0 y10;
        g0 returnType;
        m b10 = yVar.b();
        e eVar2 = null;
        if (b10 instanceof e) {
            eVar = (e) b10;
        } else {
            eVar = null;
        }
        if (eVar == null) {
            return false;
        }
        if (g.f(eVar)) {
            eVar2 = eVar;
        }
        if (eVar2 == null || (n10 = eVar2.n()) == null || (y10 = a.y(n10)) == null || (returnType = yVar.getReturnType()) == null || !Intrinsics.a(yVar.getName(), q.f41760e)) {
            return false;
        }
        if ((a.n(returnType) || a.o(returnType)) && yVar.h().size() == 1 && Intrinsics.a(a.y(yVar.h().get(0).getType()), y10) && yVar.v0().isEmpty() && yVar.L() == null) {
            return true;
        }
        return false;
    }

    public static final e d(@NotNull h0 h0Var, @NotNull c cVar, @NotNull b bVar) {
        e eVar;
        h hVar;
        h R;
        if (cVar.d()) {
            return null;
        }
        h e10 = h0Var.A(cVar.e()).m().e(cVar.g(), bVar);
        if (e10 instanceof e) {
            eVar = (e) e10;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            return eVar;
        }
        e d10 = d(h0Var, cVar.e(), bVar);
        if (d10 == null || (R = d10.R()) == null) {
            hVar = null;
        } else {
            hVar = R.e(cVar.g(), bVar);
        }
        if (hVar instanceof e) {
            return (e) hVar;
        }
        return null;
    }
}
