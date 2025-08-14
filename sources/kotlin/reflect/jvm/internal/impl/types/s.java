package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

public abstract class s extends r {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o0 f43130b;

    public s(@NotNull o0 o0Var) {
        this.f43130b = o0Var;
    }

    @NotNull
    /* renamed from: R0 */
    public o0 O0(boolean z10) {
        if (z10 == L0()) {
            return this;
        }
        return T0().R0(z10).S0(J0());
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        if (b1Var != J0()) {
            return new q0(this, b1Var);
        }
        return this;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public o0 T0() {
        return this.f43130b;
    }
}
