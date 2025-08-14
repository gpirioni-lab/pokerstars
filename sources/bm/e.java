package bm;

import bn.i;
import bn.j;
import em.m;
import em.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import kotlin.reflect.l;
import nm.f;
import ol.d;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.h0;
import pl.j1;
import pl.x;
import rm.h;
import rm.q;
import rm.s;
import sk.y;
import xl.b0;
import zl.g;

public final class e implements kotlin.reflect.jvm.internal.impl.descriptors.annotations.c, g {

    /* renamed from: i  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f41279i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final am.g f41280a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final em.a f41281b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final j f41282c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final i f41283d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final dm.a f41284e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final i f41285f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f41286g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f41287h;

    static final class a extends t implements Function0<Map<f, ? extends rm.g<?>>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f41288l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(e eVar) {
            super(0);
            this.f41288l = eVar;
        }

        @NotNull
        public final Map<f, rm.g<?>> invoke() {
            Collection<em.b> e10 = this.f41288l.f41281b.e();
            e eVar = this.f41288l;
            ArrayList arrayList = new ArrayList();
            for (em.b bVar : e10) {
                f name = bVar.getName();
                if (name == null) {
                    name = b0.f46759c;
                }
                rm.g e11 = eVar.l(bVar);
                Pair a10 = e11 != null ? y.a(name, e11) : null;
                if (a10 != null) {
                    arrayList.add(a10);
                }
            }
            return n0.t(arrayList);
        }
    }

    static final class b extends t implements Function0<nm.c> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f41289l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(e eVar) {
            super(0);
            this.f41289l = eVar;
        }

        /* renamed from: b */
        public final nm.c invoke() {
            nm.b g10 = this.f41289l.f41281b.g();
            if (g10 != null) {
                return g10.b();
            }
            return null;
        }
    }

    static final class c extends t implements Function0<o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f41290l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(e eVar) {
            super(0);
            this.f41290l = eVar;
        }

        @NotNull
        /* renamed from: b */
        public final o0 invoke() {
            nm.c f10 = this.f41290l.f();
            if (f10 == null) {
                return k.d(kotlin.reflect.jvm.internal.impl.types.error.j.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, this.f41290l.f41281b.toString());
            }
            pl.e f11 = d.f(d.f44310a, f10, this.f41290l.f41280a.d().l(), (Integer) null, 4, (Object) null);
            if (f11 == null) {
                em.g t10 = this.f41290l.f41281b.t();
                if (t10 != null) {
                    f11 = this.f41290l.f41280a.a().n().a(t10);
                } else {
                    f11 = null;
                }
                if (f11 == null) {
                    f11 = this.f41290l.g(f10);
                }
            }
            return f11.n();
        }
    }

    static {
        Class<e> cls = e.class;
        f41279i = new l[]{n0.j(new e0(n0.b(cls), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), n0.j(new e0(n0.b(cls), SessionDescription.ATTR_TYPE, "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), n0.j(new e0(n0.b(cls), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public e(@NotNull am.g gVar, @NotNull em.a aVar, boolean z10) {
        this.f41280a = gVar;
        this.f41281b = aVar;
        this.f41282c = gVar.e().e(new b(this));
        this.f41283d = gVar.e().c(new c(this));
        this.f41284e = gVar.a().t().a(aVar);
        this.f41285f = gVar.e().c(new a(this));
        this.f41286g = aVar.k();
        this.f41287h = aVar.F() || z10;
    }

    /* access modifiers changed from: private */
    public final pl.e g(nm.c cVar) {
        return x.c(this.f41280a.d(), nm.b.m(cVar), this.f41280a.a().b().d().q());
    }

    /* access modifiers changed from: private */
    public final rm.g<?> l(em.b bVar) {
        if (bVar instanceof o) {
            return h.d(h.f46357a, ((o) bVar).getValue(), (h0) null, 2, (Object) null);
        }
        if (bVar instanceof m) {
            m mVar = (m) bVar;
            return o(mVar.c(), mVar.d());
        } else if (bVar instanceof em.e) {
            em.e eVar = (em.e) bVar;
            f name = eVar.getName();
            if (name == null) {
                name = b0.f46759c;
            }
            return n(name, eVar.getElements());
        } else if (bVar instanceof em.c) {
            return m(((em.c) bVar).a());
        } else {
            if (bVar instanceof em.h) {
                return p(((em.h) bVar).b());
            }
            return null;
        }
    }

    private final rm.g<?> m(em.a aVar) {
        return new rm.a(new e(this.f41280a, aVar, false, 4, (DefaultConstructorMarker) null));
    }

    private final rm.g<?> n(f fVar, List<? extends em.b> list) {
        g0 g0Var;
        if (i0.a(getType())) {
            return null;
        }
        j1 b10 = yl.a.b(fVar, tm.c.i(this));
        if (b10 == null || (g0Var = b10.getType()) == null) {
            g0Var = this.f41280a.a().m().l().l(v1.INVARIANT, k.d(kotlin.reflect.jvm.internal.impl.types.error.j.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (em.b l10 : list) {
            Object l11 = l(l10);
            if (l11 == null) {
                l11 = new s();
            }
            arrayList.add(l11);
        }
        return h.f46357a.a(arrayList, g0Var);
    }

    private final rm.g<?> o(nm.b bVar, f fVar) {
        if (bVar == null || fVar == null) {
            return null;
        }
        return new rm.j(bVar, fVar);
    }

    private final rm.g<?> p(em.x xVar) {
        return q.f46375b.a(this.f41280a.g().o(xVar, cm.b.b(q1.COMMON, false, false, (f1) null, 7, (Object) null)));
    }

    @NotNull
    public Map<f, rm.g<?>> a() {
        return (Map) bn.m.a(this.f41285f, this, f41279i[2]);
    }

    public nm.c f() {
        return (nm.c) bn.m.b(this.f41282c, this, f41279i[0]);
    }

    @NotNull
    /* renamed from: h */
    public dm.a getSource() {
        return this.f41284e;
    }

    @NotNull
    /* renamed from: i */
    public o0 getType() {
        return (o0) bn.m.a(this.f41283d, this, f41279i[1]);
    }

    public final boolean j() {
        return this.f41287h;
    }

    public boolean k() {
        return this.f41286g;
    }

    @NotNull
    public String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.c.s(kotlin.reflect.jvm.internal.impl.renderer.c.f42799g, this, (kotlin.reflect.jvm.internal.impl.descriptors.annotations.e) null, 2, (Object) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(am.g gVar, em.a aVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, aVar, (i10 & 4) != 0 ? false : z10);
    }
}
