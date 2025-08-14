package an;

import bn.n;
import im.r;
import java.util.Collection;
import java.util.List;
import km.c;
import km.g;
import km.h;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.e;
import pl.e1;
import pl.f1;
import pl.g1;
import pl.m;
import pl.u;
import rl.d;
import rl.i0;

public final class l extends d implements g {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final n f41154h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final r f41155i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final c f41156j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final g f41157k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final h f41158l;

    /* renamed from: m  reason: collision with root package name */
    private final f f41159m;

    /* renamed from: n  reason: collision with root package name */
    private Collection<? extends i0> f41160n;

    /* renamed from: o  reason: collision with root package name */
    private o0 f41161o;

    /* renamed from: p  reason: collision with root package name */
    private o0 f41162p;

    /* renamed from: q  reason: collision with root package name */
    private List<? extends f1> f41163q;

    /* renamed from: r  reason: collision with root package name */
    private o0 f41164r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(@NotNull n nVar, @NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull f fVar, @NotNull u uVar, @NotNull r rVar, @NotNull c cVar, @NotNull g gVar2, @NotNull h hVar, f fVar2) {
        super(mVar, gVar, fVar, a1.f45488a, uVar);
        this.f41154h = nVar;
        this.f41155i = rVar;
        this.f41156j = cVar;
        this.f41157k = gVar2;
        this.f41158l = hVar;
        this.f41159m = fVar2;
    }

    @NotNull
    public g D() {
        return this.f41157k;
    }

    @NotNull
    public o0 F() {
        o0 o0Var = this.f41162p;
        if (o0Var != null) {
            return o0Var;
        }
        return null;
    }

    @NotNull
    public c G() {
        return this.f41156j;
    }

    public f H() {
        return this.f41159m;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public n J() {
        return this.f41154h;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<f1> K0() {
        List<? extends f1> list = this.f41163q;
        if (list == null) {
            return null;
        }
        return list;
    }

    @NotNull
    public r M0() {
        return this.f41155i;
    }

    @NotNull
    public h N0() {
        return this.f41158l;
    }

    public final void O0(@NotNull List<? extends f1> list, @NotNull o0 o0Var, @NotNull o0 o0Var2) {
        L0(list);
        this.f41161o = o0Var;
        this.f41162p = o0Var2;
        this.f41163q = g1.d(this);
        this.f41164r = H0();
        this.f41160n = J0();
    }

    @NotNull
    /* renamed from: P0 */
    public e1 c(@NotNull o1 o1Var) {
        if (o1Var.k()) {
            return this;
        }
        l lVar = new l(J(), b(), getAnnotations(), getName(), getVisibility(), M0(), G(), D(), N0(), H());
        List<f1> o10 = o();
        o0 s02 = s0();
        v1 v1Var = v1.INVARIANT;
        lVar.O0(o10, n1.a(o1Var.n(s02, v1Var)), n1.a(o1Var.n(F(), v1Var)));
        return lVar;
    }

    @NotNull
    public o0 n() {
        o0 o0Var = this.f41164r;
        if (o0Var == null) {
            return null;
        }
        return o0Var;
    }

    public e r() {
        if (kotlin.reflect.jvm.internal.impl.types.i0.a(F())) {
            return null;
        }
        pl.h n10 = F().K0().n();
        if (n10 instanceof e) {
            return (e) n10;
        }
        return null;
    }

    @NotNull
    public o0 s0() {
        o0 o0Var = this.f41161o;
        if (o0Var != null) {
            return o0Var;
        }
        return null;
    }
}
