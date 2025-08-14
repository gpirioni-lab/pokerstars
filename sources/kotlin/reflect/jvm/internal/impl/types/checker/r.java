package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;

final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g0 f42972a;

    /* renamed from: b  reason: collision with root package name */
    private final r f42973b;

    public r(@NotNull g0 g0Var, r rVar) {
        this.f42972a = g0Var;
        this.f42973b = rVar;
    }

    public final r a() {
        return this.f42973b;
    }

    @NotNull
    public final g0 b() {
        return this.f42972a;
    }
}
