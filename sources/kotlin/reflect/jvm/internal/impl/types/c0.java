package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.renderer.f;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;

public final class c0 extends a0 implements s1 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a0 f42939d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final g0 f42940e;

    public c0(@NotNull a0 a0Var, @NotNull g0 g0Var) {
        super(a0Var.S0(), a0Var.T0());
        this.f42939d = a0Var;
        this.f42940e = g0Var;
    }

    @NotNull
    public u1 O0(boolean z10) {
        return t1.d(getOrigin().O0(z10), f0().N0().O0(z10));
    }

    @NotNull
    public u1 Q0(@NotNull b1 b1Var) {
        return t1.d(getOrigin().Q0(b1Var), f0());
    }

    @NotNull
    public o0 R0() {
        return getOrigin().R0();
    }

    @NotNull
    public String U0(@NotNull c cVar, @NotNull f fVar) {
        if (fVar.d()) {
            return cVar.w(f0());
        }
        return getOrigin().U0(cVar, fVar);
    }

    @NotNull
    /* renamed from: V0 */
    public a0 getOrigin() {
        return this.f42939d;
    }

    @NotNull
    /* renamed from: W0 */
    public c0 P0(@NotNull g gVar) {
        return new c0((a0) gVar.h(getOrigin()), gVar.h(f0()));
    }

    @NotNull
    public g0 f0() {
        return this.f42940e;
    }

    @NotNull
    public String toString() {
        return "[@EnhancedForWarnings(" + f0() + ")] " + getOrigin();
    }
}
