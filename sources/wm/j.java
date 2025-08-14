package wm;

import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;

public class j extends a {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public j(@NotNull g0 g0Var) {
        this(g0Var, (g) null);
        if (g0Var == null) {
            c(0);
        }
    }

    private static /* synthetic */ void c(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 2) {
            objArr[0] = SessionDescription.ATTR_TYPE;
        } else {
            objArr[0] = "newType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (i10 != 2) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "replaceType";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public String toString() {
        return "{Transient} : " + getType();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private j(@NotNull g0 g0Var, g gVar) {
        super(g0Var, gVar);
        if (g0Var == null) {
            c(1);
        }
    }
}
