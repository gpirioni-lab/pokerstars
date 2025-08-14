package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import org.jetbrains.annotations.NotNull;
import pl.m;

public final class o implements a1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o f43109a = new o();

    private o() {
    }

    @NotNull
    public b1 a(@NotNull g gVar, f1 f1Var, m mVar) {
        if (gVar.isEmpty()) {
            return b1.f42936b.h();
        }
        return b1.f42936b.g(q.e(new j(gVar)));
    }
}
