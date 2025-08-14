package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.g;
import ml.h;
import org.jetbrains.annotations.NotNull;

public final class t0 extends k1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g0 f43131a;

    public t0(@NotNull h hVar) {
        this.f43131a = hVar.I();
    }

    public boolean a() {
        return true;
    }

    @NotNull
    public v1 b() {
        return v1.OUT_VARIANCE;
    }

    @NotNull
    public g0 getType() {
        return this.f43131a;
    }

    @NotNull
    public j1 m(@NotNull g gVar) {
        return this;
    }
}
