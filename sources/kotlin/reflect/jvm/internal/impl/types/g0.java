package kotlin.reflect.jvm.internal.impl.types;

import dn.i;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.a;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.checker.q;
import org.jetbrains.annotations.NotNull;

public abstract class g0 implements a, i {

    /* renamed from: a  reason: collision with root package name */
    private int f43062a;

    private g0() {
    }

    public /* synthetic */ g0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final int H0() {
        if (i0.a(this)) {
            return super.hashCode();
        }
        return (((K0().hashCode() * 31) + I0().hashCode()) * 31) + (L0() ? 1 : 0);
    }

    @NotNull
    public abstract List<j1> I0();

    @NotNull
    public abstract b1 J0();

    @NotNull
    public abstract f1 K0();

    public abstract boolean L0();

    @NotNull
    public abstract g0 M0(@NotNull g gVar);

    @NotNull
    public abstract u1 N0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (L0() != g0Var.L0() || !q.f42971a.a(N0(), g0Var.N0())) {
            return false;
        }
        return true;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.g getAnnotations() {
        return k.a(J0());
    }

    public final int hashCode() {
        int i10 = this.f43062a;
        if (i10 != 0) {
            return i10;
        }
        int H0 = H0();
        this.f43062a = H0;
        return H0;
    }

    @NotNull
    public abstract h m();
}
