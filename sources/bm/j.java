package bm;

import em.n;
import em.r;
import em.y;
import gm.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.c;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.j1;
import pl.u;
import pl.u0;
import pl.w;
import pl.w0;
import pl.x0;
import pl.z0;
import rl.c0;
import rl.d0;
import xl.j0;

public abstract class j extends kotlin.reflect.jvm.internal.impl.resolve.scopes.i {

    /* renamed from: m  reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.l<Object>[] f41363m;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final am.g f41364b;

    /* renamed from: c  reason: collision with root package name */
    private final j f41365c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final bn.i<Collection<pl.m>> f41366d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final bn.i<b> f41367e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final bn.g<nm.f, Collection<z0>> f41368f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final bn.h<nm.f, u0> f41369g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final bn.g<nm.f, Collection<z0>> f41370h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final bn.i f41371i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final bn.i f41372j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final bn.i f41373k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final bn.g<nm.f, List<u0>> f41374l;

    protected static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final g0 f41375a;

        /* renamed from: b  reason: collision with root package name */
        private final g0 f41376b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final List<j1> f41377c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<f1> f41378d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f41379e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final List<String> f41380f;

        public a(@NotNull g0 g0Var, g0 g0Var2, @NotNull List<? extends j1> list, @NotNull List<? extends f1> list2, boolean z10, @NotNull List<String> list3) {
            this.f41375a = g0Var;
            this.f41376b = g0Var2;
            this.f41377c = list;
            this.f41378d = list2;
            this.f41379e = z10;
            this.f41380f = list3;
        }

        @NotNull
        public final List<String> a() {
            return this.f41380f;
        }

        public final boolean b() {
            return this.f41379e;
        }

        public final g0 c() {
            return this.f41376b;
        }

        @NotNull
        public final g0 d() {
            return this.f41375a;
        }

