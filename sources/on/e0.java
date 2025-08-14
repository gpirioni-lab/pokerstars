package on;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import pn.d;

public final class e0 extends d<c0<?>> {

    /* renamed from: a  reason: collision with root package name */
    public long f44407a = -1;

    /* renamed from: b  reason: collision with root package name */
    public kotlin.coroutines.d<? super Unit> f44408b;

    /* renamed from: c */
    public boolean a(@NotNull c0<?> c0Var) {
        if (this.f44407a >= 0) {
            return false;
        }
        this.f44407a = c0Var.Y();
        return true;
    }

    @NotNull
    /* renamed from: d */
    public kotlin.coroutines.d<Unit>[] b(@NotNull c0<?> c0Var) {
        long j10 = this.f44407a;
        this.f44407a = -1;
        this.f44408b = null;
        return c0Var.X(j10);
    }
}
