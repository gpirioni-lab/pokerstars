package cm;

import am.g;
import am.k;
import em.a0;
import em.c0;
import em.f;
import em.i;
import em.j;
import em.v;
import em.x;
import em.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.h1;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.j0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import pl.h;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g f41474a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final k f41475b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f41476c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final i1 f41477d;

    static final class a extends t implements Function0<g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41478l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ f1 f41479m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ a f41480n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ kotlin.reflect.jvm.internal.impl.types.f1 f41481o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ j f41482p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar, f1 f1Var, a aVar, kotlin.reflect.jvm.internal.impl.types.f1 f1Var2, j jVar) {
            super(0);
            this.f41478l = dVar;
            this.f41479m = f1Var;
            this.f41480n = aVar;
            this.f41481o = f1Var2;
            this.f41482p = jVar;
        }

        @NotNull
        public final g0 invoke() {
            i1 a10 = this.f41478l.f41477d;
            f1 f1Var = this.f41479m;
            a aVar = this.f41480n;
            h n10 = this.f41481o.n();
            return a10.c(f1Var, aVar.k(n10 != null ? n10.n() : null).j(this.f41482p.s()));
        }
    }

    public d(@NotNull g gVar, @NotNull k kVar) {
        this.f41474a = gVar;
        this.f41475b = kVar;
        f fVar = new f();
        this.f41476c = fVar;
        this.f41477d = new i1(fVar, (h1) null, 2, (DefaultConstructorMarker) null);
    }

    private final boolean b(j jVar, e eVar) {
        f1 f1Var;
        v1 k10;
        if (!a0.a((x) z.v0(jVar.y())) || (f1Var = (f1) z.v0(ol.d.f44310a.b(eVar).i().getParameters())) == null || (k10 = f1Var.k()) == null || k10 == v1.OUT_VARIANCE) {
            return false;
        }
        return true;
    }

    private final List<j1> c(j jVar, a aVar, kotlin.reflect.jvm.internal.impl.types.f1 f1Var) {
        boolean z10;
        if (jVar.s() || (jVar.y().isEmpty() && (!f1Var.getParameters().isEmpty()))) {
            z10 = true;
        } else {
            z10 = false;
        }
        List<f1> parameters = f1Var.getParameters();
        if (z10) {
            return d(jVar, parameters, f1Var, aVar);
        }
        if (parameters.size() != jVar.y().size()) {
            ArrayList arrayList = new ArrayList(s.u(parameters, 10));
            for (f1 name : parameters) {
                arrayList.add(new l1(kotlin.reflect.jvm.internal.impl.types.error.k.d(kotlin.reflect.jvm.internal.impl.types.error.j.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, name.getName().c())));
            }
            return z.T0(arrayList);
        }
        Iterable<IndexedValue> Z0 = z.Z0(jVar.y());
        ArrayList arrayList2 = new ArrayList(s.u(Z0, 10));
        for (IndexedValue indexedValue : Z0) {
            int a10 = indexedValue.a();
            parameters.size();
            arrayList2.add(p((x) indexedValue.b(), b.b(q1.COMMON, false, false, (f1) null, 7, (Object) null), parameters.get(a10)));
        }
        return z.T0(arrayList2);
    }

    private final List<j1> d(j jVar, List<? extends f1> list, kotlin.reflect.jvm.internal.impl.types.f1 f1Var, a aVar) {
        j1 j1Var;
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (f1 f1Var2 : list) {
            if (en.a.l(f1Var2, (kotlin.reflect.jvm.internal.impl.types.f1) null, aVar.c())) {
                j1Var = r1.t(f1Var2, aVar);
            } else {
                j1Var = this.f41476c.a(f1Var2, aVar.j(jVar.s()), this.f41477d, new j0(this.f41474a.e(), new a(this, f1Var2, aVar, f1Var, jVar)));
            }
            arrayList.add(j1Var);
        }
        return arrayList;
    }

    private final o0 e(j jVar, a aVar, o0 o0Var) {
        b1 b1Var;
        if (o0Var == null || (b1Var = o0Var.J0()) == null) {
            b1Var = c1.b(new am.d(this.f41474a, jVar, false, 4, (DefaultConstructorMarker) null));
        }
        b1 b1Var2 = b1Var;
        kotlin.reflect.jvm.internal.impl.types.f1 f10 = f(jVar, aVar);
        kotlin.reflect.jvm.internal.impl.types.f1 f1Var = null;
        if (f10 == null) {
            return null;
        }
        boolean i10 = i(aVar);
        if (o0Var != null) {
            f1Var = o0Var.K0();
        }
        if (!Intrinsics.a(f1Var, f10) || jVar.s() || !i10) {
            return h0.j(b1Var2, f10, c(jVar, aVar, f10), i10, (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null);
        }
        return o0Var.R0(true);
    }

    private final kotlin.reflect.jvm.internal.impl.types.f1 f(j jVar, a aVar) {
        kotlin.reflect.jvm.internal.impl.types.f1 i10;
        i c10 = jVar.c();
        if (c10 == null) {
            return g(jVar);
        }
        if (c10 instanceof em.g) {
            em.g gVar = (em.g) c10;
            c f10 = gVar.f();
            if (f10 != null) {
                e j10 = j(jVar, aVar, f10);
                if (j10 == null) {
                    j10 = this.f41474a.a().n().a(gVar);
                }
                if (j10 == null || (i10 = j10.i()) == null) {
                    return g(jVar);
                }
                return i10;
            }
            throw new AssertionError("Class type should have a FQ name: " + c10);
        } else if (c10 instanceof y) {
            f1 a10 = this.f41475b.a((y) c10);
            if (a10 != null) {
                return a10.i();
            }
            return null;
        } else {
            throw new IllegalStateException("Unknown classifier kind: " + c10);
        }
    }

    private final kotlin.reflect.jvm.internal.impl.types.f1 g(j jVar) {
        return this.f41474a.a().b().d().q().d(b.m(new c(jVar.G())), q.e(0)).i();
    }

    private final boolean h(v1 v1Var, f1 f1Var) {
        if (f1Var.k() == v1.INVARIANT || v1Var == f1Var.k()) {
            return false;
        }
        return true;
    }

    private final boolean i(a aVar) {
        if (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.h() || aVar.b() == q1.SUPERTYPE) {
            return false;
        }
        return true;
    }

    private final e j(j jVar, a aVar, c cVar) {
        if (aVar.h() && Intrinsics.a(cVar, e.f41483a)) {
            return this.f41474a.a().p().c();
        }
        ol.d dVar = ol.d.f44310a;
        e f10 = ol.d.f(dVar, cVar, this.f41474a.d().l(), (Integer) null, 4, (Object) null);
        if (f10 == null) {
            return null;
        }
        if (!dVar.d(f10) || (aVar.g() != c.FLEXIBLE_LOWER_BOUND && aVar.b() != q1.SUPERTYPE && !b(jVar, f10))) {
            return f10;
        }
        return dVar.b(f10);
    }

    public static /* synthetic */ g0 l(d dVar, f fVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return dVar.k(fVar, aVar, z10);
    }

    private final g0 m(j jVar, a aVar) {
        boolean z10;
        if (aVar.h() || aVar.b() == q1.SUPERTYPE) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean s10 = jVar.s();
        if (s10 || z10) {
            o0 e10 = e(jVar, aVar.l(c.FLEXIBLE_LOWER_BOUND), (o0) null);
            if (e10 == null) {
                return n(jVar);
            }
            o0 e11 = e(jVar, aVar.l(c.FLEXIBLE_UPPER_BOUND), e10);
            if (e11 == null) {
                return n(jVar);
            }
            if (s10) {
                return new h(e10, e11);
            }
            return h0.d(e10, e11);
        }
        o0 e12 = e(jVar, aVar, (o0) null);
        if (e12 != null) {
            return e12;
        }
        return n(jVar);
    }

    private static final kotlin.reflect.jvm.internal.impl.types.error.h n(j jVar) {
        return kotlin.reflect.jvm.internal.impl.types.error.k.d(kotlin.reflect.jvm.internal.impl.types.error.j.UNRESOLVED_JAVA_CLASS, jVar.D());
    }

    private final j1 p(x xVar, a aVar, f1 f1Var) {
        v1 v1Var;
        if (!(xVar instanceof c0)) {
            return new l1(v1.INVARIANT, o(xVar, aVar));
        }
        c0 c0Var = (c0) xVar;
        x w10 = c0Var.w();
        if (c0Var.K()) {
            v1Var = v1.OUT_VARIANCE;
        } else {
            v1Var = v1.IN_VARIANCE;
        }
        if (w10 == null || h(v1Var, f1Var)) {
            return r1.t(f1Var, aVar);
        }
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.c a10 = xl.j0.a(this.f41474a, c0Var);
        g0 o10 = o(w10, b.b(q1.COMMON, false, false, (f1) null, 7, (Object) null));
        if (a10 != null) {
            o10 = en.a.x(o10, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.a(z.B0(o10.getAnnotations(), a10)));
        }
        return en.a.f(o10, v1Var, f1Var);
    }

    @NotNull
    public final g0 k(@NotNull f fVar, @NotNull a aVar, boolean z10) {
        v vVar;
        v1 v1Var;
        x n10 = fVar.n();
        ml.i iVar = null;
        if (n10 instanceof v) {
            vVar = (v) n10;
        } else {
            vVar = null;
        }
        if (vVar != null) {
            iVar = vVar.getType();
        }
        am.d dVar = new am.d(this.f41474a, fVar, true);
        if (iVar != null) {
            o0 O = this.f41474a.d().l().O(iVar);
            o0 o0Var = (o0) en.a.x(O, new kotlin.reflect.jvm.internal.impl.descriptors.annotations.k(O.getAnnotations(), dVar));
            if (aVar.h()) {
                return o0Var;
            }
            return h0.d(o0Var, o0Var.R0(true));
        }
        g0 o10 = o(n10, b.b(q1.COMMON, aVar.h(), false, (f1) null, 6, (Object) null));
        if (!aVar.h()) {
            return h0.d(this.f41474a.d().l().m(v1.INVARIANT, o10, dVar), this.f41474a.d().l().m(v1.OUT_VARIANCE, o10, dVar).R0(true));
        }
        if (z10) {
            v1Var = v1.OUT_VARIANCE;
        } else {
            v1Var = v1.INVARIANT;
        }
        return this.f41474a.d().l().m(v1Var, o10, dVar);
    }

    @NotNull
    public final g0 o(x xVar, @NotNull a aVar) {
        g0 o10;
        if (xVar instanceof v) {
            ml.i type = ((v) xVar).getType();
            if (type != null) {
                return this.f41474a.d().l().R(type);
            }
            return this.f41474a.d().l().Z();
        } else if (xVar instanceof j) {
            return m((j) xVar, aVar);
        } else {
            if (xVar instanceof f) {
                return l(this, (f) xVar, aVar, false, 4, (Object) null);
            } else if (xVar instanceof c0) {
                x w10 = ((c0) xVar).w();
                if (w10 == null || (o10 = o(w10, aVar)) == null) {
                    return this.f41474a.d().l().y();
                }
                return o10;
            } else if (xVar == null) {
                return this.f41474a.d().l().y();
            } else {
                throw new UnsupportedOperationException("Unsupported type: " + xVar);
            }
        }
    }
}
