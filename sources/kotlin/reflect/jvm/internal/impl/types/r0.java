package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;

public final class r0 extends r implements s1 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o0 f43123b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g0 f43124c;

    public r0(@NotNull o0 o0Var, @NotNull g0 g0Var) {
        this.f43123b = o0Var;
        this.f43124c = g0Var;
    }

    @NotNull
    /* renamed from: R0 */
    public o0 O0(boolean z10) {
        return (o0) t1.d(getOrigin().R0(z10), f0().N0().O0(z10));
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        return (o0) t1.d(getOrigin().S0(b1Var), f0());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public o0 T0() {
        return this.f43123b;
    }

    @NotNull
    /* renamed from: W0 */
    public o0 getOrigin() {
        return T0();
    }

    @NotNull
    /* renamed from: X0 */
    public r0 U0(@NotNull g gVar) {
        return new r0((o0) gVar.h(T0()), gVar.h(f0()));
    }

    @NotNull
    /* renamed from: Y0 */
    public r0 V0(@NotNull o0 o0Var) {
        return new r0(o0Var, f0());
    }

    @NotNull
    public g0 f0() {
        return this.f43124c;
    }

    @NotNull
    public String toString() {
        return "[@EnhancedForWarnings(" + f0() + ")] " + getOrigin();
    }
}
