package en;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.p;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.t1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import kotlin.reflect.jvm.internal.impl.types.v0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.e1;
import pl.f;
import pl.f1;
import pl.h;
import pl.i;
import sk.r;

public final class a {

    /* renamed from: en.a$a  reason: collision with other inner class name */
    static final class C0743a extends t implements Function1<u1, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0743a f41502l = new C0743a();

        C0743a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull u1 u1Var) {
            h n10 = u1Var.K0().n();
            return Boolean.valueOf(n10 != null ? a.s(n10) : false);
        }
    }

    static final class b extends t implements Function1<u1, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f41503l = new b();

        b() {
            super(1);
        }

        /* renamed from: a */
        public final Boolean invoke(u1 u1Var) {
            return Boolean.valueOf(r1.m(u1Var));
        }
    }

    static final class c extends t implements Function1<u1, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f41504l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull u1 u1Var) {
            h n10 = u1Var.K0().n();
            boolean z10 = false;
            if (n10 != null && ((n10 instanceof e1) || (n10 instanceof f1))) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    @NotNull
    public static final j1 a(@NotNull g0 g0Var) {
        return new l1(g0Var);
    }

    public static final boolean b(@NotNull g0 g0Var, @NotNull Function1<? super u1, Boolean> function1) {
        return r1.c(g0Var, function1);
    }

    private static final boolean c(g0 g0Var, kotlin.reflect.jvm.internal.impl.types.f1 f1Var, Set<? extends f1> set) {
        i iVar;
        List<f1> list;
        f1 f1Var2;
        boolean z10;
        boolean z11;
        if (Intrinsics.a(g0Var.K0(), f1Var)) {
            return true;
        }
        h n10 = g0Var.K0().n();
        if (n10 instanceof i) {
            iVar = (i) n10;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            list = iVar.o();
        } else {
            list = null;
        }
        Iterable<IndexedValue> Z0 = z.Z0(g0Var.I0());
        if (!(Z0 instanceof Collection) || !((Collection) Z0).isEmpty()) {
            for (IndexedValue indexedValue : Z0) {
                int a10 = indexedValue.a();
                j1 j1Var = (j1) indexedValue.b();
                if (list != null) {
                    f1Var2 = (f1) z.k0(list, a10);
                } else {
                    f1Var2 = null;
                }
                if (f1Var2 == null || set == null || !set.contains(f1Var2)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 || j1Var.a()) {
                    z11 = false;
                    continue;
                } else {
                    z11 = c(j1Var.getType(), f1Var, set);
                    continue;
                }
                if (z11) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean d(@NotNull g0 g0Var) {
        return b(g0Var, C0743a.f41502l);
    }

    public static final boolean e(@NotNull g0 g0Var) {
        return r1.c(g0Var, b.f41503l);
    }

    @NotNull
    public static final j1 f(@NotNull g0 g0Var, @NotNull v1 v1Var, f1 f1Var) {
        if ((f1Var != null ? f1Var.k() : null) == v1Var) {
            v1Var = v1.INVARIANT;
        }
        return new l1(v1Var, g0Var);
    }

    @NotNull
    public static final Set<f1> g(@NotNull g0 g0Var, Set<? extends f1> set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        h(g0Var, g0Var, linkedHashSet, set);
        return linkedHashSet;
    }

    private static final void h(g0 g0Var, g0 g0Var2, Set<f1> set, Set<? extends f1> set2) {
        i iVar;
        List<f1> list;
        f1 f1Var;
        boolean z10;
        h n10 = g0Var.K0().n();
        if (!(n10 instanceof f1)) {
            h n11 = g0Var.K0().n();
            if (n11 instanceof i) {
                iVar = (i) n11;
            } else {
                iVar = null;
            }
            if (iVar != null) {
                list = iVar.o();
            } else {
                list = null;
            }
            int i10 = 0;
            for (j1 next : g0Var.I0()) {
                int i11 = i10 + 1;
                if (list != null) {
                    f1Var = (f1) z.k0(list, i10);
                } else {
                    f1Var = null;
                }
                if (f1Var == null || set2 == null || !set2.contains(f1Var)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10 && !next.a() && !z.X(set, next.getType().K0().n()) && !Intrinsics.a(next.getType().K0(), g0Var2.K0())) {
                    h(next.getType(), g0Var2, set, set2);
                }
                i10 = i11;
            }
        } else if (!Intrinsics.a(g0Var.K0(), g0Var2.K0())) {
            set.add(n10);
        } else {
            for (g0 h10 : ((f1) n10).getUpperBounds()) {
                h(h10, g0Var2, set, set2);
            }
        }
    }

    @NotNull
    public static final ml.h i(@NotNull g0 g0Var) {
        return g0Var.K0().l();
    }

    @NotNull
    public static final g0 j(@NotNull f1 f1Var) {
        T t10;
        f1Var.getUpperBounds().isEmpty();
        Iterator<T> it = f1Var.getUpperBounds().iterator();
        while (true) {
            t10 = null;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            T n10 = ((g0) next).K0().n();
            if (n10 instanceof e) {
                t10 = (e) n10;
            }
            boolean z10 = false;
            if (!(t10 == null || t10.getKind() == f.INTERFACE || t10.getKind() == f.ANNOTATION_CLASS)) {
                z10 = true;
                continue;
            }
            if (z10) {
                t10 = next;
                break;
            }
        }
        g0 g0Var = (g0) t10;
        if (g0Var == null) {
            return (g0) z.h0(f1Var.getUpperBounds());
        }
        return g0Var;
    }

    public static final boolean k(@NotNull f1 f1Var) {
        return m(f1Var, (kotlin.reflect.jvm.internal.impl.types.f1) null, (Set) null, 6, (Object) null);
    }

    public static final boolean l(@NotNull f1 f1Var, kotlin.reflect.jvm.internal.impl.types.f1 f1Var2, Set<? extends f1> set) {
        boolean z10;
        List<g0> upperBounds = f1Var.getUpperBounds();
        if (!(upperBounds instanceof Collection) || !upperBounds.isEmpty()) {
            for (g0 g0Var : upperBounds) {
                if (!c(g0Var, f1Var.n().K0(), set) || (f1Var2 != null && !Intrinsics.a(g0Var.K0(), f1Var2))) {
                    z10 = false;
                    continue;
                } else {
                    z10 = true;
                    continue;
                }
                if (z10) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ boolean m(f1 f1Var, kotlin.reflect.jvm.internal.impl.types.f1 f1Var2, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f1Var2 = null;
        }
        if ((i10 & 4) != 0) {
            set = null;
        }
        return l(f1Var, f1Var2, set);
    }

    public static final boolean n(@NotNull g0 g0Var) {
        return ml.h.f0(g0Var);
    }

    public static final boolean o(@NotNull g0 g0Var) {
        return ml.h.n0(g0Var);
    }

    public static final boolean p(@NotNull g0 g0Var) {
        boolean z10;
        if (!(g0Var instanceof kotlin.reflect.jvm.internal.impl.types.e)) {
            if (!(g0Var instanceof p) || !(((p) g0Var).W0() instanceof kotlin.reflect.jvm.internal.impl.types.e)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean q(@NotNull g0 g0Var) {
        boolean z10;
        if (!(g0Var instanceof v0)) {
            if (!(g0Var instanceof p) || !(((p) g0Var).W0() instanceof v0)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean r(@NotNull g0 g0Var, @NotNull g0 g0Var2) {
        return kotlin.reflect.jvm.internal.impl.types.checker.e.f42952a.d(g0Var, g0Var2);
    }

    public static final boolean s(@NotNull h hVar) {
        return (hVar instanceof f1) && (((f1) hVar).b() instanceof e1);
    }

    public static final boolean t(@NotNull g0 g0Var) {
        return r1.m(g0Var);
    }

    public static final boolean u(@NotNull g0 g0Var) {
        return (g0Var instanceof kotlin.reflect.jvm.internal.impl.types.error.h) && ((kotlin.reflect.jvm.internal.impl.types.error.h) g0Var).U0().isUnresolved();
    }

    @NotNull
    public static final g0 v(@NotNull g0 g0Var) {
        return r1.n(g0Var);
    }

    @NotNull
    public static final g0 w(@NotNull g0 g0Var) {
        return r1.o(g0Var);
    }

    @NotNull
    public static final g0 x(@NotNull g0 g0Var, @NotNull g gVar) {
        if (!g0Var.getAnnotations().isEmpty() || !gVar.isEmpty()) {
            return g0Var.N0().Q0(c1.a(g0Var.J0(), gVar));
        }
        return g0Var;
    }

    @NotNull
    public static final g0 y(@NotNull g0 g0Var) {
        o0 o0Var;
        u1 N0 = g0Var.N0();
        if (N0 instanceof a0) {
            a0 a0Var = (a0) N0;
            o0 S0 = a0Var.S0();
            if (!S0.K0().getParameters().isEmpty() && S0.K0().n() != null) {
                List<f1> parameters = S0.K0().getParameters();
                ArrayList arrayList = new ArrayList(s.u(parameters, 10));
                for (f1 starProjectionImpl : parameters) {
                    arrayList.add(new StarProjectionImpl(starProjectionImpl));
                }
                S0 = n1.f(S0, arrayList, (b1) null, 2, (Object) null);
            }
            o0 T0 = a0Var.T0();
            if (!T0.K0().getParameters().isEmpty() && T0.K0().n() != null) {
                List<f1> parameters2 = T0.K0().getParameters();
                ArrayList arrayList2 = new ArrayList(s.u(parameters2, 10));
                for (f1 starProjectionImpl2 : parameters2) {
                    arrayList2.add(new StarProjectionImpl(starProjectionImpl2));
                }
                T0 = n1.f(T0, arrayList2, (b1) null, 2, (Object) null);
            }
            o0Var = h0.d(S0, T0);
        } else if (N0 instanceof o0) {
            o0 o0Var2 = (o0) N0;
            boolean isEmpty = o0Var2.K0().getParameters().isEmpty();
            o0Var = o0Var2;
            if (!isEmpty) {
                h n10 = o0Var2.K0().n();
                o0Var = o0Var2;
                if (n10 != null) {
                    List<f1> parameters3 = o0Var2.K0().getParameters();
                    ArrayList arrayList3 = new ArrayList(s.u(parameters3, 10));
                    for (f1 starProjectionImpl3 : parameters3) {
                        arrayList3.add(new StarProjectionImpl(starProjectionImpl3));
                    }
                    o0Var = n1.f(o0Var2, arrayList3, (b1) null, 2, (Object) null);
                }
            }
        } else {
            throw new r();
        }
        return t1.b(o0Var, N0);
    }

    public static final boolean z(@NotNull g0 g0Var) {
        return b(g0Var, c.f41504l);
    }
}
