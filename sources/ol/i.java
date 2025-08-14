package ol;

import bn.m;
import bn.n;
import gm.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import jn.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.j0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.l;
import ol.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.h0;
import pl.j1;
import pl.k0;
import pl.s;
import pl.x;
import pl.y;
import pl.z0;
import pm.k;
import rl.z;

public final class i implements ql.a, ql.c {

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f44336h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final h0 f44337a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final d f44338b = d.f44310a;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final bn.i f44339c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final g0 f44340d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final bn.i f44341e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final bn.a<nm.c, pl.e> f44342f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final bn.i f44343g;

    private enum a {
        HIDDEN,
        VISIBLE,
        NOT_CONSIDERED,
        DROP
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f44344a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                ol.i$a[] r0 = ol.i.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ol.i$a r1 = ol.i.a.HIDDEN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ol.i$a r1 = ol.i.a.NOT_CONSIDERED     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ol.i$a r1 = ol.i.a.DROP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                ol.i$a r1 = ol.i.a.VISIBLE     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f44344a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ol.i.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function0<o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f44345l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ n f44346m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(i iVar, n nVar) {
            super(0);
            this.f44345l = iVar;
            this.f44346m = nVar;
        }

        @NotNull
        /* renamed from: b */
        public final o0 invoke() {
            return x.c(this.f44345l.u().a(), e.f44311d.a(), new k0(this.f44346m, this.f44345l.u().a())).n();
        }
    }

    public static final class d extends z {
        d(h0 h0Var, nm.c cVar) {
            super(h0Var, cVar);
        }

        @NotNull
        /* renamed from: H0 */
        public h.b m() {
            return h.b.f42914b;
        }
    }

    static final class e extends t implements Function0<g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f44347l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(i iVar) {
            super(0);
            this.f44347l = iVar;
        }

