package rl;

import bn.i;
import bn.m;
import bn.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.b;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import pl.o;
import pl.o0;
import pl.q0;

public class r extends j implements q0 {

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f46309h;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final x f46310c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final nm.c f46311d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final i f46312e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final i f46313f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final h f46314g;

    static final class a extends t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r f46315l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(r rVar) {
            super(0);
            this.f46315l = rVar;
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(o0.b(this.f46315l.z0().O0(), this.f46315l.f()));
        }
    }

    static final class b extends t implements Function0<List<? extends l0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r f46316l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(r rVar) {
            super(0);
            this.f46316l = rVar;
        }

        @NotNull
        public final List<l0> invoke() {
            return o0.c(this.f46316l.z0().O0(), this.f46316l.f());
        }
    }

    static final class c extends t implements Function0<h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r f46317l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(r rVar) {
            super(0);
            this.f46317l = rVar;
        }

        @NotNull
        /* renamed from: b */
        public final h invoke() {
            if (this.f46317l.isEmpty()) {
                return h.b.f42914b;
            }
            List<l0> g02 = this.f46317l.g0();
            ArrayList arrayList = new ArrayList(s.u(g02, 10));
            for (l0 m10 : g02) {
                arrayList.add(m10.m());
            }
            List D0 = z.D0(arrayList, new h0(this.f46317l.z0(), this.f46317l.f()));
            b.a aVar = kotlin.reflect.jvm.internal.impl.resolve.scopes.b.f42867d;
            return aVar.a("package view scope for " + this.f46317l.f() + " in " + this.f46317l.z0().getName(), D0);
        }
    }

    static {
        Class<r> cls = r.class;
        f46309h = new l[]{n0.j(new e0(n0.b(cls), "fragments", "getFragments()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "empty", "getEmpty()Z"))};
    }

    public r(@NotNull x xVar, @NotNull nm.c cVar, @NotNull n nVar) {
        super(g.W.b(), cVar.h());
        this.f46310c = xVar;
        this.f46311d = cVar;
        this.f46312e = nVar.c(new b(this));
        this.f46313f = nVar.c(new a(this));
        this.f46314g = new kotlin.reflect.jvm.internal.impl.resolve.scopes.g(nVar, new c(this));
    }

    /* renamed from: D0 */
    public q0 b() {
        if (f().d()) {
            return null;
        }
        return z0().A(f().e());
    }

    /* access modifiers changed from: protected */
    public final boolean H0() {
        return ((Boolean) m.a(this.f46313f, this, f46309h[1])).booleanValue();
    }

    @NotNull
    /* renamed from: I0 */
    public x z0() {
        return this.f46310c;
    }

    public <R, D> R M(@NotNull o<R, D> oVar, D d10) {
        return oVar.b(this, d10);
    }

    public boolean equals(Object obj) {
        q0 q0Var;
        if (obj instanceof q0) {
            q0Var = (q0) obj;
        } else {
            q0Var = null;
        }
        if (q0Var != null && Intrinsics.a(f(), q0Var.f()) && Intrinsics.a(z0(), q0Var.z0())) {
            return true;
        }
        return false;
    }

    @NotNull
    public nm.c f() {
        return this.f46311d;
    }

    @NotNull
    public List<l0> g0() {
        return (List) m.a(this.f46312e, this, f46309h[0]);
    }

    public int hashCode() {
        return (z0().hashCode() * 31) + f().hashCode();
    }

    public boolean isEmpty() {
        return H0();
    }

    @NotNull
    public h m() {
        return this.f46314g;
    }
}
