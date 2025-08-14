package bm;

import em.g;
import em.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jn.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.k;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import pl.z0;

public final class l extends m {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final g f41400n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final zl.c f41401o;

    static final class a extends t implements Function1<q, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f41402l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull q qVar) {
            return Boolean.valueOf(qVar.d());
        }
    }

    static final class b extends t implements Function1<h, Collection<? extends u0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f41403l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(f fVar) {
            super(1);
            this.f41403l = fVar;
        }

        @NotNull
        /* renamed from: a */
        public final Collection<? extends u0> invoke(@NotNull h hVar) {
            return hVar.c(this.f41403l, wl.d.WHEN_GET_SUPER_MEMBERS);
        }
    }

    static final class c extends t implements Function1<h, Collection<? extends f>> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f41404l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Collection<f> invoke(@NotNull h hVar) {
            return hVar.d();
        }
    }

    static final class d extends t implements Function1<g0, pl.e> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f41405l = new d();

        d() {
            super(1);
        }

        /* renamed from: a */
        public final pl.e invoke(g0 g0Var) {
            pl.h n10 = g0Var.K0().n();
            if (n10 instanceof pl.e) {
                return (pl.e) n10;
            }
            return null;
        }
    }

    public static final class e extends b.C0770b<pl.e, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ pl.e f41406a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Set<R> f41407b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function1<h, Collection<R>> f41408c;

        e(pl.e eVar, Set<R> set, Function1<? super h, ? extends Collection<? extends R>> function1) {
            this.f41406a = eVar;
            this.f41407b = set;
            this.f41408c = function1;
        }

        public /* bridge */ /* synthetic */ Object a() {
            e();
            return Unit.f39065a;
        }

        /* renamed from: d */
        public boolean c(@NotNull pl.e eVar) {
            if (eVar == this.f41406a) {
                return true;
            }
            h l02 = eVar.l0();
            if (!(l02 instanceof m)) {
                return true;
            }
            this.f41407b.addAll(this.f41408c.invoke(l02));
            return false;
        }

        public void e() {
        }
    }

    public l(@NotNull am.g gVar, @NotNull g gVar2, @NotNull zl.c cVar) {
        super(gVar);
        this.f41400n = gVar2;
        this.f41401o = cVar;
    }

    private final <R> Set<R> O(pl.e eVar, Set<R> set, Function1<? super h, ? extends Collection<? extends R>> function1) {
        jn.b.b(q.e(eVar), k.f41399a, new e(eVar, set, function1));
        return set;
    }

    /* access modifiers changed from: private */
    public static final Iterable P(pl.e eVar) {
        return q.m(q.C(z.V(eVar.i().i()), d.f41405l));
    }

    private final u0 R(u0 u0Var) {
        if (u0Var.getKind().isReal()) {
            return u0Var;
        }
        Collection<? extends u0> e10 = u0Var.e();
        ArrayList arrayList = new ArrayList(s.u(e10, 10));
        for (u0 R : e10) {
            arrayList.add(R(R));
        }
        return (u0) z.H0(z.Y(arrayList));
    }

    private final Set<z0> S(f fVar, pl.e eVar) {
        l b10 = zl.h.b(eVar);
        if (b10 == null) {
            return t0.e();
        }
        return z.X0(b10.b(fVar, wl.d.WHEN_GET_SUPER_MEMBERS));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N */
    public a p() {
        return new a(this.f41400n, a.f41402l);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: Q */
    public zl.c C() {
        return this.f41401o;
    }

    public pl.h e(@NotNull f fVar, @NotNull wl.b bVar) {
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> l(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super f, Boolean> function1) {
        return t0.e();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> n(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super f, Boolean> function1) {
        Set<f> set;
        Set<f> W0 = z.W0(((b) y().invoke()).a());
        l b10 = zl.h.b(C());
        if (b10 != null) {
            set = b10.a();
        } else {
            set = null;
        }
        if (set == null) {
            set = t0.e();
        }
        W0.addAll(set);
        if (this.f41400n.v()) {
            W0.addAll(r.m(k.f43904f, k.f43902d));
        }
        W0.addAll(w().a().w().g(w(), C()));
        return W0;
    }

    /* access modifiers changed from: protected */
    public void o(@NotNull Collection<z0> collection, @NotNull f fVar) {
        w().a().w().a(w(), C(), fVar, collection);
    }

    /* access modifiers changed from: protected */
    public void r(@NotNull Collection<z0> collection, @NotNull f fVar) {
        collection.addAll(yl.a.e(fVar, S(fVar, C()), collection, C(), w().a().c(), w().a().k().a()));
        if (!this.f41400n.v()) {
            return;
        }
        if (Intrinsics.a(fVar, k.f43904f)) {
            collection.add(pm.d.g(C()));
        } else if (Intrinsics.a(fVar, k.f43902d)) {
            collection.add(pm.d.h(C()));
        }
    }

    /* access modifiers changed from: protected */
    public void s(@NotNull f fVar, @NotNull Collection<u0> collection) {
        Set O = O(C(), new LinkedHashSet(), new b(fVar));
        if (!collection.isEmpty()) {
            collection.addAll(yl.a.e(fVar, O, collection, C(), w().a().c(), w().a().k().a()));
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object next : O) {
                u0 R = R((u0) next);
                Object obj = linkedHashMap.get(R);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(R, obj);
                }
                ((List) obj).add(next);
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry value : linkedHashMap.entrySet()) {
                boolean unused = w.z(arrayList, yl.a.e(fVar, (Collection) value.getValue(), collection, C(), w().a().c(), w().a().k().a()));
            }
            collection.addAll(arrayList);
        }
        if (this.f41400n.v() && Intrinsics.a(fVar, k.f43903e)) {
            jn.a.a(collection, pm.d.f(C()));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> t(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super f, Boolean> function1) {
        Set<f> W0 = z.W0(((b) y().invoke()).e());
        O(C(), W0, c.f41404l);
        if (this.f41400n.v()) {
            W0.add(k.f43903e);
        }
        return W0;
    }
}
