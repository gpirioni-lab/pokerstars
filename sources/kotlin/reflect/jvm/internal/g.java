package kotlin.reflect.jvm.internal;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import pl.y;
import rl.l;

public class g extends l<KCallableImpl<?>, Unit> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final o f42619a;

    public g(@NotNull o oVar) {
        this.f42619a = oVar;
    }

    @NotNull
    /* renamed from: p */
    public KCallableImpl<?> a(@NotNull y yVar, @NotNull Unit unit) {
        return new p(this.f42619a, yVar);
    }

    @NotNull
    /* renamed from: q */
    public KCallableImpl<?> d(@NotNull u0 u0Var, @NotNull Unit unit) {
        int i10;
        int i11 = 0;
        if (u0Var.I() != null) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (u0Var.L() != null) {
            i11 = 1;
        }
        int i12 = i10 + i11;
        if (u0Var.K()) {
            if (i12 == 0) {
                return new KMutableProperty0Impl(this.f42619a, u0Var);
            }
            if (i12 == 1) {
                return new KMutableProperty1Impl(this.f42619a, u0Var);
            }
            if (i12 == 2) {
                return new q(this.f42619a, u0Var);
            }
        } else if (i12 == 0) {
            return new KProperty0Impl(this.f42619a, u0Var);
        } else {
            if (i12 == 1) {
                return new KProperty1Impl(this.f42619a, u0Var);
            }
            if (i12 == 2) {
                return new KProperty2Impl(this.f42619a, u0Var);
            }
        }
        throw new x("Unsupported property: " + u0Var);
    }
}
