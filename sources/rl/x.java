package rl;

import bn.g;
import bn.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ml.h;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.b0;
import pl.g0;
import pl.h0;
import pl.m0;
import pl.o;
import pl.q0;
import rl.a0;
import sk.m;

public final class x extends j implements h0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final n f46331c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h f46332d;

    /* renamed from: e  reason: collision with root package name */
    private final f f46333e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Map<g0<?>, Object> f46334f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final a0 f46335g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public v f46336h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public m0 f46337i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f46338j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final g<c, q0> f46339k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final m f46340l;

    static final class a extends t implements Function0<i> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x f46341l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(x xVar) {
            super(0);
            this.f46341l = xVar;
        }

        @NotNull
        /* renamed from: b */
        public final i invoke() {
            v D0 = this.f46341l.f46336h;
            x xVar = this.f46341l;
            if (D0 != null) {
                List<x> a10 = D0.a();
                this.f46341l.M0();
                a10.contains(this.f46341l);
                for (x L0 : a10) {
                    boolean unused = L0.R0();
                }
                ArrayList arrayList = new ArrayList(s.u(a10, 10));
                for (x I0 : a10) {
                    arrayList.add(I0.f46337i);
                }
                return new i(arrayList, "CompositeProvider@ModuleDescriptor for " + this.f46341l.getName());
            }
            throw new AssertionError("Dependencies of module " + xVar.N0() + " were not set before querying module content");
        }
    }

    static final class b extends t implements Function1<c, q0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x f46342l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(x xVar) {
            super(1);
            this.f46342l = xVar;
        }

        @NotNull
        /* renamed from: a */
        public final q0 invoke(@NotNull c cVar) {
            a0 J0 = this.f46342l.f46335g;
            x xVar = this.f46342l;
            return J0.a(xVar, cVar, xVar.f46331c);
        }
    }

    public x(@NotNull f fVar, @NotNull n nVar, @NotNull h hVar, om.a aVar) {
        this(fVar, nVar, hVar, aVar, (Map) null, (f) null, 48, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(f fVar, n nVar, h hVar, om.a aVar, Map map, f fVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, nVar, hVar, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? n0.i() : map, (i10 & 32) != 0 ? null : fVar2);
    }

    /* access modifiers changed from: private */
    public final String N0() {
        return getName().toString();
    }

    private final i P0() {
        return (i) this.f46340l.getValue();
    }

    /* access modifiers changed from: private */
    public final boolean R0() {
        return this.f46337i != null;
    }

    @NotNull
    public q0 A(@NotNull c cVar) {
        M0();
        return this.f46339k.invoke(cVar);
    }

    public <T> T C0(@NotNull g0<T> g0Var) {
        T t10 = this.f46334f.get(g0Var);
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    public <R, D> R M(@NotNull o<R, D> oVar, D d10) {
        return h0.a.a(this, oVar, d10);
    }

    public void M0() {
        if (!S0()) {
            b0.a(this);
        }
    }

    @NotNull
    public final m0 O0() {
        M0();
        return P0();
    }

    public boolean Q(@NotNull h0 h0Var) {
        if (!Intrinsics.a(this, h0Var) && !z.X(this.f46336h.c(), h0Var) && !x0().contains(h0Var) && !h0Var.x0().contains(this)) {
            return false;
        }
        return true;
    }

    public final void Q0(@NotNull m0 m0Var) {
        R0();
        this.f46337i = m0Var;
    }

    public boolean S0() {
        return this.f46338j;
    }

    public final void T0(@NotNull List<x> list) {
        U0(list, t0.e());
    }

    public final void U0(@NotNull List<x> list, @NotNull Set<x> set) {
        V0(new w(list, set, r.j(), t0.e()));
    }

    public final void V0(@NotNull v vVar) {
        this.f46336h = vVar;
    }

    public final void W0(@NotNull x... xVarArr) {
        T0(m.r0(xVarArr));
    }

    public pl.m b() {
        return h0.a.b(this);
    }

    @NotNull
    public h l() {
        return this.f46332d;
    }

    @NotNull
    public Collection<c> p(@NotNull c cVar, @NotNull Function1<? super f, Boolean> function1) {
        M0();
        return O0().p(cVar, function1);
    }

    @NotNull
    public String toString() {
        String jVar = super.toString();
        if (S0()) {
            return jVar;
        }
        return jVar + " !isValid";
    }

    @NotNull
    public List<h0> x0() {
        v vVar = this.f46336h;
        if (vVar != null) {
            return vVar.b();
        }
        throw new AssertionError("Dependencies of module " + N0() + " were not set");
    }

    public x(@NotNull f fVar, @NotNull n nVar, @NotNull h hVar, om.a aVar, @NotNull Map<g0<?>, ? extends Object> map, f fVar2) {
        super(kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b(), fVar);
        this.f46331c = nVar;
        this.f46332d = hVar;
        this.f46333e = fVar2;
        if (fVar.n()) {
            this.f46334f = map;
            a0 a0Var = (a0) C0(a0.f46138a.a());
            this.f46335g = a0Var == null ? a0.b.f46141b : a0Var;
            this.f46338j = true;
            this.f46339k = nVar.i(new b(this));
            this.f46340l = o.a(new a(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + fVar);
    }
}
