package ln;

import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

final class y<T> extends g2 implements x<T> {
    public y(y1 y1Var) {
        super(true);
        m0(y1Var);
    }

    public Object L(@NotNull d<? super T> dVar) {
        Object F = F(dVar);
        Object unused = d.f();
        return F;
    }

    public boolean b0(@NotNull Throwable th2) {
        return s0(new c0(th2, false, 2, (DefaultConstructorMarker) null));
    }

    public boolean c0(T t10) {
        return s0(t10);
    }

    public boolean e0() {
        return true;
    }

    public T m() {
        return U();
    }
}
