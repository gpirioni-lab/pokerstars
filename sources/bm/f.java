package bm;

import bn.i;
import com.urbanairship.json.matchers.ExactValueMatcher;
import em.j;
import em.x;
import em.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.h;
import ol.l;
import org.jetbrains.annotations.NotNull;
import pl.d1;
import pl.e0;
import pl.f1;
import pl.g1;
import pl.h1;
import pl.k0;
import pl.n1;
import pl.u;
import pl.y0;
import rl.g;
import rm.v;
import sk.m;
import xl.b0;
import xl.j0;
import xl.s;
import ym.q;

public final class f extends g implements zl.c {
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final a f41291y = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private static final Set<String> f41292z = t0.i(ExactValueMatcher.EQUALS_VALUE_KEY, "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final am.g f41293i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final em.g f41294j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final pl.e f41295k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final am.g f41296l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final m f41297m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final pl.f f41298n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final e0 f41299o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final n1 f41300p;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f41301q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final b f41302r;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final g f41303s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final y0<g> f41304t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.resolve.scopes.f f41305u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final l f41306v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g f41307w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final i<List<f1>> f41308x;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final class b extends kotlin.reflect.jvm.internal.impl.types.b {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final i<List<f1>> f41309d;

        static final class a extends t implements Function0<List<? extends f1>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ f f41311l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(f fVar) {
                super(0);
                this.f41311l = fVar;
            }

            @NotNull
            public final List<f1> invoke() {
                return g1.d(this.f41311l);
            }
        }

