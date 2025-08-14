package xl;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ml.h;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.b;
import tm.c;

public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final i f46825a = new i();

    static final class a extends t implements Function1<b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46826l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull b bVar) {
            return Boolean.valueOf(i.f46825a.b(bVar));
        }
    }

    private i() {
    }

    private final boolean c(b bVar) {
        if (z.X(g.f46817a.c(), c.h(bVar)) && bVar.h().isEmpty()) {
            return true;
        }
        if (!h.g0(bVar)) {
            return false;
        }
        Collection<? extends b> e10 = bVar.e();
        if (!e10.isEmpty()) {
            for (b b10 : e10) {
                if (f46825a.b(b10)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String a(@NotNull b bVar) {
        f fVar;
        h.g0(bVar);
        b f10 = c.f(c.s(bVar), false, a.f46826l, 1, (Object) null);
        if (f10 == null || (fVar = g.f46817a.a().get(c.l(f10))) == null) {
            return null;
        }
        return fVar.c();
    }

    public final boolean b(@NotNull b bVar) {
        if (!g.f46817a.d().contains(bVar.getName())) {
            return false;
        }
        return c(bVar);
    }
}
