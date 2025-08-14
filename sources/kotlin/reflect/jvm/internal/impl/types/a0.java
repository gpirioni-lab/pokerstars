package kotlin.reflect.jvm.internal.impl.types;

import dn.g;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.renderer.f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import org.jetbrains.annotations.NotNull;

public abstract class a0 extends u1 implements g {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o0 f42931b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final o0 f42932c;

    public a0(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        super((DefaultConstructorMarker) null);
        this.f42931b = o0Var;
        this.f42932c = o0Var2;
    }

    @NotNull
    public List<j1> I0() {
        return R0().I0();
    }

    @NotNull
    public b1 J0() {
        return R0().J0();
    }

    @NotNull
    public f1 K0() {
        return R0().K0();
    }

    public boolean L0() {
        return R0().L0();
    }

    @NotNull
    public abstract o0 R0();

    @NotNull
    public final o0 S0() {
        return this.f42931b;
    }

    @NotNull
    public final o0 T0() {
        return this.f42932c;
    }

    @NotNull
    public abstract String U0(@NotNull c cVar, @NotNull f fVar);

    @NotNull
    public h m() {
        return R0().m();
    }

    @NotNull
    public String toString() {
        return c.f42802j.w(this);
    }
}