        public b() {
            super(f.this.f41296l.e());
            this.f41309d = f.this.f41296l.e().c(new a(f.this));
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
            if (r3 != false) goto L_0x001d;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final kotlin.reflect.jvm.internal.impl.types.g0 w() {
            /*
                r8 = this;
                nm.c r0 = r8.x()
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L_0x001c
                boolean r3 = r0.d()
                if (r3 != 0) goto L_0x0018
                nm.f r3 = ml.k.f43919u
                boolean r3 = r0.i(r3)
                if (r3 == 0) goto L_0x0018
                r3 = 1
                goto L_0x0019
            L_0x0018:
                r3 = 0
            L_0x0019:
                if (r3 == 0) goto L_0x001c
                goto L_0x001d
            L_0x001c:
                r0 = r2
            L_0x001d:
                if (r0 != 0) goto L_0x002e
                xl.m r3 = xl.m.f46845a
                bm.f r4 = bm.f.this
                nm.c r4 = tm.c.l(r4)
                nm.c r3 = r3.b(r4)
                if (r3 != 0) goto L_0x002f
                return r2
            L_0x002e:
                r3 = r0
            L_0x002f:
                bm.f r4 = bm.f.this
                am.g r4 = r4.f41296l
                pl.h0 r4 = r4.d()
                wl.d r5 = wl.d.FROM_JAVA_LOADER
                pl.e r3 = tm.c.v(r4, r3, r5)
                if (r3 != 0) goto L_0x0042
                return r2
            L_0x0042:
                kotlin.reflect.jvm.internal.impl.types.f1 r4 = r3.i()
                java.util.List r4 = r4.getParameters()
                int r4 = r4.size()
                bm.f r5 = bm.f.this
                kotlin.reflect.jvm.internal.impl.types.f1 r5 = r5.i()
                java.util.List r5 = r5.getParameters()
                int r6 = r5.size()
                r7 = 10
                if (r6 != r4) goto L_0x0088
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = kotlin.collections.s.u(r5, r7)
                r0.<init>(r1)
                java.util.Iterator r1 = r5.iterator()
            L_0x006d:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x00c2
                java.lang.Object r2 = r1.next()
                pl.f1 r2 = (pl.f1) r2
                kotlin.reflect.jvm.internal.impl.types.l1 r4 = new kotlin.reflect.jvm.internal.impl.types.l1
                kotlin.reflect.jvm.internal.impl.types.v1 r5 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT
                kotlin.reflect.jvm.internal.impl.types.o0 r2 = r2.n()
                r4.<init>(r5, r2)
                r0.add(r4)
                goto L_0x006d
            L_0x0088:
                if (r6 != r1) goto L_0x00cd
                if (r4 <= r1) goto L_0x00cd
                if (r0 != 0) goto L_0x00cd
                kotlin.reflect.jvm.internal.impl.types.l1 r0 = new kotlin.reflect.jvm.internal.impl.types.l1
                kotlin.reflect.jvm.internal.impl.types.v1 r2 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT
                java.lang.Object r5 = kotlin.collections.z.H0(r5)
                pl.f1 r5 = (pl.f1) r5
                kotlin.reflect.jvm.internal.impl.types.o0 r5 = r5.n()
                r0.<init>(r2, r5)
                kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
                r2.<init>(r1, r4)
                java.util.ArrayList r1 = new java.util.ArrayList
                int r4 = kotlin.collections.s.u(r2, r7)
                r1.<init>(r4)
                java.util.Iterator r2 = r2.iterator()
            L_0x00b1:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L_0x00c1
                r4 = r2
                kotlin.collections.h0 r4 = (kotlin.collections.h0) r4
                r4.nextInt()
                r1.add(r0)
                goto L_0x00b1
            L_0x00c1:
                r0 = r1
            L_0x00c2:
                kotlin.reflect.jvm.internal.impl.types.b1$a r1 = kotlin.reflect.jvm.internal.impl.types.b1.f42936b
                kotlin.reflect.jvm.internal.impl.types.b1 r1 = r1.h()
                kotlin.reflect.jvm.internal.impl.types.o0 r0 = kotlin.reflect.jvm.internal.impl.types.h0.g(r1, r3, r0)
                return r0
            L_0x00cd:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: bm.f.b.w():kotlin.reflect.jvm.internal.impl.types.g0");
        }

        private final nm.c x() {
            v vVar;
            String str;
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.c a10 = f.this.getAnnotations().a(b0.f46773q);
            if (a10 == null) {
                return null;
            }
            Object I0 = z.I0(a10.a().values());
            if (I0 instanceof v) {
                vVar = (v) I0;
            } else {
                vVar = null;
            }
            if (vVar == null || (str = (String) vVar.b()) == null || !nm.e.e(str)) {
                return null;
            }
            return new nm.c(str);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public Collection<g0> g() {
            Object obj;
            Collection<j> i10 = f.this.N0().i();
            ArrayList arrayList = new ArrayList(i10.size());
            ArrayList<x> arrayList2 = new ArrayList<>(0);
            g0 w10 = w();
            Iterator<j> it = i10.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                j next = it.next();
                g0 h10 = f.this.f41296l.a().r().h(f.this.f41296l.g().o(next, cm.b.b(q1.SUPERTYPE, false, false, (f1) null, 7, (Object) null)), f.this.f41296l);
                if (h10.K0().n() instanceof k0.b) {
                    arrayList2.add(next);
                }
                kotlin.reflect.jvm.internal.impl.types.f1 K0 = h10.K0();
                if (w10 != null) {
                    obj = w10.K0();
                }
                if (!Intrinsics.a(K0, obj) && !h.b0(h10)) {
                    arrayList.add(h10);
                }
            }
            pl.e I0 = f.this.f41295k;
            if (I0 != null) {
                obj = l.a(I0, f.this).c().p(I0.n(), v1.INVARIANT);
            }
            jn.a.a(arrayList, obj);
            jn.a.a(arrayList, w10);
            if (!arrayList2.isEmpty()) {
                q c10 = f.this.f41296l.a().c();
                pl.e v10 = n();
                ArrayList arrayList3 = new ArrayList(s.u(arrayList2, 10));
                for (x xVar : arrayList2) {
                    arrayList3.add(((j) xVar).D());
                }
                c10.b(v10, arrayList3);
            }
            if (!arrayList.isEmpty()) {
                return z.T0(arrayList);
            }
            return q.e(f.this.f41296l.d().l().i());
        }

        @NotNull
        public List<f1> getParameters() {
            return (List) this.f41309d.invoke();
        }

        public boolean o() {
            return true;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public d1 p() {
            return f.this.f41296l.a().v();
        }

        @NotNull
        public String toString() {
            return f.this.getName().c();
        }

        @NotNull
        /* renamed from: v */
        public pl.e n() {
            return f.this;
        }
    }

    static final class c extends t implements Function0<List<? extends f1>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f41312l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(f fVar) {
            super(0);
            this.f41312l = fVar;
        }

        @NotNull
        public final List<f1> invoke() {
            List<y> typeParameters = this.f41312l.N0().getTypeParameters();
            f fVar = this.f41312l;
            ArrayList arrayList = new ArrayList(s.u(typeParameters, 10));
            for (y yVar : typeParameters) {
                f1 a10 = fVar.f41296l.f().a(yVar);
                if (a10 != null) {
                    arrayList.add(a10);
                } else {
                    throw new AssertionError("Parameter " + yVar + " surely belongs to class " + fVar.N0() + ", so it must be resolved");
                }
            }
            return arrayList;
        }
    }

