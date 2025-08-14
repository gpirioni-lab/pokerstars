package ym;

import an.m;
import im.q;
import im.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.a1;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.p;
import kotlin.reflect.jvm.internal.impl.types.s0;
import kotlin.reflect.jvm.internal.impl.types.t0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.e1;
import pl.f1;
import pl.h;
import pl.x;

public final class c0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final m f46953a;

    /* renamed from: b  reason: collision with root package name */
    private final c0 f46954b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f46955c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f46956d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Function1<Integer, h> f46957e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Function1<Integer, h> f46958f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Map<Integer, f1> f46959g;

    static final class a extends t implements Function1<Integer, h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c0 f46960l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(c0 c0Var) {
            super(1);
            this.f46960l = c0Var;
        }

        public final h b(int i10) {
            return this.f46960l.d(i10);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    static final class b extends t implements Function0<List<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c0 f46961l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ q f46962m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c0 c0Var, q qVar) {
            super(0);
            this.f46961l = c0Var;
            this.f46962m = qVar;
        }

        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> invoke() {
            return this.f46961l.f46953a.c().d().d(this.f46962m, this.f46961l.f46953a.g());
        }
    }

    static final class c extends t implements Function1<Integer, h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c0 f46963l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(c0 c0Var) {
            super(1);
            this.f46963l = c0Var;
        }

        public final h b(int i10) {
            return this.f46963l.f(i10);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return b(((Number) obj).intValue());
        }
    }

    /* synthetic */ class d extends o implements Function1<nm.b, nm.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f46964a = new d();

        d() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "getOuterClassId";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(nm.b.class);
        }

        @NotNull
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }

        /* renamed from: j */
        public final nm.b invoke(@NotNull nm.b bVar) {
            return bVar.g();
        }
    }

    static final class e extends t implements Function1<q, q> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ c0 f46965l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(c0 c0Var) {
            super(1);
            this.f46965l = c0Var;
        }

        /* renamed from: a */
        public final q invoke(@NotNull q qVar) {
            return km.f.j(qVar, this.f46965l.f46953a.j());
        }
    }

    static final class f extends t implements Function1<q, Integer> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f46966l = new f();

        f() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer invoke(@NotNull q qVar) {
            return Integer.valueOf(qVar.P());
        }
    }

    public c0(@NotNull m mVar, c0 c0Var, @NotNull List<s> list, @NotNull String str, @NotNull String str2) {
        Map<Integer, f1> map;
        this.f46953a = mVar;
        this.f46954b = c0Var;
        this.f46955c = str;
        this.f46956d = str2;
        this.f46957e = mVar.h().g(new a(this));
        this.f46958f = mVar.h().g(new c(this));
        if (list.isEmpty()) {
            map = n0.i();
        } else {
            map = new LinkedHashMap<>();
            int i10 = 0;
            for (s next : list) {
                map.put(Integer.valueOf(next.H()), new m(this.f46953a, next, i10));
                i10++;
            }
        }
        this.f46959g = map;
    }

    /* access modifiers changed from: private */
    public final h d(int i10) {
        nm.b a10 = w.a(this.f46953a.g(), i10);
        if (a10.k()) {
            return this.f46953a.c().b(a10);
        }
        return x.b(this.f46953a.c().p(), a10);
    }

    private final o0 e(int i10) {
        if (w.a(this.f46953a.g(), i10).k()) {
            return this.f46953a.c().n().a();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final h f(int i10) {
        nm.b a10 = w.a(this.f46953a.g(), i10);
        if (a10.k()) {
            return null;
        }
        return x.d(this.f46953a.c().p(), a10);
    }

    private final o0 g(g0 g0Var, g0 g0Var2) {
        ml.h i10 = en.a.i(g0Var);
        g annotations = g0Var.getAnnotations();
        g0 j10 = ml.g.j(g0Var);
        List<g0> e10 = ml.g.e(g0Var);
        List<j1> a02 = z.a0(ml.g.l(g0Var), 1);
        ArrayList arrayList = new ArrayList(s.u(a02, 10));
        for (j1 type : a02) {
            arrayList.add(type.getType());
        }
        return ml.g.b(i10, annotations, j10, e10, arrayList, (List<nm.f>) null, g0Var2, true).R0(g0Var.L0());
    }

    private final o0 h(b1 b1Var, kotlin.reflect.jvm.internal.impl.types.f1 f1Var, List<? extends j1> list, boolean z10) {
        int size;
        int size2 = f1Var.getParameters().size() - list.size();
        o0 o0Var = null;
        if (size2 == 0) {
            o0Var = i(b1Var, f1Var, list, z10);
        } else if (size2 == 1 && (size = list.size() - 1) >= 0) {
            o0Var = h0.j(b1Var, f1Var.l().X(size).i(), list, z10, (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null);
        }
        if (o0Var == null) {
            return k.f43020a.f(j.INCONSISTENT_SUSPEND_FUNCTION, list, f1Var, new String[0]);
        }
        return o0Var;
    }

    private final o0 i(b1 b1Var, kotlin.reflect.jvm.internal.impl.types.f1 f1Var, List<? extends j1> list, boolean z10) {
        o0 j10 = h0.j(b1Var, f1Var, list, z10, (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null);
        if (!ml.g.p(j10)) {
            return null;
        }
        return p(j10);
    }

    private final f1 k(int i10) {
        f1 f1Var = this.f46959g.get(Integer.valueOf(i10));
        if (f1Var != null) {
            return f1Var;
        }
        c0 c0Var = this.f46954b;
        if (c0Var != null) {
            return c0Var.k(i10);
        }
        return null;
    }

    private static final List<q.b> m(q qVar, c0 c0Var) {
        List<q.b> Q = qVar.Q();
        q j10 = km.f.j(qVar, c0Var.f46953a.j());
        List<q.b> m10 = j10 != null ? m(j10, c0Var) : null;
        if (m10 == null) {
            m10 = r.j();
        }
        return z.C0(Q, m10);
    }

    public static /* synthetic */ o0 n(c0 c0Var, q qVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return c0Var.l(qVar, z10);
    }

    private final b1 o(List<? extends a1> list, g gVar, kotlin.reflect.jvm.internal.impl.types.f1 f1Var, pl.m mVar) {
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (a1 a10 : list) {
            arrayList.add(a10.a(gVar, f1Var, mVar));
        }
        return b1.f42936b.g(s.w(arrayList));
    }

    private final o0 p(g0 g0Var) {
        g0 type;
        nm.c cVar;
        pl.a aVar;
        j1 j1Var = (j1) z.v0(ml.g.l(g0Var));
        nm.c cVar2 = null;
        if (j1Var == null || (type = j1Var.getType()) == null) {
            return null;
        }
        h n10 = type.K0().n();
        if (n10 != null) {
            cVar = tm.c.l(n10);
        } else {
            cVar = null;
        }
        if (type.I0().size() != 1 || (!Intrinsics.a(cVar, ml.k.f43915q) && !Intrinsics.a(cVar, d0.f46970a))) {
            return (o0) g0Var;
        }
        g0 type2 = ((j1) z.H0(type.I0())).getType();
        pl.m e10 = this.f46953a.e();
        if (e10 instanceof pl.a) {
            aVar = (pl.a) e10;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            cVar2 = tm.c.h(aVar);
        }
        if (Intrinsics.a(cVar2, b0.f46951a)) {
            return g(g0Var, type2);
        }
        return g(g0Var, type2);
    }

    private final j1 r(f1 f1Var, q.b bVar) {
        if (bVar.s() != q.b.c.STAR) {
            v1 c10 = z.f47080a.c(bVar.s());
            q p10 = km.f.p(bVar, this.f46953a.j());
            if (p10 != null) {
                return new l1(c10, q(p10));
            }
            return new l1(k.d(j.NO_RECORDED_TYPE, bVar.toString()));
        } else if (f1Var == null) {
            return new t0(this.f46953a.c().p().l());
        } else {
            return new StarProjectionImpl(f1Var);
        }
    }

    private final kotlin.reflect.jvm.internal.impl.types.f1 s(q qVar) {
        h hVar;
        T t10;
        if (qVar.g0()) {
            hVar = this.f46957e.invoke(Integer.valueOf(qVar.R()));
            if (hVar == null) {
                hVar = t(this, qVar, qVar.R());
            }
        } else if (qVar.p0()) {
            hVar = k(qVar.c0());
            if (hVar == null) {
                return k.f43020a.e(j.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(qVar.c0()), this.f46956d);
            }
        } else if (qVar.q0()) {
            String string = this.f46953a.g().getString(qVar.d0());
            Iterator<T> it = j().iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                if (Intrinsics.a(((f1) t10).getName().c(), string)) {
                    break;
                }
            }
            hVar = (f1) t10;
            if (hVar == null) {
                return k.f43020a.e(j.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, this.f46953a.e().toString());
            }
        } else if (!qVar.o0()) {
            return k.f43020a.e(j.UNKNOWN_TYPE, new String[0]);
        } else {
            hVar = this.f46958f.invoke(Integer.valueOf(qVar.b0()));
            if (hVar == null) {
                hVar = t(this, qVar, qVar.b0());
            }
        }
        return hVar.i();
    }

    private static final pl.e t(c0 c0Var, q qVar, int i10) {
        nm.b a10 = w.a(c0Var.f46953a.g(), i10);
        List J = q.J(q.B(o.i(qVar, new e(c0Var)), f.f46966l));
        int n10 = q.n(o.i(a10, d.f46964a));
        while (J.size() < n10) {
            J.add(0);
        }
        return c0Var.f46953a.c().q().d(a10, J);
    }

    @NotNull
    public final List<f1> j() {
        return z.T0(this.f46959g.values());
    }

    @NotNull
    public final o0 l(@NotNull q qVar, boolean z10) {
        o0 o0Var;
        o0 o0Var2;
        o0 j10;
        q qVar2 = qVar;
        if (qVar.g0()) {
            o0Var = e(qVar.R());
        } else if (qVar.o0()) {
            o0Var = e(qVar.b0());
        } else {
            o0Var = null;
        }
        if (o0Var != null) {
            return o0Var;
        }
        kotlin.reflect.jvm.internal.impl.types.f1 s10 = s(qVar);
        boolean z11 = true;
        if (k.m(s10.n())) {
            return k.f43020a.c(j.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, s10, s10.toString());
        }
        an.a aVar = new an.a(this.f46953a.h(), new b(this, qVar2));
        b1 o10 = o(this.f46953a.c().v(), aVar, s10, this.f46953a.e());
        List<q.b> m10 = m(qVar2, this);
        ArrayList arrayList = new ArrayList(s.u(m10, 10));
        int i10 = 0;
        for (T next : m10) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            arrayList.add(r((f1) z.k0(s10.getParameters(), i10), (q.b) next));
            i10 = i11;
        }
        List T0 = z.T0(arrayList);
        h n10 = s10.n();
        if (z10 && (n10 instanceof e1)) {
            h0 h0Var = h0.f43066a;
            o0 b10 = h0.b((e1) n10, T0);
            b1 o11 = o(this.f46953a.c().v(), g.W.a(z.A0(aVar, b10.getAnnotations())), s10, this.f46953a.e());
            if (!i0.b(b10) && !qVar.Y()) {
                z11 = false;
            }
            o0Var2 = b10.R0(z11).S0(o11);
        } else if (km.b.f42485a.d(qVar.U()).booleanValue()) {
            o0Var2 = h(o10, s10, T0, qVar.Y());
        } else {
            o0Var2 = h0.j(o10, s10, T0, qVar.Y(), (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null);
            if (km.b.f42486b.d(qVar.U()).booleanValue()) {
                p c10 = p.a.c(p.f43113d, o0Var2, true, false, 4, (Object) null);
                if (c10 != null) {
                    o0Var2 = c10;
                } else {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + o0Var2 + '\'').toString());
                }
            }
        }
        q a10 = km.f.a(qVar2, this.f46953a.j());
        if (!(a10 == null || (j10 = s0.j(o0Var2, l(a10, false))) == null)) {
            o0Var2 = j10;
        }
        if (!qVar.g0()) {
            return o0Var2;
        }
        return this.f46953a.c().t().a(w.a(this.f46953a.g(), qVar.R()), o0Var2);
    }

    @NotNull
    public final g0 q(@NotNull q qVar) {
        if (!qVar.i0()) {
            return l(qVar, true);
        }
        return this.f46953a.c().l().a(qVar, this.f46953a.g().getString(qVar.V()), n(this, qVar, false, 2, (Object) null), n(this, km.f.f(qVar, this.f46953a.j()), false, 2, (Object) null));
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f46955c);
        if (this.f46954b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f46954b.f46955c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
