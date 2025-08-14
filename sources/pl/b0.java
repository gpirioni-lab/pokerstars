package pl;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

public final class b0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final g0<c0> f45489a = new g0<>("InvalidModuleNotifier");

    public static final void a(@NotNull h0 h0Var) {
        Unit unit;
        c0 c0Var = (c0) h0Var.C0(f45489a);
        if (c0Var != null) {
            c0Var.a(h0Var);
            unit = Unit.f39065a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new a0("Accessing invalid module descriptor " + h0Var);
        }
    }
}