    public static final class d<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.a(tm.c.l((pl.e) t10).b(), tm.c.l((pl.e) t11).b());
        }
    }

    static final class e extends t implements Function0<List<? extends em.a>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f41313l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(f fVar) {
            super(0);
            this.f41313l = fVar;
        }

        public final List<em.a> invoke() {
            nm.b k10 = tm.c.k(this.f41313l);
            if (k10 != null) {
                return this.f41313l.P0().a().f().a(k10);
            }
            return null;
        }
    }

    /* renamed from: bm.f$f  reason: collision with other inner class name */
    static final class C0736f extends t implements Function1<kotlin.reflect.jvm.internal.impl.types.checker.g, g> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f41314l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0736f(f fVar) {
            super(1);
            this.f41314l = fVar;
        }

        @NotNull
        /* renamed from: a */
        public final g invoke(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            boolean z10;
            am.g J0 = this.f41314l.f41296l;
            f fVar = this.f41314l;
            em.g N0 = fVar.N0();
            if (this.f41314l.f41295k != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new g(J0, fVar, N0, z10, this.f41314l.f41303s);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(am.g gVar, pl.m mVar, em.g gVar2, pl.e eVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, mVar, gVar2, (i10 & 8) != 0 ? null : eVar);
    }

    public pl.d C() {
        return null;
    }

    public boolean F0() {
        return false;
    }

    @NotNull
    public final f L0(@NotNull yl.g gVar, pl.e eVar) {
        am.g gVar2 = this.f41296l;
        return new f(am.a.i(gVar2, gVar2.a().x(gVar)), b(), this.f41294j, eVar);
    }

    @NotNull
    /* renamed from: M0 */
    public List<pl.d> j() {
        return (List) this.f41303s.x0().invoke();
    }

    @NotNull
    public final em.g N0() {
        return this.f41294j;
    }

    public final List<em.a> O0() {
        return (List) this.f41297m.getValue();
    }

    @NotNull
    public final am.g P0() {
        return this.f41293i;
    }

    @NotNull
    /* renamed from: Q0 */
    public g U() {
        return (g) super.U();
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h R() {
        return this.f41305u;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: R0 */
    public g i0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return this.f41304t.c(gVar);
    }

    public h1<o0> S() {
        return null;
    }

    public boolean V() {
        return false;
    }

    public boolean Y() {
        return false;
    }

    public boolean c0() {
        return false;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.g getAnnotations() {
        return this.f41307w;
    }

    @NotNull
    public pl.f getKind() {
        return this.f41298n;
    }

    @NotNull
    public u getVisibility() {
        if (!Intrinsics.a(this.f41300p, pl.t.f45534a) || this.f41294j.l() != null) {
            return j0.d(this.f41300p);
        }
        return s.f46855a;
    }

    public boolean h0() {
        return false;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.types.f1 i() {
        return this.f41302r;
    }

    public boolean isInline() {
        return false;
    }

    public boolean k0() {
        return false;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h l0() {
        return this.f41306v;
    }

    public pl.e m0() {
        return null;
    }

    @NotNull
    public List<f1> o() {
        return (List) this.f41308x.invoke();
    }

    @NotNull
    public e0 q() {
        return this.f41299o;
    }

    @NotNull
    public String toString() {
        return "Lazy Java class " + tm.c.m(this);
    }

    @NotNull
    public Collection<pl.e> x() {
        pl.e eVar;
        if (this.f41299o != e0.SEALED) {
            return r.j();
        }
        cm.a b10 = cm.b.b(q1.COMMON, false, false, (f1) null, 7, (Object) null);
        Collection<j> B = this.f41294j.B();
        ArrayList arrayList = new ArrayList();
        for (j o10 : B) {
            pl.h n10 = this.f41296l.g().o(o10, b10).K0().n();
            if (n10 instanceof pl.e) {
                eVar = (pl.e) n10;
            } else {
                eVar = null;
            }
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        return z.L0(arrayList, new d());
    }

    public boolean y() {
        return this.f41301q;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(@NotNull am.g gVar, @NotNull pl.m mVar, @NotNull em.g gVar2, pl.e eVar) {
        super(gVar.e(), mVar, gVar2.getName(), gVar.a().t().a(gVar2), false);
        pl.f fVar;
        e0 e0Var;
        pl.e eVar2 = eVar;
        am.g gVar3 = gVar;
        this.f41293i = gVar3;
        this.f41294j = gVar2;
        this.f41295k = eVar2;
        am.g d10 = am.a.d(gVar3, this, gVar2, 0, 4, (Object) null);
        this.f41296l = d10;
        d10.a().h().b(gVar2, this);
        gVar2.J();
        this.f41297m = o.a(new e(this));
        if (gVar2.o()) {
            fVar = pl.f.ANNOTATION_CLASS;
        } else if (gVar2.I()) {
            fVar = pl.f.INTERFACE;
        } else if (gVar2.v()) {
            fVar = pl.f.ENUM_CLASS;
        } else {
            fVar = pl.f.CLASS;
        }
        this.f41298n = fVar;
        if (gVar2.o() || gVar2.v()) {
            e0Var = e0.FINAL;
        } else {
            e0Var = e0.Companion.a(gVar2.x(), gVar2.x() || gVar2.isAbstract() || gVar2.I(), !gVar2.isFinal());
        }
        this.f41299o = e0Var;
        this.f41300p = gVar2.getVisibility();
        this.f41301q = gVar2.l() != null && !gVar2.d();
        this.f41302r = new b();
        g gVar4 = new g(d10, this, gVar2, eVar2 != null, (g) null, 16, (DefaultConstructorMarker) null);
        this.f41303s = gVar4;
        this.f41304t = y0.f45554e.a(this, d10.e(), d10.a().k().c(), new C0736f(this));
        this.f41305u = new kotlin.reflect.jvm.internal.impl.resolve.scopes.f(gVar4);
        this.f41306v = new l(d10, gVar2, this);
        this.f41307w = am.e.a(d10, gVar2);
        this.f41308x = d10.e().c(new c(this));
    }
}
