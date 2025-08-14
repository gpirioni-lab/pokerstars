package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import org.jetbrains.annotations.NotNull;
import pl.m;

public interface a1 {

    public static final class a {
        public static /* synthetic */ b1 a(a1 a1Var, g gVar, f1 f1Var, m mVar, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 2) != 0) {
                    f1Var = null;
                }
                if ((i10 & 4) != 0) {
                    mVar = null;
                }
                return a1Var.a(gVar, f1Var, mVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
        }
    }

    @NotNull
    b1 a(@NotNull g gVar, f1 f1Var, m mVar);
}
