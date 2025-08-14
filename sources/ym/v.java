package ym;

import an.k;
import bn.j;
import im.i;
import im.n;
import im.r;
import im.u;
import im.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import km.b;
import km.h;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.b;
import pl.e0;
import pl.e1;
import pl.f1;
import pl.j1;
import pl.l;
import pl.l0;
import pl.m;
import pl.u0;
import pl.v0;
import pl.w0;
import pl.x0;
import pl.z0;
import rl.d0;
import rl.o;
import rm.g;
import ym.y;

public final class v {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m f47038a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f47039b;

    static final class a extends t implements Function0<List<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v f47040l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ q f47041m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ b f47042n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(v vVar, q qVar, b bVar) {
            super(0);
            this.f47040l = vVar;
            this.f47041m = qVar;
            this.f47042n = bVar;
        }

        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> invoke() {
            List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> list;
            v vVar = this.f47040l;
            y a10 = vVar.c(vVar.f47038a.e());
            if (a10 != null) {
                list = z.T0(this.f47040l.f47038a.c().d().j(a10, this.f47041m, this.f47042n));
            } else {
                list = null;
            }
            return list == null ? r.j() : list;
        }
    }

    static final class b extends t implements Function0<List<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v f47043l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ boolean f47044m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ n f47045n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(v vVar, boolean z10, n nVar) {
            super(0);
            this.f47043l = vVar;
            this.f47044m = z10;
            this.f47045n = nVar;
        }

        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> invoke() {
            List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> list;
            v vVar = this.f47043l;
            y a10 = vVar.c(vVar.f47038a.e());
            if (a10 != null) {
                boolean z10 = this.f47044m;
                v vVar2 = this.f47043l;
                n nVar = this.f47045n;
                list = z10 ? z.T0(vVar2.f47038a.c().d().i(a10, nVar)) : z.T0(vVar2.f47038a.c().d().h(a10, nVar));
            } else {
                list = null;
            }
            return list == null ? r.j() : list;
        }
    }

    static final class c extends t implements Function0<List<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v f47046l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ q f47047m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ b f47048n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(v vVar, q qVar, b bVar) {
            super(0);
            this.f47046l = vVar;
            this.f47047m = qVar;
            this.f47048n = bVar;
        }

        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> invoke() {
            List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> list;
            v vVar = this.f47046l;
            y a10 = vVar.c(vVar.f47038a.e());
            if (a10 != null) {
                list = this.f47046l.f47038a.c().d().g(a10, this.f47047m, this.f47048n);
            } else {
                list = null;
            }
            return list == null ? r.j() : list;
        }
    }

    static final class d extends t implements Function0<j<? extends g<?>>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v f47049l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ n f47050m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ an.j f47051n;

        static final class a extends t implements Function0<g<?>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ v f47052l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ n f47053m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ an.j f47054n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(v vVar, n nVar, an.j jVar) {
                super(0);
                this.f47052l = vVar;
                this.f47053m = nVar;
                this.f47054n = jVar;
            }

            /* renamed from: b */
            public final g<?> invoke() {
                v vVar = this.f47052l;
                return this.f47052l.f47038a.c().d().e(vVar.c(vVar.f47038a.e()), this.f47053m, this.f47054n.getReturnType());
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(v vVar, n nVar, an.j jVar) {
            super(0);
            this.f47049l = vVar;
            this.f47050m = nVar;
            this.f47051n = jVar;
        }

        /* renamed from: b */
        public final j<g<?>> invoke() {
            return this.f47049l.f47038a.h().e(new a(this.f47049l, this.f47050m, this.f47051n));
        }
    }

    static final class e extends t implements Function0<j<? extends g<?>>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v f47055l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ n f47056m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ an.j f47057n;

        static final class a extends t implements Function0<g<?>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ v f47058l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ n f47059m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ an.j f47060n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(v vVar, n nVar, an.j jVar) {
                super(0);
                this.f47058l = vVar;
                this.f47059m = nVar;
                this.f47060n = jVar;
            }

            /* renamed from: b */
            public final g<?> invoke() {
                v vVar = this.f47058l;
                return this.f47058l.f47038a.c().d().a(vVar.c(vVar.f47038a.e()), this.f47059m, this.f47060n.getReturnType());
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(v vVar, n nVar, an.j jVar) {
            super(0);
            this.f47055l = vVar;
            this.f47056m = nVar;
            this.f47057n = jVar;
        }

        /* renamed from: b */
        public final j<g<?>> invoke() {
            return this.f47055l.f47038a.h().e(new a(this.f47055l, this.f47056m, this.f47057n));
        }
    }

    static final class f extends t implements Function0<List<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ v f47061l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ y f47062m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ q f47063n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ b f47064o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ int f47065p;

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ u f47066q;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(v vVar, y yVar, q qVar, b bVar, int i10, u uVar) {
            super(0);
            this.f47061l = vVar;
            this.f47062m = yVar;
            this.f47063n = qVar;
            this.f47064o = bVar;
            this.f47065p = i10;
            this.f47066q = uVar;
        }

        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> invoke() {
            return z.T0(this.f47061l.f47038a.c().d().f(this.f47062m, this.f47063n, this.f47064o, this.f47065p, this.f47066q));
        }
    }

    public v(@NotNull m mVar) {
        this.f47038a = mVar;
        this.f47039b = new e(mVar.c().p(), mVar.c().q());
    }

    /* access modifiers changed from: private */
    public final y c(m mVar) {
        if (mVar instanceof l0) {
            return new y.b(((l0) mVar).f(), this.f47038a.g(), this.f47038a.j(), this.f47038a.d());
        }
        if (mVar instanceof an.d) {
            return ((an.d) mVar).c1();
        }
        return null;
    }

    private final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g d(q qVar, int i10, b bVar) {
        if (!km.b.f42487c.d(i10).booleanValue()) {
            return kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        }
        return new an.n(this.f47038a.h(), new a(this, qVar, bVar));
    }

    private final x0 e() {
        m e10 = this.f47038a.e();
        pl.e eVar = e10 instanceof pl.e ? (pl.e) e10 : null;
        if (eVar != null) {
            return eVar.G0();
        }
        return null;
    }

    private final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g f(n nVar, boolean z10) {
        if (!km.b.f42487c.d(nVar.V()).booleanValue()) {
            return kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        }
        return new an.n(this.f47038a.h(), new b(this, z10, nVar));
    }

    private final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g g(q qVar, b bVar) {
        return new an.a(this.f47038a.h(), new c(this, qVar, bVar));
    }

    private final void h(k kVar, x0 x0Var, x0 x0Var2, List<? extends x0> list, List<? extends f1> list2, List<? extends j1> list3, g0 g0Var, e0 e0Var, pl.u uVar, Map<? extends a.C0841a<?>, ?> map) {
        kVar.m1(x0Var, x0Var2, list, list2, list3, g0Var, e0Var, uVar, map);
    }

    private final int k(int i10) {
        return (i10 & 63) + ((i10 >> 8) << 6);
    }

    private final x0 n(im.q qVar, m mVar, pl.a aVar, int i10) {
        return pm.d.b(aVar, mVar.i().q(qVar), (nm.f) null, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b(), i10);
    }

    private final List<j1> o(List<u> list, q qVar, b bVar) {
        int i10;
        an.n nVar;
        g0 g0Var;
        pl.a aVar = (pl.a) this.f47038a.e();
        y c10 = c(aVar.b());
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        int i11 = 0;
        for (T next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            u uVar = (u) next;
            if (uVar.L()) {
                i10 = uVar.F();
            } else {
                i10 = 0;
            }
            if (c10 == null || !km.b.f42487c.d(i10).booleanValue()) {
                nVar = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
            } else {
                nVar = new an.n(this.f47038a.h(), new f(this, c10, qVar, bVar, i11, uVar));
            }
            nm.f b10 = w.b(this.f47038a.g(), uVar.G());
            g0 q10 = this.f47038a.i().q(km.f.q(uVar, this.f47038a.j()));
            boolean booleanValue = km.b.G.d(i10).booleanValue();
            boolean booleanValue2 = km.b.H.d(i10).booleanValue();
            boolean booleanValue3 = km.b.I.d(i10).booleanValue();
            im.q t10 = km.f.t(uVar, this.f47038a.j());
            if (t10 != null) {
                g0Var = this.f47038a.i().q(t10);
            } else {
                g0Var = null;
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new rl.l0(aVar, (j1) null, i11, nVar, b10, q10, booleanValue, booleanValue2, booleanValue3, g0Var, a1.f45488a));
            arrayList = arrayList2;
            i11 = i12;
        }
        return z.T0(arrayList);
    }

    @NotNull
    public final pl.d i(@NotNull im.d dVar, boolean z10) {
        im.d dVar2 = dVar;
        pl.e eVar = (pl.e) this.f47038a.e();
        int E = dVar.E();
        b bVar = b.FUNCTION;
        an.c cVar = r1;
        an.c cVar2 = new an.c(eVar, (l) null, d(dVar2, E, bVar), z10, b.a.DECLARATION, dVar, this.f47038a.g(), this.f47038a.j(), this.f47038a.k(), this.f47038a.d(), (a1) null, 1024, (DefaultConstructorMarker) null);
        an.c cVar3 = cVar;
        cVar3.o1(m.b(this.f47038a, cVar, r.j(), (km.c) null, (km.g) null, (h) null, (km.a) null, 60, (Object) null).f().o(dVar.H(), dVar2, bVar), a0.a(z.f47080a, km.b.f42488d.d(dVar.E())));
        cVar3.e1(eVar.n());
        cVar3.U0(eVar.k0());
        cVar3.W0(!km.b.f42498n.d(dVar.E()).booleanValue());
        return cVar3;
    }

    @NotNull
    public final z0 j(@NotNull i iVar) {
        int i10;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar;
        h hVar;
        x0 x0Var;
        g0 q10;
        i iVar2 = iVar;
        if (iVar.n0()) {
            i10 = iVar.X();
        } else {
            i10 = k(iVar.Z());
        }
        int i11 = i10;
        b bVar = b.FUNCTION;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g d10 = d(iVar2, i11, bVar);
        if (km.f.g(iVar)) {
            gVar = g(iVar2, bVar);
        } else {
            gVar = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        }
        if (Intrinsics.a(tm.c.l(this.f47038a.e()).c(w.b(this.f47038a.g(), iVar.Y())), b0.f46951a)) {
            hVar = h.f42518b.b();
        } else {
            hVar = this.f47038a.k();
        }
        i iVar3 = iVar;
        k kVar = new k(this.f47038a.e(), (z0) null, d10, w.b(this.f47038a.g(), iVar.Y()), a0.b(z.f47080a, km.b.f42499o.d(i11)), iVar3, this.f47038a.g(), this.f47038a.j(), hVar, this.f47038a.d(), (a1) null, 1024, (DefaultConstructorMarker) null);
        m b10 = m.b(this.f47038a, kVar, iVar.g0(), (km.c) null, (km.g) null, (h) null, (km.a) null, 60, (Object) null);
        im.q k10 = km.f.k(iVar2, this.f47038a.j());
        if (k10 == null || (q10 = b10.i().q(k10)) == null) {
            x0Var = null;
        } else {
            x0Var = pm.d.i(kVar, q10, gVar);
        }
        x0 x0Var2 = x0Var;
        x0 e10 = e();
        List<im.q> c10 = km.f.c(iVar2, this.f47038a.j());
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        for (T next : c10) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                r.t();
            }
            x0 n10 = n((im.q) next, b10, kVar, i12);
            if (n10 != null) {
                arrayList.add(n10);
            }
            i12 = i13;
        }
        List<f1> j10 = b10.i().j();
        List<j1> o10 = b10.f().o(iVar.k0(), iVar2, b.FUNCTION);
        g0 q11 = b10.i().q(km.f.m(iVar2, this.f47038a.j()));
        z zVar = z.f47080a;
        e0 b11 = zVar.b(km.b.f42489e.d(i11));
        k kVar2 = kVar;
        m mVar = b10;
        k kVar3 = kVar;
        e0 e0Var = b11;
        int i14 = i11;
        pl.u a10 = a0.a(zVar, km.b.f42488d.d(i11));
        h(kVar2, x0Var2, e10, arrayList, j10, o10, q11, e0Var, a10, n0.i());
        kVar3.d1(km.b.f42500p.d(i14).booleanValue());
        kVar3.a1(km.b.f42501q.d(i14).booleanValue());
        kVar3.V0(km.b.f42504t.d(i14).booleanValue());
        kVar3.c1(km.b.f42502r.d(i14).booleanValue());
        kVar3.g1(km.b.f42503s.d(i14).booleanValue());
        kVar3.f1(km.b.f42505u.d(i14).booleanValue());
        kVar3.U0(km.b.f42506v.d(i14).booleanValue());
        kVar3.W0(!km.b.f42507w.d(i14).booleanValue());
        Pair<a.C0841a<?>, Object> a11 = this.f47038a.c().h().a(iVar2, kVar3, this.f47038a.j(), mVar.i());
        if (a11 != null) {
            kVar3.S0(a11.c(), a11.d());
        }
        return kVar3;
    }

    @NotNull
    public final u0 l(@NotNull n nVar) {
        int i10;
        n nVar2;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar;
        an.j jVar;
        x0 x0Var;
        b.d<x> dVar;
        m mVar;
        b.d<im.k> dVar2;
        d0 d0Var;
        d0 d0Var2;
        rl.e0 e0Var;
        int i11;
        boolean z10;
        n nVar3;
        an.j jVar2;
        pl.e eVar;
        int i12;
        d0 d0Var3;
        g0 q10;
        n nVar4 = nVar;
        if (nVar.j0()) {
            i10 = nVar.V();
        } else {
            i10 = k(nVar.Y());
        }
        int i13 = i10;
        m e10 = this.f47038a.e();
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g d10 = d(nVar4, i13, b.PROPERTY);
        z zVar = z.f47080a;
        an.j jVar3 = r1;
        n nVar5 = nVar4;
        an.j jVar4 = new an.j(e10, (u0) null, d10, zVar.b(km.b.f42489e.d(i13)), a0.a(zVar, km.b.f42488d.d(i13)), km.b.f42508x.d(i13).booleanValue(), w.b(this.f47038a.g(), nVar.X()), a0.b(zVar, km.b.f42499o.d(i13)), km.b.B.d(i13).booleanValue(), km.b.A.d(i13).booleanValue(), km.b.D.d(i13).booleanValue(), km.b.E.d(i13).booleanValue(), km.b.F.d(i13).booleanValue(), nVar, this.f47038a.g(), this.f47038a.j(), this.f47038a.k(), this.f47038a.d());
        m b10 = m.b(this.f47038a, jVar3, nVar.h0(), (km.c) null, (km.g) null, (h) null, (km.a) null, 60, (Object) null);
        int i14 = i13;
        boolean booleanValue = km.b.f42509y.d(i14).booleanValue();
        if (!booleanValue || !km.f.h(nVar)) {
            nVar2 = nVar;
            gVar = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        } else {
            nVar2 = nVar;
            gVar = g(nVar2, b.PROPERTY_GETTER);
        }
        g0 q11 = b10.i().q(km.f.n(nVar2, this.f47038a.j()));
        List<f1> j10 = b10.i().j();
        x0 e11 = e();
        im.q l10 = km.f.l(nVar2, this.f47038a.j());
        pl.f fVar = null;
        if (l10 == null || (q10 = b10.i().q(l10)) == null) {
            jVar = jVar3;
            x0Var = null;
        } else {
            jVar = jVar3;
            x0Var = pm.d.i(jVar, q10, gVar);
        }
        List<im.q> d11 = km.f.d(nVar2, this.f47038a.j());
        ArrayList arrayList = new ArrayList(s.u(d11, 10));
        int i15 = 0;
        for (T next : d11) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                r.t();
            }
            arrayList.add(n((im.q) next, b10, jVar, i15));
            i15 = i16;
        }
        jVar.Z0(q11, j10, e11, x0Var, arrayList);
        boolean booleanValue2 = km.b.f42487c.d(i14).booleanValue();
        b.d<x> dVar3 = km.b.f42488d;
        b.d<im.k> dVar4 = km.b.f42489e;
        int b11 = km.b.b(booleanValue2, dVar3.d(i14), dVar4.d(i14), false, false, false);
        if (booleanValue) {
            if (nVar.k0()) {
                i12 = nVar.W();
            } else {
                i12 = b11;
            }
            boolean booleanValue3 = km.b.J.d(i12).booleanValue();
            boolean booleanValue4 = km.b.K.d(i12).booleanValue();
            boolean booleanValue5 = km.b.L.d(i12).booleanValue();
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g d12 = d(nVar2, i12, b.PROPERTY_GETTER);
            if (booleanValue3) {
                z zVar2 = z.f47080a;
                boolean z11 = booleanValue5;
                mVar = b10;
                dVar2 = dVar4;
                dVar = dVar3;
                d0Var3 = new d0(jVar, d12, zVar2.b(dVar4.d(i12)), a0.a(zVar2, dVar3.d(i12)), !booleanValue3, booleanValue4, z11, jVar.getKind(), (v0) null, a1.f45488a);
            } else {
                dVar = dVar3;
                mVar = b10;
                dVar2 = dVar4;
                d0Var3 = pm.d.d(jVar, d12);
            }
            d0Var3.O0(jVar.getReturnType());
            d0Var = d0Var3;
        } else {
            dVar = dVar3;
            mVar = b10;
            dVar2 = dVar4;
            d0Var = null;
        }
        if (km.b.f42510z.d(i14).booleanValue()) {
            if (nVar.r0()) {
                b11 = nVar.d0();
            }
            int i17 = b11;
            boolean booleanValue6 = km.b.J.d(i17).booleanValue();
            boolean booleanValue7 = km.b.K.d(i17).booleanValue();
            boolean booleanValue8 = km.b.L.d(i17).booleanValue();
            b bVar = b.PROPERTY_SETTER;
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g d13 = d(nVar2, i17, bVar);
            if (booleanValue6) {
                z zVar3 = z.f47080a;
                rl.e0 e0Var2 = r1;
                d0Var2 = d0Var;
                rl.e0 e0Var3 = new rl.e0(jVar, d13, zVar3.b(dVar2.d(i17)), a0.a(zVar3, dVar.d(i17)), !booleanValue6, booleanValue7, booleanValue8, jVar.getKind(), (w0) null, a1.f45488a);
                z10 = true;
                jVar2 = jVar;
                nVar3 = nVar2;
                i11 = i14;
                rl.e0 e0Var4 = e0Var2;
                e0Var4.P0((j1) z.H0(m.b(mVar, e0Var2, r.j(), (km.c) null, (km.g) null, (h) null, (km.a) null, 60, (Object) null).f().o(q.e(nVar.e0()), nVar3, bVar)));
                e0Var = e0Var4;
            } else {
                d0Var2 = d0Var;
                jVar2 = jVar;
                nVar3 = nVar2;
                i11 = i14;
                z10 = true;
                e0Var = pm.d.e(jVar2, d13, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b());
            }
        } else {
            d0Var2 = d0Var;
            jVar2 = jVar;
            nVar3 = nVar2;
            i11 = i14;
            z10 = true;
            e0Var = null;
        }
        if (km.b.C.d(i11).booleanValue()) {
            jVar2.J0(new d(this, nVar3, jVar2));
        }
        m e12 = this.f47038a.e();
        if (e12 instanceof pl.e) {
            eVar = (pl.e) e12;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            fVar = eVar.getKind();
        }
        if (fVar == pl.f.ANNOTATION_CLASS) {
            jVar2.J0(new e(this, nVar3, jVar2));
        }
        jVar2.T0(d0Var2, e0Var, new o(f(nVar3, false), jVar2), new o(f(nVar3, z10), jVar2));
        return jVar2;
    }

    @NotNull
    public final e1 m(@NotNull r rVar) {
        r rVar2 = rVar;
        g.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W;
        List<im.b> L = rVar.L();
        ArrayList arrayList = new ArrayList(s.u(L, 10));
        for (im.b a10 : L) {
            arrayList.add(this.f47039b.a(a10, this.f47038a.g()));
        }
        an.l lVar = new an.l(this.f47038a.h(), this.f47038a.e(), aVar.a(arrayList), w.b(this.f47038a.g(), rVar.R()), a0.a(z.f47080a, km.b.f42488d.d(rVar.Q())), rVar, this.f47038a.g(), this.f47038a.j(), this.f47038a.k(), this.f47038a.d());
        an.l lVar2 = lVar;
        m b10 = m.b(this.f47038a, lVar, rVar.U(), (km.c) null, (km.g) null, (h) null, (km.a) null, 60, (Object) null);
        lVar2.O0(b10.i().j(), b10.i().l(km.f.r(rVar2, this.f47038a.j()), false), b10.i().l(km.f.e(rVar2, this.f47038a.j()), false));
        return lVar2;
    }
}
