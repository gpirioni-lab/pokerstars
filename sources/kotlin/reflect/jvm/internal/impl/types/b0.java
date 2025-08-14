package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.renderer.f;
import kotlin.reflect.jvm.internal.impl.types.checker.e;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import sk.r;

public final class b0 extends a0 implements n {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f42933e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    public static boolean f42934f;

    /* renamed from: d  reason: collision with root package name */
    private boolean f42935d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b0(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        super(o0Var, o0Var2);
    }

    private final void W0() {
        if (f42934f && !this.f42935d) {
            this.f42935d = true;
            d0.b(S0());
            d0.b(T0());
            Intrinsics.a(S0(), T0());
            e.f42952a.d(S0(), T0());
        }
    }

    public boolean D0() {
        if (!(S0().K0().n() instanceof f1) || !Intrinsics.a(S0().K0(), T0().K0())) {
            return false;
        }
        return true;
    }

    @NotNull
    public u1 O0(boolean z10) {
        return h0.d(S0().R0(z10), T0().R0(z10));
    }

    @NotNull
    public u1 Q0(@NotNull b1 b1Var) {
        return h0.d(S0().S0(b1Var), T0().S0(b1Var));
    }

    @NotNull
    public o0 R0() {
        W0();
        return S0();
    }

    @NotNull
    public String U0(@NotNull c cVar, @NotNull f fVar) {
        if (!fVar.i()) {
            return cVar.t(cVar.w(S0()), cVar.w(T0()), en.a.i(this));
        }
        return '(' + cVar.w(S0()) + ".." + cVar.w(T0()) + ')';
    }

    @NotNull
    /* renamed from: V0 */
    public a0 P0(@NotNull g gVar) {
        return new b0((o0) gVar.h(S0()), (o0) gVar.h(T0()));
    }

    @NotNull
    public g0 i0(@NotNull g0 g0Var) {
        u1 u1Var;
        u1 N0 = g0Var.N0();
        if (N0 instanceof a0) {
            u1Var = N0;
        } else if (N0 instanceof o0) {
            o0 o0Var = (o0) N0;
            u1Var = h0.d(o0Var, o0Var.R0(true));
        } else {
            throw new r();
        }
        return t1.b(u1Var, N0);
    }

    @NotNull
    public String toString() {
        return '(' + S0() + ".." + T0() + ')';
    }
}
