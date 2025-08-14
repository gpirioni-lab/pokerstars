package cm;

import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public final class b {
    @NotNull
    public static final a a(@NotNull q1 q1Var, boolean z10, boolean z11, f1 f1Var) {
        Set set;
        if (f1Var != null) {
            set = s0.d(f1Var);
        } else {
            set = null;
        }
        return new a(q1Var, (c) null, z11, z10, set, (o0) null, 34, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ a b(q1 q1Var, boolean z10, boolean z11, f1 f1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            f1Var = null;
        }
        return a(q1Var, z10, z11, f1Var);
    }
}
