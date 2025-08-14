package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import bn.i;
import bn.m;
import bn.n;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f;
import pl.h;
import pl.u0;
import pl.z0;
import pm.d;

public final class l extends i {

    /* renamed from: e  reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.l<Object>[] f42915e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final e f42916b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i f42917c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final i f42918d;

    static final class a extends t implements Function0<List<? extends z0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f42919l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(l lVar) {
            super(0);
            this.f42919l = lVar;
        }

        @NotNull
        public final List<z0> invoke() {
            return r.m(d.g(this.f42919l.f42916b), d.h(this.f42919l.f42916b));
        }
    }

    static final class b extends t implements Function0<List<? extends u0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l f42920l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(l lVar) {
            super(0);
            this.f42920l = lVar;
        }

        @NotNull
        public final List<u0> invoke() {
            return r.n(d.f(this.f42920l.f42916b));
        }
    }

    static {
        Class<l> cls = l.class;
        f42915e = new kotlin.reflect.l[]{n0.j(new e0(n0.b(cls), "functions", "getFunctions()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "properties", "getProperties()Ljava/util/List;"))};
    }

    public l(@NotNull n nVar, @NotNull e eVar) {
        this.f42916b = eVar;
        eVar.getKind();
        f fVar = f.CLASS;
        this.f42917c = nVar.c(new a(this));
        this.f42918d = nVar.c(new b(this));
    }

    private final List<z0> l() {
        return (List) m.a(this.f42917c, this, f42915e[0]);
    }

    private final List<u0> m() {
        return (List) m.a(this.f42918d, this, f42915e[1]);
    }

    @NotNull
    public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        List<u0> m10 = m();
        jn.f fVar2 = new jn.f();
        for (T next : m10) {
            if (Intrinsics.a(((u0) next).getName(), fVar)) {
                fVar2.add(next);
            }
        }
        return fVar2;
    }

    public /* bridge */ /* synthetic */ h e(nm.f fVar, wl.b bVar) {
        return (h) i(fVar, bVar);
    }

    public Void i(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        return null;
    }

    @NotNull
    /* renamed from: j */
    public List<pl.b> g(@NotNull d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        return z.C0(l(), m());
    }

    @NotNull
    /* renamed from: k */
    public jn.f<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        List<z0> l10 = l();
        jn.f<z0> fVar2 = new jn.f<>();
        for (T next : l10) {
            if (Intrinsics.a(((z0) next).getName(), fVar)) {
                fVar2.add(next);
            }
        }
        return fVar2;
    }
}
