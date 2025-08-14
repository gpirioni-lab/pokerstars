package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.e;
import rm.g;

public interface c {

    public static final class a {
        public static nm.c a(@NotNull c cVar) {
            e i10 = tm.c.i(cVar);
            if (i10 == null) {
                return null;
            }
            if (k.m(i10)) {
                i10 = null;
            }
            if (i10 != null) {
                return tm.c.h(i10);
            }
            return null;
        }
    }

    @NotNull
    Map<f, g<?>> a();

    nm.c f();

    @NotNull
    a1 getSource();

    @NotNull
    g0 getType();
}