        @NotNull
        public final g0 invoke() {
            return this.f44347l.f44337a.l().i();
        }
    }

    static final class f extends t implements Function0<pl.e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ bm.f f44348l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ pl.e f44349m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(bm.f fVar, pl.e eVar) {
            super(0);
            this.f44348l = fVar;
            this.f44349m = eVar;
        }

        @NotNull
        /* renamed from: b */
        public final pl.e invoke() {
            return this.f44348l.L0(yl.g.f46928a, this.f44349m);
        }
    }

    static final class g extends t implements Function1<kotlin.reflect.jvm.internal.impl.resolve.scopes.h, Collection<? extends z0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ nm.f f44350l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(nm.f fVar) {
            super(1);
            this.f44350l = fVar;
        }

        @NotNull
        /* renamed from: a */
        public final Collection<z0> invoke(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar) {
            return hVar.b(this.f44350l, wl.d.FROM_BUILTINS);
        }
    }

    public static final class h extends b.C0770b<pl.e, a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f44351a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m0<a> f44352b;

        h(String str, m0<a> m0Var) {
            this.f44351a = str;
            this.f44352b = m0Var;
        }

        /* renamed from: d */
        public boolean c(@NotNull pl.e eVar) {
            String a10 = w.a(gm.z.f41716a, eVar, this.f44351a);
            k kVar = k.f44356a;
            if (kVar.e().contains(a10)) {
                this.f44352b.f39149a = a.HIDDEN;
            } else if (kVar.h().contains(a10)) {
                this.f44352b.f39149a = a.VISIBLE;
            } else if (kVar.c().contains(a10)) {
                this.f44352b.f39149a = a.DROP;
            }
            if (this.f44352b.f39149a == null) {
                return true;
            }
            return false;
        }

        @NotNull
        /* renamed from: e */
        public a a() {
            a aVar = (a) this.f44352b.f39149a;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }
    }

    /* renamed from: ol.i$i  reason: collision with other inner class name */
    static final class C0824i extends t implements Function1<pl.b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f44353l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0824i(i iVar) {
            super(1);
            this.f44353l = iVar;
        }

        /* renamed from: a */
        public final Boolean invoke(pl.b bVar) {
            boolean z10;
            if (bVar.getKind() != b.a.DECLARATION || !this.f44353l.f44338b.c((pl.e) bVar.b())) {
                z10 = false;
            } else {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    static final class j extends t implements Function0<kotlin.reflect.jvm.internal.impl.descriptors.annotations.g> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f44354l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(i iVar) {
            super(0);
            this.f44354l = iVar;
        }

        @NotNull
        /* renamed from: b */
        public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g invoke() {
            return kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.a(q.e(kotlin.reflect.jvm.internal.impl.descriptors.annotations.f.b(this.f44354l.f44337a.l(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", (String) null, (String) null, 6, (Object) null)));
        }
    }

    static {
        Class<i> cls = i.class;
        f44336h = new l[]{n0.j(new e0(n0.b(cls), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), n0.j(new e0(n0.b(cls), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), n0.j(new e0(n0.b(cls), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};
    }

    public i(@NotNull h0 h0Var, @NotNull n nVar, @NotNull Function0<f.b> function0) {
        this.f44337a = h0Var;
        this.f44339c = nVar.c(function0);
        this.f44340d = l(nVar);
        this.f44341e = nVar.c(new c(this, nVar));
        this.f44342f = nVar.a();
        this.f44343g = nVar.c(new j(this));
    }

    private final z0 k(an.d dVar, z0 z0Var) {
        y.a<? extends z0> s10 = z0Var.s();
        s10.p(dVar);
        s10.d(pl.t.f45538e);
        s10.o(dVar.n());
        s10.n(dVar.G0());
        return (z0) s10.build();
    }

    private final g0 l(n nVar) {
        rl.h hVar = new rl.h(new d(this.f44337a, new nm.c("java.io")), nm.f.m("Serializable"), pl.e0.ABSTRACT, pl.f.INTERFACE, q.e(new j0(nVar, new e(this))), a1.f45488a, false, nVar);
        hVar.I0(h.b.f42914b, t0.e(), (pl.d) null);
        return hVar.n();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00dc, code lost:
        if (v(r3, r9) != false) goto L_0x0092;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.Collection<pl.z0> m(pl.e r9, kotlin.jvm.functions.Function1<? super kotlin.reflect.jvm.internal.impl.resolve.scopes.h, ? extends java.util.Collection<? extends pl.z0>> r10) {
        /*
            r8 = this;
            bm.f r0 = r8.q(r9)
            if (r0 != 0) goto L_0x000b
            java.util.List r9 = kotlin.collections.r.j()
            return r9
        L_0x000b:
            ol.d r1 = r8.f44338b
            nm.c r2 = tm.c.l(r0)
            ol.b$a r3 = ol.b.f44288h
            ml.h r3 = r3.a()
            java.util.Collection r1 = r1.g(r2, r3)
            java.lang.Object r2 = kotlin.collections.z.u0(r1)
            pl.e r2 = (pl.e) r2
            if (r2 != 0) goto L_0x0028
            java.util.List r9 = kotlin.collections.r.j()
            return r9
        L_0x0028:
            jn.g$b r3 = jn.g.f42420c
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.s.u(r1, r5)
            r4.<init>(r5)
            java.util.Iterator r1 = r1.iterator()
        L_0x0039:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x004d
            java.lang.Object r5 = r1.next()
            pl.e r5 = (pl.e) r5
            nm.c r5 = tm.c.l(r5)
            r4.add(r5)
            goto L_0x0039
        L_0x004d:
            jn.g r1 = r3.b(r4)
            ol.d r3 = r8.f44338b
            boolean r9 = r3.c(r9)
            bn.a<nm.c, pl.e> r3 = r8.f44342f
            nm.c r4 = tm.c.l(r0)
            ol.i$f r5 = new ol.i$f
            r5.<init>(r0, r2)
            java.lang.Object r0 = r3.a(r4, r5)
            pl.e r0 = (pl.e) r0
            kotlin.reflect.jvm.internal.impl.resolve.scopes.h r0 = r0.U()
            java.lang.Object r10 = r10.invoke(r0)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
        L_0x007b:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L_0x00e4
            java.lang.Object r2 = r10.next()
            r3 = r2
            pl.z0 r3 = (pl.z0) r3
            pl.b$a r4 = r3.getKind()
            pl.b$a r5 = pl.b.a.DECLARATION
            r6 = 1
            r7 = 0
            if (r4 == r5) goto L_0x0094
        L_0x0092:
            r6 = 0
            goto L_0x00de
        L_0x0094:
            pl.u r4 = r3.getVisibility()
            boolean r4 = r4.d()
            if (r4 != 0) goto L_0x009f
            goto L_0x0092
        L_0x009f:
            boolean r4 = ml.h.k0(r3)
            if (r4 == 0) goto L_0x00a6
            goto L_0x0092
        L_0x00a6:
            java.util.Collection r4 = r3.e()
            boolean r5 = r4 instanceof java.util.Collection
            if (r5 == 0) goto L_0x00b6
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x00b6
        L_0x00b4:
            r4 = 0
            goto L_0x00d5
        L_0x00b6:
            java.util.Iterator r4 = r4.iterator()
        L_0x00ba:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00b4
            java.lang.Object r5 = r4.next()
            pl.y r5 = (pl.y) r5
            pl.m r5 = r5.b()
            nm.c r5 = tm.c.l(r5)
            boolean r5 = r1.contains(r5)
            if (r5 == 0) goto L_0x00ba
            r4 = 1
        L_0x00d5:
            if (r4 == 0) goto L_0x00d8
            goto L_0x0092
        L_0x00d8:
            boolean r3 = r8.v(r3, r9)
            if (r3 != 0) goto L_0x0092
        L_0x00de:
            if (r6 == 0) goto L_0x007b
            r0.add(r2)
            goto L_0x007b
        L_0x00e4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ol.i.m(pl.e, kotlin.jvm.functions.Function1):java.util.Collection");
    }

    private final o0 n() {
        return (o0) m.a(this.f44341e, this, f44336h[1]);
    }

    private static final boolean o(pl.l lVar, o1 o1Var, pl.l lVar2) {
        if (k.x(lVar, lVar2.c(o1Var)) == k.i.a.OVERRIDABLE) {
            return true;
        }
        return false;
    }

    private final bm.f q(pl.e eVar) {
        nm.b n10;
        nm.c b10;
        if (ml.h.a0(eVar) || !ml.h.B0(eVar)) {
            return null;
        }
        nm.d m10 = tm.c.m(eVar);
        if (!m10.f() || (n10 = c.f44290a.n(m10)) == null || (b10 = n10.b()) == null) {
            return null;
        }
        pl.e d10 = s.d(u().a(), b10, wl.d.FROM_BUILTINS);
        if (d10 instanceof bm.f) {
            return (bm.f) d10;
        }
        return null;
    }

    private final a r(y yVar) {
        return (a) jn.b.b(q.e((pl.e) yVar.b()), new h(this), new h(gm.x.c(yVar, false, false, 3, (Object) null), new m0()));
    }

    /* access modifiers changed from: private */
    public static final Iterable s(i iVar, pl.e eVar) {
        pl.h hVar;
        pl.e eVar2;
        Collection<g0> i10 = eVar.i().i();
        ArrayList arrayList = new ArrayList();
        for (g0 K0 : i10) {
            pl.h n10 = K0.K0().n();
            bm.f fVar = null;
            if (n10 != null) {
                hVar = n10.a();
            } else {
                hVar = null;
            }
            if (hVar instanceof pl.e) {
                eVar2 = (pl.e) hVar;
            } else {
                eVar2 = null;
            }
            if (eVar2 != null) {
                fVar = iVar.q(eVar2);
            }
            if (fVar != null) {
                arrayList.add(fVar);
            }
        }
        return arrayList;
    }

    private final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g t() {
        return (kotlin.reflect.jvm.internal.impl.descriptors.annotations.g) m.a(this.f44343g, this, f44336h[2]);
    }

    /* access modifiers changed from: private */
    public final f.b u() {
        return (f.b) m.a(this.f44339c, this, f44336h[0]);
    }

    private final boolean v(z0 z0Var, boolean z10) {
        String c10 = gm.x.c(z0Var, false, false, 3, (Object) null);
        if (z10 ^ k.f44356a.f().contains(w.a(gm.z.f41716a, (pl.e) z0Var.b(), c10))) {
            return true;
        }
        return jn.b.e(q.e(z0Var), g.f44334a, new C0824i(this)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final Iterable w(pl.b bVar) {
        return bVar.a().e();
    }

    private final boolean x(pl.l lVar, pl.e eVar) {
        nm.d dVar;
        if (lVar.h().size() == 1) {
            pl.h n10 = ((j1) z.H0(lVar.h())).getType().K0().n();
            if (n10 != null) {
                dVar = tm.c.m(n10);
            } else {
                dVar = null;
            }
            if (Intrinsics.a(dVar, tm.c.m(eVar))) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public Collection<pl.d> a(@NotNull pl.e eVar) {
        boolean z10;
        if (eVar.getKind() != pl.f.CLASS || !u().b()) {
            return r.j();
        }
        bm.f q10 = q(eVar);
        if (q10 == null) {
            return r.j();
        }
        pl.e f10 = d.f(this.f44338b, tm.c.l(q10), b.f44288h.a(), (Integer) null, 4, (Object) null);
        if (f10 == null) {
            return r.j();
        }
        o1 c10 = l.a(f10, q10).c();
        List<pl.d> M0 = q10.j();
        ArrayList<pl.d> arrayList = new ArrayList<>();
        Iterator<T> it = M0.iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            pl.d dVar = (pl.d) next;
            if (dVar.getVisibility().d()) {
                Collection<pl.d> j10 = f10.j();
                if (!(j10 instanceof Collection) || !j10.isEmpty()) {
                    Iterator<T> it2 = j10.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (o((pl.d) it2.next(), c10, dVar)) {
                                z10 = false;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (z10 && !x(dVar, eVar) && !ml.h.k0(dVar) && !k.f44356a.d().contains(w.a(gm.z.f41716a, q10, gm.x.c(dVar, false, false, 3, (Object) null)))) {
                        z11 = true;
                    }
                }
                z10 = true;
                z11 = true;
            }
            if (z11) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
        for (pl.d dVar2 : arrayList) {
            y.a<? extends y> s10 = dVar2.s();
            s10.p(eVar);
            s10.o(eVar.n());
            s10.m();
            s10.i(c10.j());
            if (!k.f44356a.g().contains(w.a(gm.z.f41716a, q10, gm.x.c(dVar2, false, false, 3, (Object) null)))) {
                s10.s(t());
            }
            arrayList2.add((pl.d) s10.build());
        }
        return arrayList2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00e3, code lost:
        if (r2 != 3) goto L_0x00f8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x009f A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Collection<pl.z0> c(@org.jetbrains.annotations.NotNull nm.f r7, @org.jetbrains.annotations.NotNull pl.e r8) {
        /*
            r6 = this;
            ol.a$a r0 = ol.a.f44286e
            nm.f r0 = r0.a()
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r7, r0)
            r1 = 1
            if (r0 == 0) goto L_0x007e
            boolean r0 = r8 instanceof an.d
            if (r0 == 0) goto L_0x007e
            boolean r0 = ml.h.e0(r8)
            if (r0 == 0) goto L_0x007e
            an.d r8 = (an.d) r8
            im.c r0 = r8.Y0()
            java.util.List r0 = r0.C0()
            boolean r2 = r0 instanceof java.util.Collection
            r3 = 0
            if (r2 == 0) goto L_0x002e
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x002e
        L_0x002c:
            r1 = 0
            goto L_0x005a
        L_0x002e:
            java.util.Iterator r0 = r0.iterator()
        L_0x0032:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002c
            java.lang.Object r2 = r0.next()
            im.i r2 = (im.i) r2
            ym.m r4 = r8.X0()
            km.c r4 = r4.g()
            int r2 = r2.Y()
            nm.f r2 = ym.w.b(r4, r2)
            ol.a$a r4 = ol.a.f44286e
            nm.f r4 = r4.a()
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r4)
            if (r2 == 0) goto L_0x0032
        L_0x005a:
            if (r1 == 0) goto L_0x0061
            java.util.List r7 = kotlin.collections.r.j()
            return r7
        L_0x0061:
            kotlin.reflect.jvm.internal.impl.types.o0 r0 = r6.n()
            kotlin.reflect.jvm.internal.impl.resolve.scopes.h r0 = r0.m()
            wl.d r1 = wl.d.FROM_BUILTINS
            java.util.Collection r7 = r0.b(r7, r1)
            java.lang.Object r7 = kotlin.collections.z.G0(r7)
            pl.z0 r7 = (pl.z0) r7
            pl.z0 r7 = r6.k(r8, r7)
            java.util.List r7 = kotlin.collections.q.e(r7)
            return r7
        L_0x007e:
            ol.f$b r0 = r6.u()
            boolean r0 = r0.b()
            if (r0 != 0) goto L_0x008d
            java.util.List r7 = kotlin.collections.r.j()
            return r7
        L_0x008d:
            ol.i$g r0 = new ol.i$g
            r0.<init>(r7)
            java.util.Collection r7 = r6.m(r8, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x009f:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L_0x0105
            java.lang.Object r2 = r7.next()
            pl.z0 r2 = (pl.z0) r2
            pl.m r3 = r2.b()
            pl.e r3 = (pl.e) r3
            kotlin.reflect.jvm.internal.impl.types.g1 r3 = ol.l.a(r3, r8)
            kotlin.reflect.jvm.internal.impl.types.o1 r3 = r3.c()
            pl.y r3 = r2.c(r3)
            pl.z0 r3 = (pl.z0) r3
            pl.y$a r3 = r3.s()
            r3.p(r8)
            pl.x0 r4 = r8.G0()
            r3.n(r4)
            r3.m()
            ol.i$a r2 = r6.r(r2)
            int[] r4 = ol.i.b.f44344a
            int r2 = r2.ordinal()
            r2 = r4[r2]
            r4 = 0
            if (r2 == r1) goto L_0x00ee
            r5 = 2
            if (r2 == r5) goto L_0x00e6
            r5 = 3
            if (r2 == r5) goto L_0x00ff
            goto L_0x00f8
        L_0x00e6:
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r2 = r6.t()
            r3.s(r2)
            goto L_0x00f8
        L_0x00ee:
            boolean r2 = pl.f0.a(r8)
            if (r2 == 0) goto L_0x00f5
            goto L_0x00ff
        L_0x00f5:
            r3.e()
        L_0x00f8:
            pl.y r2 = r3.build()
            r4 = r2
            pl.z0 r4 = (pl.z0) r4
        L_0x00ff:
            if (r4 == 0) goto L_0x009f
            r0.add(r4)
            goto L_0x009f
        L_0x0105:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ol.i.c(nm.f, pl.e):java.util.Collection");
    }

    @NotNull
    public Collection<g0> d(@NotNull pl.e eVar) {
        nm.d m10 = tm.c.m(eVar);
        k kVar = k.f44356a;
        if (kVar.i(m10)) {
            return r.m(n(), this.f44340d);
        } else if (kVar.j(m10)) {
            return q.e(this.f44340d);
        } else {
            return r.j();
        }
    }

    public boolean e(@NotNull pl.e eVar, @NotNull z0 z0Var) {
        bm.f q10 = q(eVar);
        if (q10 == null || !z0Var.getAnnotations().p(ql.d.a())) {
            return true;
        }
        if (!u().b()) {
            return false;
        }
        String c10 = gm.x.c(z0Var, false, false, 3, (Object) null);
        Collection<z0> b10 = q10.U().b(z0Var.getName(), wl.d.FROM_BUILTINS);
        if (!(b10 instanceof Collection) || !b10.isEmpty()) {
            for (z0 c11 : b10) {
                if (Intrinsics.a(gm.x.c(c11, false, false, 3, (Object) null), c10)) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    /* renamed from: p */
    public Set<nm.f> b(@NotNull pl.e eVar) {
        bm.g Q0;
        Set<nm.f> a10;
        if (!u().b()) {
            return t0.e();
        }
        bm.f q10 = q(eVar);
        if (q10 == null || (Q0 = q10.U()) == null || (a10 = Q0.a()) == null) {
            return t0.e();
        }
        return a10;
    }
}
