package ym;

import bn.n;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import rl.z;

public abstract class o extends z {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final n f47020g;

    public o(@NotNull c cVar, @NotNull n nVar, @NotNull h0 h0Var) {
        super(h0Var, cVar);
        this.f47020g = nVar;
    }

    @NotNull
    public abstract h H0();

    public boolean I0(@NotNull f fVar) {
        h m10 = m();
        if (!(m10 instanceof an.h) || !((an.h) m10).q().contains(fVar)) {
            return false;
        }
        return true;
    }

    public abstract void J0(@NotNull k kVar);
}
