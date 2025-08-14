package rl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.h0;
import pl.l0;
import pl.o;

public abstract class z extends k implements l0 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final c f46351e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final String f46352f;

    public z(@NotNull h0 h0Var, @NotNull c cVar) {
        super(h0Var, g.W.b(), cVar.h(), a1.f45488a);
        this.f46351e = cVar;
        this.f46352f = "package " + cVar + " of " + h0Var;
    }

    public <R, D> R M(@NotNull o<R, D> oVar, D d10) {
        return oVar.g(this, d10);
    }

    @NotNull
    public final c f() {
        return this.f46351e;
    }

    @NotNull
    public a1 getSource() {
        return a1.f45488a;
    }

    @NotNull
    public String toString() {
        return this.f46352f;
    }

    @NotNull
    public h0 b() {
        return (h0) super.b();
    }
}
