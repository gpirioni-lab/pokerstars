package wm;

import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;

public final class b extends a implements f {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final e f46697c;

    /* renamed from: d  reason: collision with root package name */
    private final f f46698d;

    public b(@NotNull e eVar, @NotNull g0 g0Var, f fVar, g gVar) {
        super(g0Var, gVar);
        this.f46697c = eVar;
        this.f46698d = fVar;
    }

    public f a() {
        return this.f46698d;
    }

    @NotNull
    public String toString() {
        return getType() + ": Ctx { " + this.f46697c + " }";
    }
}
