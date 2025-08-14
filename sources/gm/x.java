package gm;

import gm.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.b;
import pl.e;
import pl.j1;
import pl.l;
import pl.m;
import pl.x0;
import pl.y;
import pl.z0;
import tm.c;
import um.d;
import xl.f;
import xl.h0;

public final class x {
    private static final void a(StringBuilder sb2, g0 g0Var) {
        sb2.append(g(g0Var));
    }

    @NotNull
    public static final String b(@NotNull y yVar, boolean z10, boolean z11) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (yVar instanceof l) {
                str = "<init>";
            } else {
                str = yVar.getName().c();
            }
            sb2.append(str);
        }
        sb2.append("(");
        x0 L = yVar.L();
        if (L != null) {
            a(sb2, L.getType());
        }
        for (j1 type : yVar.h()) {
            a(sb2, type.getType());
        }
        sb2.append(")");
        if (z10) {
            if (f.c(yVar)) {
                sb2.append("V");
            } else {
                a(sb2, yVar.getReturnType());
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String c(y yVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return b(yVar, z10, z11);
    }

    public static final String d(@NotNull a aVar) {
        e eVar;
        z0 z0Var;
        z zVar = z.f41716a;
        if (pm.e.E(aVar)) {
            return null;
        }
        m b10 = aVar.b();
        if (b10 instanceof e) {
            eVar = (e) b10;
        } else {
            eVar = null;
        }
        if (eVar == null || eVar.getName().n()) {
            return null;
        }
        a a10 = aVar.a();
        if (a10 instanceof z0) {
            z0Var = (z0) a10;
        } else {
            z0Var = null;
        }
        if (z0Var == null) {
            return null;
        }
        return w.a(zVar, eVar, c(z0Var, false, false, 3, (Object) null));
    }

    public static final boolean e(@NotNull a aVar) {
        n.d dVar;
        y k10;
        if (!(aVar instanceof y)) {
            return false;
        }
        y yVar = (y) aVar;
        if (!Intrinsics.a(yVar.getName().c(), "remove") || yVar.h().size() != 1 || h0.h((b) aVar)) {
            return false;
        }
        n g10 = g(((j1) z.H0(yVar.a().h())).getType());
        um.e eVar = null;
        if (g10 instanceof n.d) {
            dVar = (n.d) g10;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            eVar = dVar.i();
        }
        if (eVar != um.e.INT || (k10 = f.k(yVar)) == null) {
            return false;
        }
        n g11 = g(((j1) z.H0(k10.a().h())).getType());
        if (!Intrinsics.a(c.m(k10.b()), k.a.f43932d0.j()) || !(g11 instanceof n.c) || !Intrinsics.a(((n.c) g11).i(), "java/lang/Object")) {
            return false;
        }
        return true;
    }

    @NotNull
    public static final String f(@NotNull e eVar) {
        nm.b n10 = ol.c.f44290a.n(c.l(eVar).j());
        if (n10 != null) {
            return d.b(n10).f();
        }
        return f.b(eVar, (a0) null, 2, (Object) null);
    }

    @NotNull
    public static final n g(@NotNull g0 g0Var) {
        return (n) f.e(g0Var, p.f41703a, c0.f41628o, b0.f41623a, (l) null, (cl.n) null, 32, (Object) null);
    }
}
