package wm;

import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a;

public final class c extends a implements f {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f46699c;

    /* renamed from: d  reason: collision with root package name */
    private final f f46700d;

    public c(@NotNull a aVar, @NotNull g0 g0Var, f fVar, g gVar) {
        super(g0Var, gVar);
        this.f46699c = aVar;
        this.f46700d = fVar;
    }

    public f a() {
        return this.f46700d;
    }

    @NotNull
    public a d() {
        return this.f46699c;
    }

    @NotNull
    public String toString() {
        return "Cxt { " + d() + " }";
    }
}
