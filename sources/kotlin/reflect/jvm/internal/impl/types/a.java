package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;

public final class a extends r {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o0 f42929b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final o0 f42930c;

    public a(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        this.f42929b = o0Var;
        this.f42930c = o0Var2;
    }

    @NotNull
    public final o0 F() {
        return T0();
    }

    @NotNull
    /* renamed from: S0 */
    public o0 Q0(@NotNull b1 b1Var) {
        return new a(T0().S0(b1Var), this.f42930c);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public o0 T0() {
        return this.f42929b;
    }

    @NotNull
    public final o0 W0() {
        return this.f42930c;
    }

    @NotNull
    /* renamed from: X0 */
    public a R0(boolean z10) {
        return new a(T0().R0(z10), this.f42930c.R0(z10));
    }

    @NotNull
    /* renamed from: Y0 */
    public a U0(@NotNull g gVar) {
        return new a((o0) gVar.h(T0()), (o0) gVar.h(this.f42930c));
    }

    @NotNull
    /* renamed from: Z0 */
    public a V0(@NotNull o0 o0Var) {
        return new a(o0Var, this.f42930c);
    }
}
