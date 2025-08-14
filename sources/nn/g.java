package nn;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class g {
    @NotNull
    public static final <E> d<E> a(int i10, @NotNull a aVar, Function1<? super E, Unit> function1) {
        d<E> oVar;
        if (i10 != -2) {
            boolean z10 = false;
            if (i10 == -1) {
                if (aVar == a.SUSPEND) {
                    z10 = true;
                }
                if (z10) {
                    return new o(1, a.DROP_OLDEST, function1);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            } else if (i10 != 0) {
                if (i10 == Integer.MAX_VALUE) {
                    return new b(Integer.MAX_VALUE, function1);
                }
                if (aVar == a.SUSPEND) {
                    return new b(i10, function1);
                }
                return new o(i10, aVar, function1);
            } else if (aVar == a.SUSPEND) {
                oVar = new b<>(0, function1);
            } else {
                oVar = new o<>(1, aVar, function1);
            }
        } else if (aVar == a.SUSPEND) {
            oVar = new b<>(d.f44188d0.a(), function1);
        } else {
            oVar = new o<>(1, aVar, function1);
        }
        return oVar;
    }

    public static /* synthetic */ d b(int i10, a aVar, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        return a(i10, aVar, function1);
    }
}
