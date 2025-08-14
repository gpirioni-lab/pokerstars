package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import org.jetbrains.annotations.NotNull;

public abstract class w1 extends g0 {
    public w1() {
        super((DefaultConstructorMarker) null);
    }

    @NotNull
    public List<j1> I0() {
        return O0().I0();
    }

    @NotNull
    public b1 J0() {
        return O0().J0();
    }

    @NotNull
    public f1 K0() {
        return O0().K0();
    }

    public boolean L0() {
        return O0().L0();
    }

    @NotNull
    public final u1 N0() {
        g0 O0 = O0();
        while (O0 instanceof w1) {
            O0 = ((w1) O0).O0();
        }
        return (u1) O0;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract g0 O0();

    public boolean P0() {
        return true;
    }

    @NotNull
    public h m() {
        return O0().m();
    }

    @NotNull
    public String toString() {
        if (P0()) {
            return O0().toString();
        }
        return "<Not computed yet>";
    }
}
