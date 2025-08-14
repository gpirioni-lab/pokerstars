package ln;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class d0 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f43737a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<Throwable, Unit> f43738b;

    public d0(Object obj, @NotNull Function1<? super Throwable, Unit> function1) {
        this.f43737a = obj;
        this.f43738b = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.a(this.f43737a, d0Var.f43737a) && Intrinsics.a(this.f43738b, d0Var.f43738b);
    }

    public int hashCode() {
        Object obj = this.f43737a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f43738b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CompletedWithCancellation(result=" + this.f43737a + ", onCancellation=" + this.f43738b + ')';
    }
}
