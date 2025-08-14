package fm;

import en.a;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.l0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.r;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.t1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import org.jetbrains.annotations.NotNull;

public final class g extends r implements l0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o0 f41528b;

    public g(@NotNull o0 o0Var) {
        this.f41528b = o0Var;
    }

    private final o0 W0(o0 o0Var) {
        o0 R0 = o0Var.R0(false);
        if (!a.t(o0Var)) {
            return R0;
        }
        return new g(R0);
    }

    public boolean D0() {
        return true;
    }

    public boolean L0() {
        return false;
    }

    @NotNull
    /* renamed from: R0 */
    public o0 O0(boolean z10) {
        return z10 ? T0().R0(true) : this;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public o0 T0() {
        return this.f41528b;
    }

    @NotNull
    /* renamed from: X0 */
    public g S0(@NotNull b1 b1Var) {
        return new g(T0().S0(b1Var));
    }

    @NotNull
    /* renamed from: Y0 */
    public g V0(@NotNull o0 o0Var) {
        return new g(o0Var);
    }

    @NotNull
    public g0 i0(@NotNull g0 g0Var) {
        u1 N0 = g0Var.N0();
        if (!a.t(N0) && !r1.l(N0)) {
            return N0;
        }
        if (N0 instanceof o0) {
            return W0((o0) N0);
        }
        if (N0 instanceof a0) {
            a0 a0Var = (a0) N0;
            return t1.d(h0.d(W0(a0Var.S0()), W0(a0Var.T0())), t1.a(N0));
        }
        throw new IllegalStateException(("Incorrect type: " + N0).toString());
    }
}
