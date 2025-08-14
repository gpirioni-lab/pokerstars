package ml;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import en.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.j;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import ml.k;
import nl.b;
import nm.d;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h;
import rm.m;
import rm.v;
import sk.y;

public final class g {
    public static final int a(@NotNull g0 g0Var) {
        c a10 = g0Var.getAnnotations().a(k.a.D);
        if (a10 == null) {
            return 0;
        }
        return ((Number) ((m) ((rm.g) n0.j(a10.a(), k.f43910l))).b()).intValue();
    }

    @NotNull
    public static final o0 b(@NotNull h hVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, g0 g0Var, @NotNull List<? extends g0> list, @NotNull List<? extends g0> list2, List<f> list3, @NotNull g0 g0Var2, boolean z10) {
        int i10;
        List<j1> g10 = g(g0Var, list, list2, list3, g0Var2, hVar);
        int size = list2.size() + list.size();
        if (g0Var == null) {
            i10 = 0;
        } else {
            i10 = 1;
        }
        e f10 = f(hVar, size + i10, z10);
        if (g0Var != null) {
            gVar = t(gVar, hVar);
        }
        if (!list.isEmpty()) {
            gVar = s(gVar, hVar, list.size());
        }
        return h0.g(c1.b(gVar), f10, g10);
    }

    public static /* synthetic */ o0 c(h hVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, g0 g0Var, List list, List list2, List list3, g0 g0Var2, boolean z10, int i10, Object obj) {
        return b(hVar, gVar, g0Var, list, list2, list3, g0Var2, (i10 & 128) != 0 ? false : z10);
    }

    public static final f d(@NotNull g0 g0Var) {
        v vVar;
        String str;
        c a10 = g0Var.getAnnotations().a(k.a.E);
        if (a10 == null) {
            return null;
        }
        Object I0 = z.I0(a10.a().values());
        if (I0 instanceof v) {
            vVar = (v) I0;
        } else {
            vVar = null;
        }
        if (!(vVar == null || (str = (String) vVar.b()) == null)) {
            if (!f.o(str)) {
                str = null;
            }
            if (str != null) {
                return f.m(str);
            }
        }
        return null;
    }

    @NotNull
    public static final List<g0> e(@NotNull g0 g0Var) {
        o(g0Var);
        int a10 = a(g0Var);
        if (a10 == 0) {
            return r.j();
        }
        List<j1> subList = g0Var.I0().subList(0, a10);
        ArrayList arrayList = new ArrayList(s.u(subList, 10));
        for (j1 type : subList) {
            arrayList.add(type.getType());
        }
        return arrayList;
    }

    @NotNull
    public static final e f(@NotNull h hVar, int i10, boolean z10) {
        return z10 ? hVar.X(i10) : hVar.C(i10);
    }

    @NotNull
    public static final List<j1> g(g0 g0Var, @NotNull List<? extends g0> list, @NotNull List<? extends g0> list2, List<f> list3, @NotNull g0 g0Var2, @NotNull h hVar) {
        int i10;
        j1 j1Var;
        f fVar;
        int size = list2.size() + list.size();
        int i11 = 0;
        if (g0Var != null) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        ArrayList arrayList = new ArrayList(size + i10 + 1);
        ArrayList arrayList2 = new ArrayList(s.u(list, 10));
        for (g0 a10 : list) {
            arrayList2.add(a.a(a10));
        }
        arrayList.addAll(arrayList2);
        if (g0Var != null) {
            j1Var = a.a(g0Var);
        } else {
            j1Var = null;
        }
        jn.a.a(arrayList, j1Var);
        for (T next : list2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            g0 g0Var3 = (g0) next;
            if (list3 == null || (fVar = list3.get(i11)) == null || fVar.n()) {
                fVar = null;
            }
            if (fVar != null) {
                g0Var3 = a.x(g0Var3, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.a(z.B0(g0Var3.getAnnotations(), new j(hVar, k.a.E, m0.f(y.a(f.m(AppMeasurementSdk.ConditionalUserProperty.NAME), new v(fVar.c())))))));
            }
            arrayList.add(a.a(g0Var3));
            i11 = i12;
        }
        arrayList.add(a.a(g0Var2));
        return arrayList;
    }

    private static final b h(d dVar) {
        if (!dVar.f() || dVar.e()) {
            return null;
        }
        return b.Companion.b(dVar.i().c(), dVar.l().e());
    }

    public static final b i(@NotNull pl.m mVar) {
        if ((mVar instanceof e) && h.B0(mVar)) {
            return h(tm.c.m(mVar));
        }
        return null;
    }

    public static final g0 j(@NotNull g0 g0Var) {
        o(g0Var);
        if (!r(g0Var)) {
            return null;
        }
        return g0Var.I0().get(a(g0Var)).getType();
    }

    @NotNull
    public static final g0 k(@NotNull g0 g0Var) {
        o(g0Var);
        return ((j1) z.t0(g0Var.I0())).getType();
    }

    @NotNull
    public static final List<j1> l(@NotNull g0 g0Var) {
        o(g0Var);
        List<j1> I0 = g0Var.I0();
        return I0.subList(a(g0Var) + (m(g0Var) ? 1 : 0), I0.size() - 1);
    }

    public static final boolean m(@NotNull g0 g0Var) {
        return o(g0Var) && r(g0Var);
    }

    public static final boolean n(@NotNull pl.m mVar) {
        b i10 = i(mVar);
        if (i10 == b.Function || i10 == b.SuspendFunction) {
            return true;
        }
        return false;
    }

    public static final boolean o(@NotNull g0 g0Var) {
        h n10 = g0Var.K0().n();
        return n10 != null && n(n10);
    }

    public static final boolean p(@NotNull g0 g0Var) {
        h n10 = g0Var.K0().n();
        return (n10 != null ? i(n10) : null) == b.Function;
    }

    public static final boolean q(@NotNull g0 g0Var) {
        h n10 = g0Var.K0().n();
        return (n10 != null ? i(n10) : null) == b.SuspendFunction;
    }

    private static final boolean r(g0 g0Var) {
        return g0Var.getAnnotations().a(k.a.C) != null;
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g s(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull h hVar, int i10) {
        nm.c cVar = k.a.D;
        if (gVar.p(cVar)) {
            return gVar;
        }
        return kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.a(z.B0(gVar, new j(hVar, cVar, m0.f(y.a(k.f43910l, new m(i10))))));
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g t(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull h hVar) {
        nm.c cVar = k.a.C;
        if (gVar.p(cVar)) {
            return gVar;
        }
        return kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.a(z.B0(gVar, new j(hVar, cVar, n0.i())));
    }
}
