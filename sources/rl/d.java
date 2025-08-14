package rl;

import bn.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.e;
import pl.e1;
import pl.f1;
import pl.h;
import pl.m;
import pl.o;
import pl.u;

public abstract class d extends k implements e1 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final u f46181e;

    /* renamed from: f  reason: collision with root package name */
    private List<? extends f1> f46182f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final c f46183g = new c(this);

    static final class a extends t implements Function1<g, o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f46184l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar) {
            super(1);
            this.f46184l = dVar;
        }

        /* renamed from: a */
        public final o0 invoke(g gVar) {
            h f10 = gVar.f(this.f46184l);
            if (f10 != null) {
                return f10.n();
            }
            return null;
        }
    }

    static final class b extends t implements Function1<u1, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f46185l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(d dVar) {
            super(1);
            this.f46185l = dVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0025, code lost:
            if (r5 != false) goto L_0x0029;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke(kotlin.reflect.jvm.internal.impl.types.u1 r5) {
            /*
                r4 = this;
                boolean r0 = kotlin.reflect.jvm.internal.impl.types.i0.a(r5)
                r1 = 1
                r2 = 0
                if (r0 != 0) goto L_0x0028
                rl.d r0 = r4.f46185l
                kotlin.reflect.jvm.internal.impl.types.f1 r5 = r5.K0()
                pl.h r5 = r5.n()
                boolean r3 = r5 instanceof pl.f1
                if (r3 == 0) goto L_0x0024
                pl.f1 r5 = (pl.f1) r5
                pl.m r5 = r5.b()
                boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r0)
                if (r5 != 0) goto L_0x0024
                r5 = 1
                goto L_0x0025
            L_0x0024:
                r5 = 0
            L_0x0025:
                if (r5 == 0) goto L_0x0028
                goto L_0x0029
            L_0x0028:
                r1 = 0
            L_0x0029:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: rl.d.b.invoke(kotlin.reflect.jvm.internal.impl.types.u1):java.lang.Boolean");
        }
    }

    public static final class c implements kotlin.reflect.jvm.internal.impl.types.f1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f46186a;

        c(d dVar) {
            this.f46186a = dVar;
        }

        @NotNull
        /* renamed from: b */
        public e1 n() {
            return this.f46186a;
        }

        @NotNull
        public List<f1> getParameters() {
            return this.f46186a.K0();
        }

        @NotNull
        public Collection<g0> i() {
            return n().s0().K0().i();
        }

        @NotNull
        public ml.h l() {
            return tm.c.j(n());
        }

        @NotNull
        public kotlin.reflect.jvm.internal.impl.types.f1 m(@NotNull g gVar) {
            return this;
        }

        public boolean o() {
            return true;
        }

        @NotNull
        public String toString() {
            return "[typealias " + n().getName().c() + ']';
        }
    }

    public d(@NotNull m mVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull f fVar, @NotNull a1 a1Var, @NotNull u uVar) {
        super(mVar, gVar, fVar, a1Var);
        this.f46181e = uVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final o0 H0() {
        kotlin.reflect.jvm.internal.impl.resolve.scopes.h hVar;
        e r10 = r();
        if (r10 == null || (hVar = r10.U()) == null) {
            hVar = h.b.f42914b;
        }
        return r1.v(this, hVar, new a(this));
    }

    @NotNull
    /* renamed from: I0 */
    public e1 a() {
        return (e1) super.a();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract n J();

    @NotNull
    public final Collection<i0> J0() {
        e r10 = r();
        if (r10 == null) {
            return r.j();
        }
        Collection<pl.d> j10 = r10.j();
        ArrayList arrayList = new ArrayList();
        for (pl.d b10 : j10) {
            i0 b11 = j0.I.b(J(), this, b10);
            if (b11 != null) {
                arrayList.add(b11);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract List<f1> K0();

    public final void L0(@NotNull List<? extends f1> list) {
        this.f46182f = list;
    }

    public <R, D> R M(@NotNull o<R, D> oVar, D d10) {
        return oVar.e(this, d10);
    }

    public boolean V() {
        return false;
    }

    @NotNull
    public u getVisibility() {
        return this.f46181e;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.types.f1 i() {
        return this.f46183g;
    }

    public boolean isExternal() {
        return false;
    }

    public boolean k0() {
        return false;
    }

    @NotNull
    public List<f1> o() {
        List<? extends f1> list = this.f46182f;
        if (list == null) {
            return null;
        }
        return list;
    }

    @NotNull
    public String toString() {
        return "typealias " + getName().c();
    }

    public boolean y() {
        return r1.c(s0(), new b(this));
    }
}
