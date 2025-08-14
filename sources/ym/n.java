package ym;

import nm.b;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import pl.m0;
import pl.o0;

public final class n implements h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m0 f47019a;

    public n(@NotNull m0 m0Var) {
        this.f47019a = m0Var;
    }

    public g a(@NotNull b bVar) {
        g a10;
        for (l0 next : o0.c(this.f47019a, bVar.h())) {
            if ((next instanceof o) && (a10 = ((o) next).H0().a(bVar)) != null) {
                return a10;
            }
        }
        return null;
    }
}
