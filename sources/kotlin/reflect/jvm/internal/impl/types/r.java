package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import org.jetbrains.annotations.NotNull;

public abstract class r extends o0 {
    @NotNull
    public List<j1> I0() {
        return T0().I0();
    }

    @NotNull
    public b1 J0() {
        return T0().J0();
    }

    @NotNull
    public f1 K0() {
        return T0().K0();
    }

    public boolean L0() {
        return T0().L0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract o0 T0();

    @NotNull
    /* renamed from: U0 */
    public o0 P0(@NotNull g gVar) {
        return V0((o0) gVar.h(T0()));
    }

    @NotNull
    public abstract r V0(@NotNull o0 o0Var);

    @NotNull
    public h m() {
        return T0().m();
    }
}
