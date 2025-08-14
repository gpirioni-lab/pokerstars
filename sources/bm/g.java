package bm;

import bm.j;
import em.n;
import em.q;
import em.r;
import em.w;
import fm.l;
import gm.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jn.g;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.e0;
import pl.f1;
import pl.j1;
import pl.u;
import pl.u0;
import pl.v0;
import pl.w0;
import pl.x0;
import pl.y;
import pl.z0;
import pm.k;
import rl.d0;
import rl.l0;
import xl.a0;
import xl.b0;
import xl.h0;
import xl.i0;
import xl.j0;
import xl.p;
import xl.s;
import yl.j;

public final class g extends j {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final pl.e f41315n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final em.g f41316o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f41317p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final bn.i<List<pl.d>> f41318q;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final bn.i<Set<nm.f>> f41319r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final bn.i<Set<nm.f>> f41320s;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public final bn.i<Map<nm.f, n>> f41321t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final bn.h<nm.f, pl.e> f41322u;

    static final class a extends t implements Function1<q, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f41323l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull q qVar) {
            return Boolean.valueOf(!qVar.d());
        }
    }

    /* synthetic */ class b extends o implements Function1<nm.f, Collection<? extends z0>> {
        b(Object obj) {
            super(1, obj);
        }

        @NotNull
        public final String getName() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(g.class);
        }

        @NotNull
        public final String getSignature() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @NotNull
        /* renamed from: j */
        public final Collection<z0> invoke(@NotNull nm.f fVar) {
            return ((g) this.receiver).J0(fVar);
        }
    }

    /* synthetic */ class c extends o implements Function1<nm.f, Collection<? extends z0>> {
        c(Object obj) {
            super(1, obj);
        }

        @NotNull
        public final String getName() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(g.class);
        }

        @NotNull
        public final String getSignature() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @NotNull
        /* renamed from: j */
        public final Collection<z0> invoke(@NotNull nm.f fVar) {
            return ((g) this.receiver).K0(fVar);
        }
    }

    static final class d extends t implements Function1<nm.f, Collection<? extends z0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f41324l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(g gVar) {
            super(1);
            this.f41324l = gVar;
        }

        @NotNull
        /* renamed from: a */
        public final Collection<z0> invoke(@NotNull nm.f fVar) {
            return this.f41324l.J0(fVar);
        }
    }

    static final class e extends t implements Function1<nm.f, Collection<? extends z0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f41325l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(g gVar) {
            super(1);
            this.f41325l = gVar;
        }

        @NotNull
        /* renamed from: a */
        public final Collection<z0> invoke(@NotNull nm.f fVar) {
            return this.f41325l.K0(fVar);
        }
    }

    static final class f extends t implements Function0<List<? extends pl.d>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f41326l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ am.g f41327m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(g gVar, am.g gVar2) {
            super(0);
            this.f41326l = gVar;
            this.f41327m = gVar2;
        }

        @NotNull
        public final List<pl.d> invoke() {
            Collection<em.k> j10 = this.f41326l.f41316o.j();
            ArrayList arrayList = new ArrayList(j10.size());
            for (em.k S : j10) {
                arrayList.add(this.f41326l.H0(S));
            }
            if (this.f41326l.f41316o.q()) {
                pl.d N = this.f41326l.f0();
                boolean z10 = false;
                String c10 = x.c(N, false, false, 2, (Object) null);
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.a(x.c((pl.d) it.next(), false, false, 2, (Object) null), c10)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                z10 = true;
                if (z10) {
                    arrayList.add(N);
                    this.f41327m.a().h().e(this.f41326l.f41316o, N);
                }
            }
            am.g gVar = this.f41327m;
            gVar.a().w().b(gVar, this.f41326l.C(), arrayList);
            l r10 = this.f41327m.a().r();
            am.g gVar2 = this.f41327m;
            g gVar3 = this.f41326l;
            boolean isEmpty = arrayList.isEmpty();
            List list = arrayList;
            if (isEmpty) {
                list = r.n(gVar3.e0());
            }
            return z.T0(r10.g(gVar2, list));
        }
    }

    /* renamed from: bm.g$g  reason: collision with other inner class name */
    static final class C0737g extends t implements Function0<Map<nm.f, ? extends n>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f41328l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0737g(g gVar) {
            super(0);
            this.f41328l = gVar;
        }

        @NotNull
        public final Map<nm.f, n> invoke() {
            Collection<n> fields = this.f41328l.f41316o.getFields();
            ArrayList arrayList = new ArrayList();
            for (T next : fields) {
                if (((n) next).H()) {
                    arrayList.add(next);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(arrayList, 10)), 16));
            for (Object next2 : arrayList) {
                linkedHashMap.put(((n) next2).getName(), next2);
            }
            return linkedHashMap;
        }
    }

    static final class h extends t implements Function0<Set<? extends nm.f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ am.g f41329l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ g f41330m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(am.g gVar, g gVar2) {
            super(0);
            this.f41329l = gVar;
            this.f41330m = gVar2;
        }

        @NotNull
        /* renamed from: b */
        public final Set<nm.f> invoke() {
            am.g gVar = this.f41329l;
            return z.X0(gVar.a().w().c(gVar, this.f41330m.C()));
        }
    }

    static final class i extends t implements Function1<nm.f, Collection<? extends z0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ z0 f41331l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ g f41332m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(z0 z0Var, g gVar) {
            super(1);
            this.f41331l = z0Var;
            this.f41332m = gVar;
        }

        @NotNull
        /* renamed from: a */
        public final Collection<z0> invoke(@NotNull nm.f fVar) {
            if (Intrinsics.a(this.f41331l.getName(), fVar)) {
                return q.e(this.f41331l);
            }
            return z.C0(this.f41332m.J0(fVar), this.f41332m.K0(fVar));
        }
    }

    static final class j extends t implements Function0<Set<? extends nm.f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f41333l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(g gVar) {
            super(0);
            this.f41333l = gVar;
        }

        @NotNull
        /* renamed from: b */
        public final Set<nm.f> invoke() {
            return z.X0(this.f41333l.f41316o.z());
        }
    }

    static final class k extends t implements Function1<nm.f, pl.e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f41334l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ am.g f41335m;

        static final class a extends t implements Function0<Set<? extends nm.f>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ g f41336l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(g gVar) {
                super(0);
                this.f41336l = gVar;
            }

            @NotNull
            /* renamed from: b */
            public final Set<nm.f> invoke() {
                return u0.l(this.f41336l.a(), this.f41336l.d());
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(g gVar, am.g gVar2) {
            super(1);
            this.f41334l = gVar;
            this.f41335m = gVar2;
        }

        /* renamed from: a */
        public final pl.e invoke(@NotNull nm.f fVar) {
            nm.f fVar2 = fVar;
            if (((Set) this.f41334l.f41319r.invoke()).contains(fVar2)) {
                em.g c10 = this.f41335m.a().d().c(new p.a(tm.c.k(this.f41334l.C()).d(fVar2), (byte[]) null, this.f41334l.f41316o, 2, (DefaultConstructorMarker) null));
                if (c10 == null) {
                    return null;
                }
                am.g gVar = this.f41335m;
                f fVar3 = new f(gVar, this.f41334l.C(), c10, (pl.e) null, 8, (DefaultConstructorMarker) null);
                gVar.a().e().a(fVar3);
                return fVar3;
            } else if (((Set) this.f41334l.f41320s.invoke()).contains(fVar2)) {
                am.g gVar2 = this.f41335m;
                g gVar3 = this.f41334l;
                List c11 = q.c();
                gVar2.a().w().f(gVar2, gVar3.C(), fVar2, c11);
                List a10 = q.a(c11);
                int size = a10.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (pl.e) z.H0(a10);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + a10).toString());
            } else {
                n nVar = (n) ((Map) this.f41334l.f41321t.invoke()).get(fVar2);
                if (nVar == null) {
                    return null;
                }
                bn.i c12 = this.f41335m.e().c(new a(this.f41334l));
                return rl.n.J0(this.f41335m.e(), this.f41334l.C(), fVar, c12, am.e.a(this.f41335m, nVar), this.f41335m.a().t().a(nVar));
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(am.g gVar, pl.e eVar, em.g gVar2, boolean z10, g gVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, eVar, gVar2, z10, (i10 & 16) != 0 ? null : gVar3);
    }

    private final Set<u0> A0(nm.f fVar) {
        Collection<g0> c02 = c0();
        ArrayList arrayList = new ArrayList();
        for (g0 m10 : c02) {
            Collection<? extends u0> c10 = m10.m().c(fVar, wl.d.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(s.u(c10, 10));
            for (u0 add : c10) {
                arrayList2.add(add);
            }
            boolean unused = w.z(arrayList, arrayList2);
        }
        return z.X0(arrayList);
    }

    private final boolean B0(z0 z0Var, y yVar) {
        if (!Intrinsics.a(x.c(z0Var, false, false, 2, (Object) null), x.c(yVar.a(), false, false, 2, (Object) null)) || p0(z0Var, yVar)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0084 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean C0(pl.z0 r7) {
        /*
            r6 = this;
            nm.f r0 = r7.getName()
            java.util.List r0 = xl.f0.a(r0)
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0016
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0016
        L_0x0014:
            r0 = 0
            goto L_0x006e
        L_0x0016:
            java.util.Iterator r0 = r0.iterator()
        L_0x001a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0014
            java.lang.Object r1 = r0.next()
            nm.f r1 = (nm.f) r1
            java.util.Set r1 = r6.A0(r1)
            boolean r4 = r1 instanceof java.util.Collection
            if (r4 == 0) goto L_0x0036
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L_0x0036
        L_0x0034:
            r1 = 0
            goto L_0x006b
        L_0x0036:
            java.util.Iterator r1 = r1.iterator()
        L_0x003a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0034
            java.lang.Object r4 = r1.next()
            pl.u0 r4 = (pl.u0) r4
            bm.g$i r5 = new bm.g$i
            r5.<init>(r7, r6)
            boolean r5 = r6.o0(r4, r5)
            if (r5 == 0) goto L_0x0067
            boolean r4 = r4.K()
            if (r4 != 0) goto L_0x0065
            nm.f r4 = r7.getName()
            java.lang.String r4 = r4.c()
            boolean r4 = xl.a0.d(r4)
            if (r4 != 0) goto L_0x0067
        L_0x0065:
            r4 = 1
            goto L_0x0068
        L_0x0067:
            r4 = 0
        L_0x0068:
            if (r4 == 0) goto L_0x003a
            r1 = 1
        L_0x006b:
            if (r1 == 0) goto L_0x001a
            r0 = 1
        L_0x006e:
            if (r0 == 0) goto L_0x0071
            return r3
        L_0x0071:
            boolean r0 = r6.q0(r7)
            if (r0 != 0) goto L_0x0084
            boolean r0 = r6.L0(r7)
            if (r0 != 0) goto L_0x0084
            boolean r7 = r6.s0(r7)
            if (r7 != 0) goto L_0x0084
            goto L_0x0085
        L_0x0084:
            r2 = 0
        L_0x0085:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bm.g.C0(pl.z0):boolean");
    }

    private final z0 D0(z0 z0Var, Function1<? super nm.f, ? extends Collection<? extends z0>> function1, Collection<? extends z0> collection) {
        z0 h02;
        y k10 = xl.f.k(z0Var);
        if (k10 == null || (h02 = h0(k10, function1)) == null) {
            return null;
        }
        if (!C0(h02)) {
            h02 = null;
        }
        if (h02 != null) {
            return g0(h02, k10, collection);
        }
        return null;
    }

    private final z0 E0(z0 z0Var, Function1<? super nm.f, ? extends Collection<? extends z0>> function1, nm.f fVar, Collection<? extends z0> collection) {
        z0 z0Var2 = (z0) h0.d(z0Var);
        if (z0Var2 == null) {
            return null;
        }
        for (z0 m02 : (Collection) function1.invoke(nm.f.m(h0.b(z0Var2)))) {
            z0 m03 = m0(m02, fVar);
            if (r0(z0Var2, m03)) {
                return g0(m03, z0Var2, collection);
            }
        }
        return null;
    }

    private final z0 F0(z0 z0Var, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        if (!z0Var.isSuspend()) {
            return null;
        }
        for (z0 n02 : (Iterable) function1.invoke(z0Var.getName())) {
            z0 n03 = n0(n02);
            if (n03 == null || !p0(n03, z0Var)) {
                n03 = null;
                continue;
            }
            if (n03 != null) {
                return n03;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final zl.b H0(em.k kVar) {
        pl.e z02 = C();
        zl.b r12 = zl.b.r1(z02, am.e.a(w(), kVar), false, w().a().t().a(kVar));
        am.g e10 = am.a.e(w(), r12, kVar, z02.o().size());
        j.b K = K(e10, r12, kVar.h());
        List<f1> o10 = z02.o();
        List<em.y> typeParameters = kVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(s.u(typeParameters, 10));
        for (em.y a10 : typeParameters) {
            arrayList.add(e10.f().a(a10));
        }
        r12.p1(K.a(), j0.d(kVar.getVisibility()), z.C0(o10, arrayList));
        r12.W0(false);
        r12.X0(K.b());
        r12.e1(z02.n());
        e10.a().h().e(kVar, r12);
        return r12;
    }

    private final zl.e I0(w wVar) {
        w wVar2 = wVar;
        zl.e n12 = zl.e.n1(C(), am.e.a(w(), wVar2), wVar.getName(), w().a().t().a(wVar2), true);
        zl.e eVar = n12;
        eVar.m1((x0) null, z(), r.j(), r.j(), r.j(), w().g().o(wVar.getType(), cm.b.b(q1.COMMON, false, false, (f1) null, 6, (Object) null)), e0.Companion.a(false, false, true), pl.t.f45538e, (Map<? extends a.C0841a<?>, ?>) null);
        n12.q1(false, false);
        w().a().h().d(wVar2, n12);
        return n12;
    }

    /* access modifiers changed from: private */
    public final Collection<z0> J0(nm.f fVar) {
        Collection<r> b10 = ((b) y().invoke()).b(fVar);
        ArrayList arrayList = new ArrayList(s.u(b10, 10));
        for (r I : b10) {
            arrayList.add(I(I));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final Collection<z0> K0(nm.f fVar) {
        boolean z10;
        Set<z0> y02 = y0(fVar);
        ArrayList arrayList = new ArrayList();
        for (T next : y02) {
            z0 z0Var = (z0) next;
            if (h0.a(z0Var) || xl.f.k(z0Var) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private final boolean L0(z0 z0Var) {
        if (!xl.f.f46814n.l(z0Var.getName())) {
            return false;
        }
        Set<z0> y02 = y0(z0Var.getName());
        ArrayList<y> arrayList = new ArrayList<>();
        for (z0 k10 : y02) {
            y k11 = xl.f.k(k10);
            if (k11 != null) {
                arrayList.add(k11);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        for (y B0 : arrayList) {
            if (B0(z0Var, B0)) {
                return true;
            }
        }
        return false;
    }

    private final void V(List<j1> list, pl.l lVar, int i10, r rVar, g0 g0Var, g0 g0Var2) {
        g0 g0Var3;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g b10 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        nm.f name = rVar.getName();
        g0 n10 = r1.n(g0Var);
        boolean L = rVar.L();
        if (g0Var2 != null) {
            g0Var3 = r1.n(g0Var2);
        } else {
            g0Var3 = null;
        }
        List<j1> list2 = list;
        list.add(new l0(lVar, (j1) null, i10, b10, name, n10, L, false, false, g0Var3, w().a().t().a(rVar)));
    }

    private final void W(Collection<z0> collection, nm.f fVar, Collection<? extends z0> collection2, boolean z10) {
        Collection<D> d10 = yl.a.d(fVar, collection2, collection, C(), w().a().c(), w().a().k().a());
        if (!z10) {
            collection.addAll(d10);
            return;
        }
        List C0 = z.C0(collection, d10);
        ArrayList arrayList = new ArrayList(s.u(d10, 10));
        for (D d11 : d10) {
            z0 z0Var = (z0) h0.e(d11);
            if (z0Var != null) {
                d11 = g0(d11, z0Var, C0);
            }
            arrayList.add(d11);
        }
        collection.addAll(arrayList);
    }

    private final void X(nm.f fVar, Collection<? extends z0> collection, Collection<? extends z0> collection2, Collection<z0> collection3, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        for (z0 z0Var : collection2) {
            jn.a.a(collection3, E0(z0Var, function1, fVar, collection));
            jn.a.a(collection3, D0(z0Var, function1, collection));
            jn.a.a(collection3, F0(z0Var, function1));
        }
    }

    private final void Y(Set<? extends u0> set, Collection<u0> collection, Set<u0> set2, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        for (u0 u0Var : set) {
            zl.f i02 = i0(u0Var, function1);
            if (i02 != null) {
                collection.add(i02);
                if (set2 != null) {
                    set2.add(u0Var);
                    return;
                }
                return;
            }
        }
    }

    private final void Z(nm.f fVar, Collection<u0> collection) {
        r rVar = (r) z.I0(((b) y().invoke()).b(fVar));
        if (rVar != null) {
            collection.add(k0(this, rVar, (g0) null, e0.FINAL, 2, (Object) null));
        }
    }

    private final Collection<g0> c0() {
        if (this.f41317p) {
            return C().i().i();
        }
        return w().a().k().c().g(C());
    }

    private final List<j1> d0(rl.f fVar) {
        Pair pair;
        Collection<r> A = this.f41316o.A();
        ArrayList arrayList = new ArrayList(A.size());
        cm.a b10 = cm.b.b(q1.COMMON, true, false, (f1) null, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (T next : A) {
            if (Intrinsics.a(((r) next).getName(), b0.f46759c)) {
                arrayList2.add(next);
            } else {
                arrayList3.add(next);
            }
        }
        Pair pair2 = new Pair(arrayList2, arrayList3);
        List list = (List) pair2.a();
        List<r> list2 = (List) pair2.b();
        list.size();
        r rVar = (r) z.j0(list);
        int i10 = 1;
        if (rVar != null) {
            em.x returnType = rVar.getReturnType();
            if (returnType instanceof em.f) {
                em.f fVar2 = (em.f) returnType;
                pair = new Pair(w().g().k(fVar2, b10, true), w().g().o(fVar2.n(), b10));
            } else {
                pair = new Pair(w().g().o(returnType, b10), null);
            }
            V(arrayList, fVar, 0, rVar, (g0) pair.a(), (g0) pair.b());
        }
        int i11 = 0;
        if (rVar == null) {
            i10 = 0;
        }
        for (r rVar2 : list2) {
            int i12 = i11 + i10;
            V(arrayList, fVar, i12, rVar2, w().g().o(rVar2.getReturnType(), b10), (g0) null);
            i11++;
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final pl.d e0() {
        List<j1> list;
        boolean o10 = this.f41316o.o();
        if ((this.f41316o.I() || !this.f41316o.r()) && !o10) {
            return null;
        }
        pl.e z02 = C();
        zl.b r12 = zl.b.r1(z02, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b(), true, w().a().t().a(this.f41316o));
        if (o10) {
            list = d0(r12);
        } else {
            list = Collections.emptyList();
        }
        r12.X0(false);
        r12.o1(list, w0(z02));
        r12.W0(true);
        r12.e1(z02.n());
        w().a().h().e(this.f41316o, r12);
        return r12;
    }

    /* access modifiers changed from: private */
    public final pl.d f0() {
        pl.e z02 = C();
        zl.b r12 = zl.b.r1(z02, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b(), true, w().a().t().a(this.f41316o));
        List<j1> l02 = l0(r12);
        r12.X0(false);
        r12.o1(l02, w0(z02));
        r12.W0(false);
        r12.e1(z02.n());
        return r12;
    }

    private final z0 g0(z0 z0Var, pl.a aVar, Collection<? extends z0> collection) {
        boolean z10;
        boolean z11 = false;
        if (!(collection instanceof Collection) || !collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                z0 z0Var2 = (z0) it.next();
                if (Intrinsics.a(z0Var, z0Var2) || z0Var2.r0() != null || !p0(z0Var2, aVar)) {
                    z10 = false;
                    continue;
                } else {
                    z10 = true;
                    continue;
                }
                if (z10) {
                    break;
                }
            }
        }
        z11 = true;
        if (z11) {
            return z0Var;
        }
        return (z0) z0Var.s().j().build();
    }

    private final z0 h0(y yVar, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        Object obj;
        Iterator it = ((Iterable) function1.invoke(yVar.getName())).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (B0((z0) obj, yVar)) {
                break;
            }
        }
        z0 z0Var = (z0) obj;
        if (z0Var == null) {
            return null;
        }
        y.a<? extends z0> s10 = z0Var.s();
        List<j1> h10 = yVar.h();
        ArrayList arrayList = new ArrayList(s.u(h10, 10));
        for (j1 type : h10) {
            arrayList.add(type.getType());
        }
        s10.b(zl.h.a(arrayList, z0Var.h(), yVar));
        s10.t();
        s10.m();
        s10.f(zl.e.H, Boolean.TRUE);
        return (z0) s10.build();
    }

    private final zl.f i0(u0 u0Var, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        z0 z0Var;
        rl.e0 e0Var = null;
        if (!o0(u0Var, function1)) {
            return null;
        }
        z0 u02 = u0(u0Var, function1);
        if (u0Var.K()) {
            z0Var = v0(u0Var, function1);
        } else {
            z0Var = null;
        }
        if (z0Var != null) {
            z0Var.q();
            u02.q();
        }
        zl.d dVar = new zl.d(C(), u02, z0Var, u0Var);
        zl.d dVar2 = dVar;
        dVar2.Z0(u02.getReturnType(), r.j(), z(), (x0) null, r.j());
        d0 k10 = pm.d.k(dVar2, u02.getAnnotations(), false, false, false, u02.getSource());
        k10.L0(u02);
        k10.O0(dVar.getType());
        if (z0Var != null) {
            j1 j1Var = (j1) z.j0(z0Var.h());
            if (j1Var != null) {
                e0Var = pm.d.m(dVar, z0Var.getAnnotations(), j1Var.getAnnotations(), false, false, false, z0Var.getVisibility(), z0Var.getSource());
                e0Var.L0(z0Var);
            } else {
                throw new AssertionError("No parameter found for " + z0Var);
            }
        }
        dVar.S0(k10, e0Var);
        return dVar;
    }

    private final zl.f j0(r rVar, g0 g0Var, e0 e0Var) {
        g0 g0Var2;
        r rVar2 = rVar;
        zl.f d12 = zl.f.d1(C(), am.e.a(w(), rVar2), e0Var, j0.d(rVar.getVisibility()), false, rVar.getName(), w().a().t().a(rVar2), false);
        d0 d10 = pm.d.d(d12, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b());
        d12.S0(d10, (w0) null);
        if (g0Var == null) {
            g0Var2 = q(rVar2, am.a.f(w(), d12, rVar, 0, 4, (Object) null));
        } else {
            g0Var2 = g0Var;
        }
        d12.Z0(g0Var2, r.j(), z(), (x0) null, r.j());
        d10.O0(g0Var2);
        return d12;
    }

    static /* synthetic */ zl.f k0(g gVar, r rVar, g0 g0Var, e0 e0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g0Var = null;
        }
        return gVar.j0(rVar, g0Var, e0Var);
    }

    private final List<j1> l0(rl.f fVar) {
        g0 g0Var;
        Collection<w> m10 = this.f41316o.m();
        ArrayList arrayList = new ArrayList(m10.size());
        cm.a b10 = cm.b.b(q1.COMMON, false, false, (f1) null, 6, (Object) null);
        int i10 = 0;
        for (w next : m10) {
            int i11 = i10 + 1;
            g0 o10 = w().g().o(next.getType(), b10);
            if (next.b()) {
                g0Var = w().a().m().l().k(o10);
            } else {
                g0Var = null;
            }
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g b11 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
            nm.f name = next.getName();
            l0 l0Var = r5;
            l0 l0Var2 = new l0(fVar, (j1) null, i10, b11, name, o10, false, false, false, g0Var, w().a().t().a(next));
            arrayList.add(l0Var);
            i10 = i11;
        }
        return arrayList;
    }

    private final z0 m0(z0 z0Var, nm.f fVar) {
        y.a<? extends z0> s10 = z0Var.s();
        s10.l(fVar);
        s10.t();
        s10.m();
        return (z0) s10.build();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final pl.z0 n0(pl.z0 r5) {
        /*
            r4 = this;
            java.util.List r0 = r5.h()
            java.lang.Object r0 = kotlin.collections.z.v0(r0)
            pl.j1 r0 = (pl.j1) r0
            r1 = 0
            if (r0 == 0) goto L_0x0076
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = r0.getType()
            kotlin.reflect.jvm.internal.impl.types.f1 r2 = r2.K0()
            pl.h r2 = r2.n()
            if (r2 == 0) goto L_0x0030
            nm.d r2 = tm.c.m(r2)
            if (r2 == 0) goto L_0x0030
            boolean r3 = r2.f()
            if (r3 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r2 = r1
        L_0x0029:
            if (r2 == 0) goto L_0x0030
            nm.c r2 = r2.l()
            goto L_0x0031
        L_0x0030:
            r2 = r1
        L_0x0031:
            nm.c r3 = ml.k.f43915q
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r3)
            if (r2 == 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r0 = r1
        L_0x003b:
            if (r0 != 0) goto L_0x003e
            goto L_0x0076
        L_0x003e:
            pl.y$a r1 = r5.s()
            java.util.List r5 = r5.h()
            r2 = 1
            java.util.List r5 = kotlin.collections.z.a0(r5, r2)
            pl.y$a r5 = r1.b(r5)
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r0.getType()
            java.util.List r0 = r0.I0()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            kotlin.reflect.jvm.internal.impl.types.j1 r0 = (kotlin.reflect.jvm.internal.impl.types.j1) r0
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r0.getType()
            pl.y$a r5 = r5.o(r0)
            pl.y r5 = r5.build()
            pl.z0 r5 = (pl.z0) r5
            r0 = r5
            rl.g0 r0 = (rl.g0) r0
            if (r0 != 0) goto L_0x0072
            goto L_0x0075
        L_0x0072:
            r0.f1(r2)
        L_0x0075:
            return r5
        L_0x0076:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: bm.g.n0(pl.z0):pl.z0");
    }

    private final boolean o0(u0 u0Var, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        if (c.a(u0Var)) {
            return false;
        }
        z0 u02 = u0(u0Var, function1);
        z0 v02 = v0(u0Var, function1);
        if (u02 == null) {
            return false;
        }
        if (!u0Var.K()) {
            return true;
        }
        if (v02 == null || v02.q() != u02.q()) {
            return false;
        }
        return true;
    }

    private final boolean p0(pl.a aVar, pl.a aVar2) {
        if (pm.k.f45579f.F(aVar2, aVar, true).c() != k.i.a.OVERRIDABLE || xl.t.f46859a.a(aVar2, aVar)) {
            return false;
        }
        return true;
    }

    private final boolean q0(z0 z0Var) {
        nm.f b10 = i0.f46827a.b(z0Var.getName());
        if (b10 == null) {
            return false;
        }
        Set<z0> y02 = y0(b10);
        ArrayList<z0> arrayList = new ArrayList<>();
        for (T next : y02) {
            if (h0.a((z0) next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        z0 m02 = m0(z0Var, b10);
        if (arrayList.isEmpty()) {
            return false;
        }
        for (z0 r02 : arrayList) {
            if (r0(r02, m02)) {
                return true;
            }
        }
        return false;
    }

    private final boolean r0(z0 z0Var, y yVar) {
        if (xl.e.f46808n.k(z0Var)) {
            yVar = yVar.a();
        }
        return p0(yVar, z0Var);
    }

    private final boolean s0(z0 z0Var) {
        boolean z10;
        z0 n02 = n0(z0Var);
        if (n02 == null) {
            return false;
        }
        Set<z0> y02 = y0(z0Var.getName());
        if ((y02 instanceof Collection) && y02.isEmpty()) {
            return false;
        }
        for (z0 z0Var2 : y02) {
            if (!z0Var2.isSuspend() || !p0(n02, z0Var2)) {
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
        return false;
    }

    private final z0 t0(u0 u0Var, String str, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        z0 z0Var;
        boolean z10;
        Iterator it = ((Iterable) function1.invoke(nm.f.m(str))).iterator();
        do {
            z0Var = null;
            if (!it.hasNext()) {
                break;
            }
            z0 z0Var2 = (z0) it.next();
            if (z0Var2.h().size() == 0) {
                kotlin.reflect.jvm.internal.impl.types.checker.e eVar = kotlin.reflect.jvm.internal.impl.types.checker.e.f42952a;
                g0 returnType = z0Var2.getReturnType();
                if (returnType == null) {
                    z10 = false;
                } else {
                    z10 = eVar.d(returnType, u0Var.getType());
                }
                if (z10) {
                    z0Var = z0Var2;
                    continue;
                } else {
                    continue;
                }
            }
        } while (z0Var == null);
        return z0Var;
    }

    private final z0 u0(u0 u0Var, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        v0 v0Var;
        v0 d10 = u0Var.d();
        String str = null;
        if (d10 != null) {
            v0Var = (v0) h0.d(d10);
        } else {
            v0Var = null;
        }
        if (v0Var != null) {
            str = xl.i.f46825a.a(v0Var);
        }
        if (str == null || h0.f(C(), v0Var)) {
            return t0(u0Var, a0.b(u0Var.getName().c()), function1);
        }
        return t0(u0Var, str, function1);
    }

    private final z0 v0(u0 u0Var, Function1<? super nm.f, ? extends Collection<? extends z0>> function1) {
        z0 z0Var;
        g0 returnType;
        Iterator it = ((Iterable) function1.invoke(nm.f.m(a0.e(u0Var.getName().c())))).iterator();
        do {
            z0Var = null;
            if (!it.hasNext()) {
                break;
            }
            z0 z0Var2 = (z0) it.next();
            if (z0Var2.h().size() == 1 && (returnType = z0Var2.getReturnType()) != null && ml.h.C0(returnType) && kotlin.reflect.jvm.internal.impl.types.checker.e.f42952a.b(((j1) z.H0(z0Var2.h())).getType(), u0Var.getType())) {
                z0Var = z0Var2;
                continue;
            }
        } while (z0Var == null);
        return z0Var;
    }

    private final u w0(pl.e eVar) {
        u visibility = eVar.getVisibility();
        if (Intrinsics.a(visibility, s.f46856b)) {
            return s.f46857c;
        }
        return visibility;
    }

    private final Set<z0> y0(nm.f fVar) {
        Collection<g0> c02 = c0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (g0 m10 : c02) {
            boolean unused = w.z(linkedHashSet, m10.m().b(fVar, wl.d.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    /* access modifiers changed from: protected */
    public boolean G(@NotNull zl.e eVar) {
        if (this.f41316o.o()) {
            return false;
        }
        return C0(eVar);
    }

    public void G0(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        vl.a.a(w().a().l(), bVar, C(), fVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public j.a H(@NotNull r rVar, @NotNull List<? extends f1> list, @NotNull g0 g0Var, @NotNull List<? extends j1> list2) {
        j.b b10 = w().a().s().b(rVar, C(), g0Var, (g0) null, list2, list);
        return new j.a(b10.d(), b10.c(), b10.f(), b10.e(), b10.g(), b10.b());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a0 */
    public LinkedHashSet<nm.f> n(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super nm.f, Boolean> function1) {
        Collection<g0> i10 = C().i().i();
        LinkedHashSet<nm.f> linkedHashSet = new LinkedHashSet<>();
        for (g0 m10 : i10) {
            boolean unused = w.z(linkedHashSet, m10.m().a());
        }
        linkedHashSet.addAll(((b) y().invoke()).a());
        linkedHashSet.addAll(((b) y().invoke()).d());
        linkedHashSet.addAll(l(dVar, function1));
        linkedHashSet.addAll(w().a().w().e(w(), C()));
        return linkedHashSet;
    }

    @NotNull
    public Collection<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        G0(fVar, bVar);
        return super.b(fVar, bVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: b0 */
    public a p() {
        return new a(this.f41316o, a.f41323l);
    }

    @NotNull
    public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        G0(fVar, bVar);
        return super.c(fVar, bVar);
    }

    public pl.h e(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        bn.h<nm.f, pl.e> hVar;
        pl.e invoke;
        G0(fVar, bVar);
        g gVar = (g) B();
        if (gVar == null || (hVar = gVar.f41322u) == null || (invoke = hVar.invoke(fVar)) == null) {
            return this.f41322u.invoke(fVar);
        }
        return invoke;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<nm.f> l(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super nm.f, Boolean> function1) {
        return u0.l((Set) this.f41319r.invoke(), ((Map) this.f41321t.invoke()).keySet());
    }

    /* access modifiers changed from: protected */
    public void o(@NotNull Collection<z0> collection, @NotNull nm.f fVar) {
        if (this.f41316o.q() && ((b) y().invoke()).f(fVar) != null) {
            boolean z10 = true;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((z0) it.next()).h().isEmpty()) {
                            z10 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z10) {
                collection.add(I0(((b) y().invoke()).f(fVar)));
            }
        }
        w().a().w().d(w(), C(), fVar, collection);
    }

    /* access modifiers changed from: protected */
    public void r(@NotNull Collection<z0> collection, @NotNull nm.f fVar) {
        boolean z10;
        Set<z0> y02 = y0(fVar);
        if (!i0.f46827a.k(fVar) && !xl.f.f46814n.l(fVar)) {
            if (!(y02 instanceof Collection) || !y02.isEmpty()) {
                Iterator<T> it = y02.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((y) it.next()).isSuspend()) {
                            z10 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            z10 = true;
            if (z10) {
                ArrayList arrayList = new ArrayList();
                for (T next : y02) {
                    if (C0((z0) next)) {
                        arrayList.add(next);
                    }
                }
                W(collection, fVar, arrayList, false);
                return;
            }
        }
        jn.g a10 = jn.g.f42420c.a();
        Collection<D> d10 = yl.a.d(fVar, y02, r.j(), C(), ym.q.f47029a, w().a().k().a());
        nm.f fVar2 = fVar;
        Collection<z0> collection2 = collection;
        Collection<D> collection3 = d10;
        X(fVar2, collection2, collection3, collection, new b(this));
        X(fVar2, collection2, collection3, a10, new c(this));
        ArrayList arrayList2 = new ArrayList();
        for (T next2 : y02) {
            if (C0((z0) next2)) {
                arrayList2.add(next2);
            }
        }
        W(collection, fVar, z.C0(arrayList2, a10), true);
    }

    /* access modifiers changed from: protected */
    public void s(@NotNull nm.f fVar, @NotNull Collection<u0> collection) {
        if (this.f41316o.o()) {
            Z(fVar, collection);
        }
        Set<u0> A0 = A0(fVar);
        if (!A0.isEmpty()) {
            g.b bVar = jn.g.f42420c;
            jn.g a10 = bVar.a();
            jn.g a11 = bVar.a();
            Y(A0, collection, a10, new d(this));
            Y(u0.j(A0, a10), a11, (Set<u0>) null, new e(this));
            collection.addAll(yl.a.d(fVar, u0.l(A0, a11), collection, C(), w().a().c(), w().a().k().a()));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<nm.f> t(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super nm.f, Boolean> function1) {
        if (this.f41316o.o()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((b) y().invoke()).e());
        for (g0 m10 : C().i().i()) {
            boolean unused = w.z(linkedHashSet, m10.m().d());
        }
        return linkedHashSet;
    }

    @NotNull
    public String toString() {
        return "Lazy Java member scope for " + this.f41316o.f();
    }

    @NotNull
    public final bn.i<List<pl.d>> x0() {
        return this.f41318q;
    }

    /* access modifiers changed from: protected */
    public x0 z() {
        return pm.e.l(C());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z0 */
    public pl.e C() {
        return this.f41315n;
    }

    public g(@NotNull am.g gVar, @NotNull pl.e eVar, @NotNull em.g gVar2, boolean z10, g gVar3) {
        super(gVar, gVar3);
        this.f41315n = eVar;
        this.f41316o = gVar2;
        this.f41317p = z10;
        this.f41318q = gVar.e().c(new f(this, gVar));
        this.f41319r = gVar.e().c(new j(this));
        this.f41320s = gVar.e().c(new h(gVar, this));
        this.f41321t = gVar.e().c(new C0737g(this));
        this.f41322u = gVar.e().g(new k(this, gVar));
    }
}
