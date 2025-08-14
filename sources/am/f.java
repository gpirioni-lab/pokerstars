package am;

import am.k;
import bm.h;
import em.u;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import pl.p0;
import xl.o;

public final class f implements p0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final g f41032a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final bn.a<c, h> f41033b;

    static final class a extends t implements Function0<h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f f41034l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ u f41035m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(f fVar, u uVar) {
            super(0);
            this.f41034l = fVar;
            this.f41035m = uVar;
        }

        @NotNull
        /* renamed from: b */
        public final h invoke() {
            return new h(this.f41034l.f41032a, this.f41035m);
        }
    }

    public f(@NotNull b bVar) {
        g gVar = new g(bVar, k.a.f41048a, p.c(null));
        this.f41032a = gVar;
        this.f41033b = gVar.e().a();
    }

    private final h e(c cVar) {
        u a10 = o.a(this.f41032a.a().d(), cVar, false, 2, (Object) null);
        if (a10 == null) {
            return null;
        }
        return this.f41033b.a(cVar, new a(this, a10));
    }

    public void a(@NotNull c cVar, @NotNull Collection<l0> collection) {
        jn.a.a(collection, e(cVar));
    }

    @NotNull
    public List<h> b(@NotNull c cVar) {
        return r.n(e(cVar));
    }

    public boolean c(@NotNull c cVar) {
        return o.a(this.f41032a.a().d(), cVar, false, 2, (Object) null) == null;
    }

    @NotNull
    /* renamed from: f */
    public List<c> p(@NotNull c cVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        h e10 = e(cVar);
        List<c> N0 = e10 != null ? e10.N0() : null;
        return N0 == null ? r.j() : N0;
    }

    @NotNull
    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f41032a.a().m();
    }
}
