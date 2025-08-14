package rm;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class w extends b {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g0 f46378c;

    static final class a extends t implements Function1<h0, g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g0 f46379l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g0 g0Var) {
            super(1);
            this.f46379l = g0Var;
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull h0 h0Var) {
            return this.f46379l;
        }
    }

    public w(@NotNull List<? extends g<?>> list, @NotNull g0 g0Var) {
        super(list, new a(g0Var));
        this.f46378c = g0Var;
    }

    @NotNull
    public final g0 c() {
        return this.f46378c;
    }
}
