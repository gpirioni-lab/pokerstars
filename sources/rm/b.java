package rm;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public class b extends g<List<? extends g<?>>> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<h0, g0> f46353b;

    public b(@NotNull List<? extends g<?>> list, @NotNull Function1<? super h0, ? extends g0> function1) {
        super(list);
        this.f46353b = function1;
    }

    @NotNull
    public g0 a(@NotNull h0 h0Var) {
        g0 invoke = this.f46353b.invoke(h0Var);
        if (!h.c0(invoke) && !h.q0(invoke)) {
            h.D0(invoke);
        }
        return invoke;
    }
}
