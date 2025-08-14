package bm;

import bm.b;
import bn.h;
import bn.j;
import em.d0;
import em.g;
import em.u;
import gm.q;
import gm.r;
import gm.s;
import hm.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.m;
import pl.u0;
import pl.z0;
import xl.p;

public final class i extends m {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final u f41350n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final h f41351o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final j<Set<String>> f41352p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final h<a, e> f41353q;

    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final f f41354a;

        /* renamed from: b  reason: collision with root package name */
        private final g f41355b;

        public a(@NotNull f fVar, g gVar) {
            this.f41354a = fVar;
            this.f41355b = gVar;
        }

        public final g a() {
            return this.f41355b;
        }

        @NotNull
        public final f b() {
            return this.f41354a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.a(this.f41354a, ((a) obj).f41354a);
        }

        public int hashCode() {
            return this.f41354a.hashCode();
        }
    }

    private static abstract class b {

        public static final class a extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final e f41356a;

            public a(@NotNull e eVar) {
                super((DefaultConstructorMarker) null);
                this.f41356a = eVar;
            }

            @NotNull
            public final e a() {
                return this.f41356a;
            }
        }

        /* renamed from: bm.i$b$b  reason: collision with other inner class name */
        public static final class C0738b extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0738b f41357a = new C0738b();

            private C0738b() {
                super((DefaultConstructorMarker) null);
            }
        }

        public static final class c extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final c f41358a = new c();

            private c() {
                super((DefaultConstructorMarker) null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class c extends t implements Function1<a, e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f41359l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ am.g f41360m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(i iVar, am.g gVar) {
            super(1);
            this.f41359l = iVar;
            this.f41360m = gVar;
        }

        /* renamed from: a */
        public final e invoke(@NotNull a aVar) {
            q.a aVar2;
            s sVar;
            nm.b bVar;
            d0 d0Var;
            nm.c cVar;
            q.a.C0754a aVar3;
            byte[] bArr;
            nm.b bVar2 = new nm.b(this.f41359l.C().f(), aVar.b());
            if (aVar.a() != null) {
                aVar2 = this.f41360m.a().j().a(aVar.a(), this.f41359l.R());
            } else {
                aVar2 = this.f41360m.a().j().c(bVar2, this.f41359l.R());
            }
            if (aVar2 != null) {
                sVar = aVar2.a();
            } else {
                sVar = null;
            }
            if (sVar != null) {
                bVar = sVar.g();
            } else {
                bVar = null;
            }
            if (bVar != null && (bVar.l() || bVar.k())) {
                return null;
            }
            b N = this.f41359l.T(sVar);
            if (N instanceof b.a) {
                return ((b.a) N).a();
            }
            if (N instanceof b.c) {
                return null;
            }
            if (N instanceof b.C0738b) {
                g a10 = aVar.a();
                if (a10 == null) {
                    p d10 = this.f41360m.a().d();
                    if (aVar2 instanceof q.a.C0754a) {
                        aVar3 = (q.a.C0754a) aVar2;
                    } else {
                        aVar3 = null;
                    }
                    if (aVar3 != null) {
                        bArr = aVar3.b();
                    } else {
                        bArr = null;
                    }
                    a10 = d10.c(new p.a(bVar2, bArr, (g) null, 4, (DefaultConstructorMarker) null));
                }
                g gVar = a10;
                if (gVar != null) {
                    d0Var = gVar.J();
                } else {
                    d0Var = null;
                }
                if (d0Var != d0.BINARY) {
                    if (gVar != null) {
                        cVar = gVar.f();
                    } else {
                        cVar = null;
                    }
                    if (cVar == null || cVar.d() || !Intrinsics.a(cVar.e(), this.f41359l.C().f())) {
                        return null;
                    }
                    f fVar = new f(this.f41360m, this.f41359l.C(), gVar, (e) null, 8, (DefaultConstructorMarker) null);
                    this.f41360m.a().e().a(fVar);
                    return fVar;
                }
                throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + gVar + "\nClassId: " + bVar2 + "\nfindKotlinClass(JavaClass) = " + r.a(this.f41360m.a().j(), gVar, this.f41359l.R()) + "\nfindKotlinClass(ClassId) = " + r.b(this.f41360m.a().j(), bVar2, this.f41359l.R()) + 10);
            }
            throw new sk.r();
        }
    }

    static final class d extends t implements Function0<Set<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ am.g f41361l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ i f41362m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(am.g gVar, i iVar) {
            super(0);
            this.f41361l = gVar;
            this.f41362m = iVar;
        }

        /* renamed from: b */
        public final Set<String> invoke() {
            return this.f41361l.a().d().a(this.f41362m.C().f());
        }
    }

    public i(@NotNull am.g gVar, @NotNull u uVar, @NotNull h hVar) {
        super(gVar);
        this.f41350n = uVar;
        this.f41351o = hVar;
        this.f41352p = gVar.e().e(new d(gVar, this));
        this.f41353q = gVar.e().g(new c(this, gVar));
    }

    private final e O(f fVar, g gVar) {
        if (!nm.h.f44063a.a(fVar)) {
            return null;
        }
        Set set = (Set) this.f41352p.invoke();
        if (gVar != null || set == null || set.contains(fVar.c())) {
            return this.f41353q.invoke(new a(fVar, gVar));
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final mm.e R() {
        return jn.c.a(w().a().b().d().g());
    }

    /* access modifiers changed from: private */
    public final b T(s sVar) {
        if (sVar == null) {
            return b.C0738b.f41357a;
        }
        if (sVar.c().c() != a.C0757a.CLASS) {
            return b.c.f41358a;
        }
        e l10 = w().a().b().l(sVar);
        if (l10 != null) {
            return new b.a(l10);
        }
        return b.C0738b.f41357a;
    }

    public final e P(@NotNull g gVar) {
        return O(gVar.getName(), gVar);
    }

    /* renamed from: Q */
    public e e(@NotNull f fVar, @NotNull wl.b bVar) {
        return O(fVar, (g) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: S */
    public h C() {
        return this.f41351o;
    }

    @NotNull
    public Collection<u0> c(@NotNull f fVar, @NotNull wl.b bVar) {
        return r.j();
    }

    @NotNull
    public Collection<m> g(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super f, Boolean> function1) {
        boolean z10;
        d.a aVar = kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c;
        if (!dVar.a(aVar.e() | aVar.c())) {
            return r.j();
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : (Iterable) v().invoke()) {
            m mVar = (m) next;
            if (!(mVar instanceof e) || !function1.invoke(((e) mVar).getName()).booleanValue()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> l(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super f, Boolean> function1) {
        f fVar;
        if (!dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.e())) {
            return t0.e();
        }
        Set<String> set = (Set) this.f41352p.invoke();
        if (set != null) {
            HashSet hashSet = new HashSet();
            for (String m10 : set) {
                hashSet.add(f.m(m10));
            }
            return hashSet;
        }
        u uVar = this.f41350n;
        if (function1 == null) {
            function1 = jn.e.a();
        }
        Collection<g> E = uVar.E(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (g gVar : E) {
            if (gVar.J() == d0.SOURCE) {
                fVar = null;
            } else {
                fVar = gVar.getName();
            }
            if (fVar != null) {
                linkedHashSet.add(fVar);
            }
        }
        return linkedHashSet;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> n(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super f, Boolean> function1) {
        return t0.e();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public b p() {
        return b.a.f41272a;
    }

    /* access modifiers changed from: protected */
    public void r(@NotNull Collection<z0> collection, @NotNull f fVar) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Set<f> t(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, Function1<? super f, Boolean> function1) {
        return t0.e();
    }
}
