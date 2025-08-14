package fn;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.g1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.t1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.h;
import org.jetbrains.annotations.NotNull;
import qm.d;
import sk.r;

public final class b {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41595a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.jvm.internal.impl.types.v1[] r0 = kotlin.reflect.jvm.internal.impl.types.v1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.IN_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.OUT_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f41595a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: fn.b.a.<clinit>():void");
        }
    }

    /* renamed from: fn.b$b  reason: collision with other inner class name */
    static final class C0747b extends t implements Function1<u1, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0747b f41596l = new C0747b();

        C0747b() {
            super(1);
        }

        /* renamed from: a */
        public final Boolean invoke(u1 u1Var) {
            return Boolean.valueOf(d.d(u1Var));
        }
    }

    public static final class c extends g1 {
        c() {
        }

        public j1 k(@NotNull f1 f1Var) {
            qm.b bVar;
            if (f1Var instanceof qm.b) {
                bVar = (qm.b) f1Var;
            } else {
                bVar = null;
            }
            if (bVar == null) {
                return null;
            }
            if (bVar.getProjection().a()) {
                return new l1(v1.OUT_VARIANCE, bVar.getProjection().getType());
            }
            return bVar.getProjection();
        }
    }

    @NotNull
    public static final a<g0> a(@NotNull g0 g0Var) {
        Object obj;
        if (d0.b(g0Var)) {
            a<g0> a10 = a(d0.c(g0Var));
            a<g0> a11 = a(d0.d(g0Var));
            return new a<>(t1.b(h0.d(d0.c(a10.c()), d0.d(a11.c())), g0Var), t1.b(h0.d(d0.c(a10.d()), d0.d(a11.d())), g0Var));
        }
        f1 K0 = g0Var.K0();
        if (d.d(g0Var)) {
            j1 projection = ((qm.b) K0).getProjection();
            g0 b10 = b(projection.getType(), g0Var);
            int i10 = a.f41595a[projection.b().ordinal()];
            if (i10 == 2) {
                return new a<>(b10, en.a.i(g0Var).I());
            }
            if (i10 == 3) {
                return new a<>(b(en.a.i(g0Var).H(), g0Var), b10);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
        } else if (g0Var.I0().isEmpty() || g0Var.I0().size() != K0.getParameters().size()) {
            return new a<>(g0Var, g0Var);
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Pair pair : z.a1(g0Var.I0(), K0.getParameters())) {
                j1 j1Var = (j1) pair.a();
                c g10 = g(j1Var, (pl.f1) pair.b());
                if (j1Var.a()) {
                    arrayList.add(g10);
                    arrayList2.add(g10);
                } else {
                    a<c> d10 = d(g10);
                    arrayList.add(d10.a());
                    arrayList2.add(d10.b());
                }
            }
            boolean z10 = true;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((c) it.next()).d()) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            z10 = false;
            if (z10) {
                obj = en.a.i(g0Var).H();
            } else {
                obj = e(g0Var, arrayList);
            }
            return new a<>(obj, e(g0Var, arrayList2));
        }
    }

    private static final g0 b(g0 g0Var, g0 g0Var2) {
        return r1.q(g0Var, g0Var2.L0());
    }

    public static final j1 c(j1 j1Var, boolean z10) {
        if (j1Var == null) {
            return null;
        }
        if (j1Var.a()) {
            return j1Var;
        }
        g0 type = j1Var.getType();
        if (!r1.c(type, C0747b.f41596l)) {
            return j1Var;
        }
        v1 b10 = j1Var.b();
        if (b10 == v1.OUT_VARIANCE) {
            return new l1(b10, a(type).d());
        }
        if (z10) {
            return new l1(b10, a(type).c());
        }
        return f(j1Var);
    }

    private static final a<c> d(c cVar) {
        a<g0> a10 = a(cVar.a());
        a<g0> a11 = a(cVar.b());
        return new a<>(new c(cVar.c(), a10.b(), a11.a()), new c(cVar.c(), a10.a(), a11.b()));
    }

    private static final g0 e(g0 g0Var, List<c> list) {
        g0Var.I0().size();
        list.size();
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (c h10 : list) {
            arrayList.add(h(h10));
        }
        return n1.e(g0Var, arrayList, (g) null, (List) null, 6, (Object) null);
    }

    private static final j1 f(j1 j1Var) {
        return o1.g(new c()).t(j1Var);
    }

    private static final c g(j1 j1Var, pl.f1 f1Var) {
        int i10 = a.f41595a[o1.c(f1Var.k(), j1Var).ordinal()];
        if (i10 == 1) {
            return new c(f1Var, j1Var.getType(), j1Var.getType());
        }
        if (i10 == 2) {
            return new c(f1Var, j1Var.getType(), tm.c.j(f1Var).I());
        }
        if (i10 == 3) {
            return new c(f1Var, tm.c.j(f1Var).H(), j1Var.getType());
        }
        throw new r();
    }

    private static final j1 h(c cVar) {
        v1 v1Var;
        cVar.d();
        if (Intrinsics.a(cVar.a(), cVar.b()) || cVar.c().k() == (v1Var = v1.IN_VARIANCE)) {
            return new l1(cVar.a());
        }
        if (h.n0(cVar.a()) && cVar.c().k() != v1Var) {
            return new l1(i(cVar, v1.OUT_VARIANCE), cVar.b());
        }
        if (h.p0(cVar.b())) {
            return new l1(i(cVar, v1Var), cVar.a());
        }
        return new l1(i(cVar, v1.OUT_VARIANCE), cVar.b());
    }

    private static final v1 i(c cVar, v1 v1Var) {
        return v1Var == cVar.c().k() ? v1.INVARIANT : v1Var;
    }
}