        @NotNull
        public final List<f1> e() {
            return this.f41378d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f41375a, aVar.f41375a) && Intrinsics.a(this.f41376b, aVar.f41376b) && Intrinsics.a(this.f41377c, aVar.f41377c) && Intrinsics.a(this.f41378d, aVar.f41378d) && this.f41379e == aVar.f41379e && Intrinsics.a(this.f41380f, aVar.f41380f);
        }

        @NotNull
        public final List<j1> f() {
            return this.f41377c;
        }

        public int hashCode() {
            int hashCode = this.f41375a.hashCode() * 31;
            g0 g0Var = this.f41376b;
            int hashCode2 = (((((hashCode + (g0Var == null ? 0 : g0Var.hashCode())) * 31) + this.f41377c.hashCode()) * 31) + this.f41378d.hashCode()) * 31;
            boolean z10 = this.f41379e;
            if (z10) {
                z10 = true;
            }
            return ((hashCode2 + (z10 ? 1 : 0)) * 31) + this.f41380f.hashCode();
        }

        @NotNull
        public String toString() {
            return "MethodSignatureData(returnType=" + this.f41375a + ", receiverType=" + this.f41376b + ", valueParameters=" + this.f41377c + ", typeParameters=" + this.f41378d + ", hasStableParameterNames=" + this.f41379e + ", errors=" + this.f41380f + ')';
        }
    }

    protected static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final List<j1> f41381a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f41382b;

        public b(@NotNull List<? extends j1> list, boolean z10) {
            this.f41381a = list;
            this.f41382b = z10;
        }

        @NotNull
        public final List<j1> a() {
            return this.f41381a;
        }

        public final boolean b() {
            return this.f41382b;
        }
    }

    static final class c extends t implements Function0<Collection<? extends pl.m>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41383l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(j jVar) {
            super(0);
            this.f41383l = jVar;
        }

        @NotNull
        public final Collection<pl.m> invoke() {
            return this.f41383l.m(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42885o, kotlin.reflect.jvm.internal.impl.resolve.scopes.h.f42910a.a());
        }
    }

    static final class d extends t implements Function0<Set<? extends nm.f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41384l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(j jVar) {
            super(0);
            this.f41384l = jVar;
        }

        @NotNull
        /* renamed from: b */
        public final Set<nm.f> invoke() {
            return this.f41384l.l(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42890t, (Function1<? super nm.f, Boolean>) null);
        }
    }

    static final class e extends t implements Function1<nm.f, u0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41385l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(j jVar) {
            super(1);
            this.f41385l = jVar;
        }

        /* renamed from: a */
        public final u0 invoke(@NotNull nm.f fVar) {
            if (this.f41385l.B() != null) {
                return (u0) this.f41385l.B().f41369g.invoke(fVar);
            }
            n c10 = ((b) this.f41385l.y().invoke()).c(fVar);
            if (c10 == null || c10.H()) {
                return null;
            }
            return this.f41385l.J(c10);
        }
    }

    static final class f extends t implements Function1<nm.f, Collection<? extends z0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41386l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(j jVar) {
            super(1);
            this.f41386l = jVar;
        }

        @NotNull
        /* renamed from: a */
        public final Collection<z0> invoke(@NotNull nm.f fVar) {
            if (this.f41386l.B() != null) {
                return (Collection) this.f41386l.B().f41368f.invoke(fVar);
            }
            ArrayList arrayList = new ArrayList();
            for (r next : ((b) this.f41386l.y().invoke()).b(fVar)) {
                zl.e I = this.f41386l.I(next);
                if (this.f41386l.G(I)) {
                    this.f41386l.w().a().h().d(next, I);
                    arrayList.add(I);
                }
            }
            this.f41386l.o(arrayList, fVar);
            return arrayList;
        }
    }

    static final class g extends t implements Function0<b> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41387l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(j jVar) {
            super(0);
            this.f41387l = jVar;
        }

        @NotNull
        /* renamed from: b */
        public final b invoke() {
            return this.f41387l.p();
        }
    }

    static final class h extends t implements Function0<Set<? extends nm.f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41388l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(j jVar) {
            super(0);
            this.f41388l = jVar;
        }

        @NotNull
        /* renamed from: b */
        public final Set<nm.f> invoke() {
            return this.f41388l.n(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42892v, (Function1<? super nm.f, Boolean>) null);
        }
    }

    static final class i extends t implements Function1<nm.f, Collection<? extends z0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41389l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(j jVar) {
            super(1);
            this.f41389l = jVar;
        }

        @NotNull
        /* renamed from: a */
        public final Collection<z0> invoke(@NotNull nm.f fVar) {
            LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) this.f41389l.f41368f.invoke(fVar));
            this.f41389l.L(linkedHashSet);
            this.f41389l.r(linkedHashSet, fVar);
            return z.T0(this.f41389l.w().a().r().g(this.f41389l.w(), linkedHashSet));
        }
    }

    /* renamed from: bm.j$j  reason: collision with other inner class name */
    static final class C0739j extends t implements Function1<nm.f, List<? extends u0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41390l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0739j(j jVar) {
            super(1);
            this.f41390l = jVar;
        }

        @NotNull
        /* renamed from: a */
        public final List<u0> invoke(@NotNull nm.f fVar) {
            ArrayList arrayList = new ArrayList();
            jn.a.a(arrayList, this.f41390l.f41369g.invoke(fVar));
            this.f41390l.s(fVar, arrayList);
            if (pm.e.t(this.f41390l.C())) {
                return z.T0(arrayList);
            }
            return z.T0(this.f41390l.w().a().r().g(this.f41390l.w(), arrayList));
        }
    }

    static final class k extends t implements Function0<Set<? extends nm.f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41391l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(j jVar) {
            super(0);
            this.f41391l = jVar;
        }

        @NotNull
        /* renamed from: b */
        public final Set<nm.f> invoke() {
            return this.f41391l.t(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42893w, (Function1<? super nm.f, Boolean>) null);
        }
    }

    static final class l extends t implements Function0<bn.j<? extends rm.g<?>>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j f41392l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ n f41393m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ c0 f41394n;

        static final class a extends t implements Function0<rm.g<?>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ j f41395l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ n f41396m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ c0 f41397n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(j jVar, n nVar, c0 c0Var) {
                super(0);
                this.f41395l = jVar;
                this.f41396m = nVar;
                this.f41397n = c0Var;
            }

            /* renamed from: b */
            public final rm.g<?> invoke() {
                return this.f41395l.w().a().g().a(this.f41396m, this.f41397n);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(j jVar, n nVar, c0 c0Var) {
            super(0);
            this.f41392l = jVar;
            this.f41393m = nVar;
            this.f41394n = c0Var;
        }

        /* renamed from: b */
        public final bn.j<rm.g<?>> invoke() {
            return this.f41392l.w().e().e(new a(this.f41392l, this.f41393m, this.f41394n));
        }
    }

    static final class m extends t implements Function1<z0, pl.a> {

        /* renamed from: l  reason: collision with root package name */
        public static final m f41398l = new m();

        m() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final pl.a invoke(@NotNull z0 z0Var) {
            return z0Var;
        }
    }

    static {
        Class<j> cls = j.class;
        f41363m = new kotlin.reflect.l[]{n0.j(new e0(n0.b(cls), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), n0.j(new e0(n0.b(cls), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), n0.j(new e0(n0.b(cls), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(am.g gVar, j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? null : jVar);
    }

    private final Set<nm.f> A() {
        return (Set) bn.m.a(this.f41371i, this, f41363m[0]);
    }

    private final Set<nm.f> D() {
        return (Set) bn.m.a(this.f41372j, this, f41363m[1]);
    }

    private final g0 E(n nVar) {
        boolean z10;
        g0 o10 = this.f41364b.g().o(nVar.getType(), cm.b.b(q1.COMMON, false, false, (f1) null, 7, (Object) null));
        if ((ml.h.s0(o10) || ml.h.v0(o10)) && F(nVar) && nVar.M()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return r1.n(o10);
        }
        return o10;
    }

    private final boolean F(n nVar) {
        return nVar.isFinal() && nVar.d();
    }

    /* access modifiers changed from: private */
    public final u0 J(n nVar) {
        c0 u10 = u(nVar);
        u10.T0((d0) null, (w0) null, (w) null, (w) null);
        u10.Z0(E(nVar), r.j(), z(), (x0) null, r.j());
        if (pm.e.K(u10, u10.getType())) {
            u10.J0(new l(this, nVar, u10));
        }
        this.f41364b.a().h().a(nVar, u10);
        return u10;
    }

    /* access modifiers changed from: private */
    public final void L(Set<z0> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T next : set) {
            String c10 = x.c((z0) next, false, false, 2, (Object) null);
            Object obj = linkedHashMap.get(c10);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(c10, obj);
            }
            ((List) obj).add(next);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection a10 = pm.m.a(list, m.f41398l);
                set.removeAll(list);
                set.addAll(a10);
            }
        }
    }

    private final c0 u(n nVar) {
        return zl.f.d1(C(), am.e.a(this.f41364b, nVar), pl.e0.FINAL, j0.d(nVar.getVisibility()), !nVar.isFinal(), nVar.getName(), this.f41364b.a().t().a(nVar), F(nVar));
    }

    private final Set<nm.f> x() {
        return (Set) bn.m.a(this.f41373k, this, f41363m[2]);
    }

    /* access modifiers changed from: protected */
    public final j B() {
        return this.f41365c;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract pl.m C();

    /* access modifiers changed from: protected */
    public boolean G(@NotNull zl.e eVar) {
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract a H(@NotNull r rVar, @NotNull List<? extends f1> list, @NotNull g0 g0Var, @NotNull List<? extends j1> list2);

    /* access modifiers changed from: protected */
    @NotNull
    public final zl.e I(@NotNull r rVar) {
        boolean z10;
        x0 x0Var;
        Map map;
        r rVar2 = rVar;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g a10 = am.e.a(this.f41364b, rVar2);
        pl.m C = C();
        nm.f name = rVar.getName();
        dm.a a11 = this.f41364b.a().t().a(rVar2);
        if (((b) this.f41367e.invoke()).f(rVar.getName()) == null || !rVar.h().isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        zl.e n12 = zl.e.n1(C, a10, name, a11, z10);
        am.g f10 = am.a.f(this.f41364b, n12, rVar, 0, 4, (Object) null);
        List<y> typeParameters = rVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(s.u(typeParameters, 10));
        for (y a12 : typeParameters) {
            arrayList.add(f10.f().a(a12));
        }
        b K = K(f10, n12, rVar.h());
        a H = H(rVar2, arrayList, q(rVar2, f10), K.a());
        g0 c10 = H.c();
        if (c10 != null) {
            x0Var = pm.d.i(n12, c10, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b());
        } else {
            x0Var = null;
        }
        x0 x0Var2 = x0Var;
        x0 z11 = z();
        List j10 = r.j();
        List<f1> e10 = H.e();
        List<j1> f11 = H.f();
        g0 d10 = H.d();
        pl.e0 a13 = pl.e0.Companion.a(false, rVar.isAbstract(), !rVar.isFinal());
        u d11 = j0.d(rVar.getVisibility());
        if (H.c() != null) {
            map = m0.f(sk.y.a(zl.e.G, z.h0(K.a())));
        } else {
            map = n0.i();
        }
        Map map2 = map;
        zl.e eVar = n12;
        n12.m1(x0Var2, z11, j10, e10, f11, d10, a13, d11, map2);
        eVar.q1(H.b(), K.b());
        if (!H.a().isEmpty()) {
            f10.a().s().a(eVar, H.a());
        }
        return eVar;
    }

    /* JADX WARNING: type inference failed for: r5v6, types: [em.x] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final bm.j.b K(@org.jetbrains.annotations.NotNull am.g r19, @org.jetbrains.annotations.NotNull pl.y r20, @org.jetbrains.annotations.NotNull java.util.List<? extends em.b0> r21) {
        /*
            r18 = this;
            java.lang.Iterable r0 = kotlin.collections.z.Z0(r21)
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L_0x0014:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0111
            java.lang.Object r3 = r0.next()
            kotlin.collections.IndexedValue r3 = (kotlin.collections.IndexedValue) r3
            int r7 = r3.a()
            java.lang.Object r3 = r3.b()
            em.b0 r3 = (em.b0) r3
            r15 = r19
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r8 = am.e.a(r15, r3)
            kotlin.reflect.jvm.internal.impl.types.q1 r9 = kotlin.reflect.jvm.internal.impl.types.q1.COMMON
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 7
            r14 = 0
            cm.a r4 = cm.b.b(r9, r10, r11, r12, r13, r14)
            boolean r5 = r3.b()
            r6 = 0
            r9 = 1
            if (r5 == 0) goto L_0x0080
            em.x r5 = r3.getType()
            boolean r10 = r5 instanceof em.f
            if (r10 == 0) goto L_0x004e
            r6 = r5
            em.f r6 = (em.f) r6
        L_0x004e:
            if (r6 == 0) goto L_0x0069
            cm.d r5 = r19.g()
            kotlin.reflect.jvm.internal.impl.types.g0 r4 = r5.k(r6, r4, r9)
            pl.h0 r5 = r19.d()
            ml.h r5 = r5.l()
            kotlin.reflect.jvm.internal.impl.types.g0 r5 = r5.k(r4)
            kotlin.Pair r4 = sk.y.a(r4, r5)
            goto L_0x0090
        L_0x0069:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Vararg parameter should be an array: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0080:
            cm.d r5 = r19.g()
            em.x r10 = r3.getType()
            kotlin.reflect.jvm.internal.impl.types.g0 r4 = r5.o(r10, r4)
            kotlin.Pair r4 = sk.y.a(r4, r6)
        L_0x0090:
            java.lang.Object r5 = r4.a()
            r10 = r5
            kotlin.reflect.jvm.internal.impl.types.g0 r10 = (kotlin.reflect.jvm.internal.impl.types.g0) r10
            java.lang.Object r4 = r4.b()
            r14 = r4
            kotlin.reflect.jvm.internal.impl.types.g0 r14 = (kotlin.reflect.jvm.internal.impl.types.g0) r14
            nm.f r4 = r20.getName()
            java.lang.String r4 = r4.c()
            java.lang.String r5 = "equals"
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
            if (r4 == 0) goto L_0x00cd
            int r4 = r21.size()
            if (r4 != r9) goto L_0x00cd
            pl.h0 r4 = r19.d()
            ml.h r4 = r4.l()
            kotlin.reflect.jvm.internal.impl.types.o0 r4 = r4.I()
            boolean r4 = kotlin.jvm.internal.Intrinsics.a(r4, r10)
            if (r4 == 0) goto L_0x00cd
            java.lang.String r4 = "other"
            nm.f r4 = nm.f.m(r4)
            goto L_0x00eb
        L_0x00cd:
            nm.f r4 = r3.getName()
            if (r4 != 0) goto L_0x00d4
            r2 = 1
        L_0x00d4:
            if (r4 != 0) goto L_0x00eb
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 112(0x70, float:1.57E-43)
            r4.append(r5)
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            nm.f r4 = nm.f.m(r4)
        L_0x00eb:
            r9 = r4
            rl.l0 r13 = new rl.l0
            r6 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            am.b r4 = r19.a()
            dm.b r4 = r4.t()
            dm.a r3 = r4.a(r3)
            r4 = r13
            r5 = r20
            r17 = r13
            r13 = r16
            r15 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r3 = r17
            r1.add(r3)
            goto L_0x0014
        L_0x0111:
            java.util.List r0 = kotlin.collections.z.T0(r1)
            bm.j$b r1 = new bm.j$b
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: bm.j.K(am.g, pl.y, java.util.List):bm.j$b");
    }

    @NotNull
    public Set<nm.f> a() {
        return A();
    }

    @NotNull
    public Collection<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        if (!a().contains(fVar)) {
            return r.j();
        }
        return this.f41370h.invoke(fVar);
    }

    @NotNull
    public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        if (!d().contains(fVar)) {
            return r.j();
        }
        return this.f41374l.invoke(fVar);
    }

    @NotNull
    public Set<nm.f> d() {
        return D();
    }

    @NotNull
    public Set<nm.f> f() {
        return x();
    }

    @NotNull
    public Collection<pl.m> g(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        return (Collection) this.f41366d.invoke();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Set<nm.f> l(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super nm.f, Boolean> function1);

    /* access modifiers changed from: protected */
    @NotNull
    public final List<pl.m> m(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        wl.d dVar2 = wl.d.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.c())) {
            for (nm.f next : l(dVar, function1)) {
                if (function1.invoke(next).booleanValue()) {
                    jn.a.a(linkedHashSet, e(next, dVar2));
                }
            }
        }
        if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.d()) && !dVar.l().contains(c.a.f42870a)) {
            for (nm.f next2 : n(dVar, function1)) {
                if (function1.invoke(next2).booleanValue()) {
                    linkedHashSet.addAll(b(next2, dVar2));
                }
            }
        }
        if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.i()) && !dVar.l().contains(c.a.f42870a)) {
            for (nm.f next3 : t(dVar, function1)) {
                if (function1.invoke(next3).booleanValue()) {
                    linkedHashSet.addAll(c(next3, dVar2));
                }
            }
        }
        return z.T0(linkedHashSet);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Set<nm.f> n(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super nm.f, Boolean> function1);

    /* access modifiers changed from: protected */
    public void o(@NotNull Collection<z0> collection, @NotNull nm.f fVar) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract b p();

    /* access modifiers changed from: protected */
    @NotNull
    public final g0 q(@NotNull r rVar, @NotNull am.g gVar) {
        return gVar.g().o(rVar.getReturnType(), cm.b.b(q1.COMMON, rVar.N().o(), false, (f1) null, 6, (Object) null));
    }

    /* access modifiers changed from: protected */
    public abstract void r(@NotNull Collection<z0> collection, @NotNull nm.f fVar);

    /* access modifiers changed from: protected */
    public abstract void s(@NotNull nm.f fVar, @NotNull Collection<u0> collection);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Set<nm.f> t(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super nm.f, Boolean> function1);

    @NotNull
    public String toString() {
        return "Lazy scope for " + C();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final bn.i<Collection<pl.m>> v() {
        return this.f41366d;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final am.g w() {
        return this.f41364b;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final bn.i<b> y() {
        return this.f41367e;
    }

    /* access modifiers changed from: protected */
    public abstract x0 z();

    public j(@NotNull am.g gVar, j jVar) {
        this.f41364b = gVar;
        this.f41365c = jVar;
        this.f41366d = gVar.e().b(new c(this), r.j());
        this.f41367e = gVar.e().c(new g(this));
        this.f41368f = gVar.e().i(new f(this));
        this.f41369g = gVar.e().g(new e(this));
        this.f41370h = gVar.e().i(new i(this));
        this.f41371i = gVar.e().c(new h(this));
        this.f41372j = gVar.e().c(new k(this));
        this.f41373k = gVar.e().c(new d(this));
        this.f41374l = gVar.e().i(new C0739j(this));
    }
}
