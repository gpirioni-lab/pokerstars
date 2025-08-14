package fn;

import kotlin.reflect.jvm.internal.impl.types.checker.e;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.f1;

final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final f1 f41597a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g0 f41598b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g0 f41599c;

    public c(@NotNull f1 f1Var, @NotNull g0 g0Var, @NotNull g0 g0Var2) {
        this.f41597a = f1Var;
        this.f41598b = g0Var;
        this.f41599c = g0Var2;
    }

    @NotNull
    public final g0 a() {
        return this.f41598b;
    }

    @NotNull
    public final g0 b() {
        return this.f41599c;
    }

    @NotNull
    public final f1 c() {
        return this.f41597a;
    }

    public final boolean d() {
        return e.f42952a.d(this.f41598b, this.f41599c);
    }
}
