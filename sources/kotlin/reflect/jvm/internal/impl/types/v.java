package kotlin.reflect.jvm.internal.impl.types;

import dn.f;
import en.a;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import ml.h;
import org.jetbrains.annotations.NotNull;

public final class v extends a0 implements f {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final b1 f43136d;

    public v(@NotNull h hVar, @NotNull b1 b1Var) {
        super(hVar.H(), hVar.I());
        this.f43136d = b1Var;
    }

    @NotNull
    public b1 J0() {
        return this.f43136d;
    }

    public boolean L0() {
        return false;
    }

    @NotNull
    public o0 R0() {
        return T0();
    }

    @NotNull
    public String U0(@NotNull c cVar, @NotNull kotlin.reflect.jvm.internal.impl.renderer.f fVar) {
        return "dynamic";
    }

    @NotNull
    /* renamed from: V0 */
    public v O0(boolean z10) {
        return this;
    }

    @NotNull
    /* renamed from: W0 */
    public v P0(@NotNull g gVar) {
        return this;
    }

    @NotNull
    /* renamed from: X0 */
    public v Q0(@NotNull b1 b1Var) {
        return new v(a.i(R0()), b1Var);
    }
}
