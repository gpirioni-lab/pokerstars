package ol;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import ml.h;
import ml.k;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;
import pl.e;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f44310a = new d();

    private d() {
    }

    public static /* synthetic */ e f(d dVar, c cVar, h hVar, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        return dVar.e(cVar, hVar, num);
    }

    @NotNull
    public final e a(@NotNull e eVar) {
        c o10 = c.f44290a.o(pm.e.m(eVar));
        if (o10 != null) {
            return tm.c.j(eVar).o(o10);
        }
        throw new IllegalArgumentException("Given class " + eVar + " is not a " + "mutable" + " collection");
    }

    @NotNull
    public final e b(@NotNull e eVar) {
        c p10 = c.f44290a.p(pm.e.m(eVar));
        if (p10 != null) {
            return tm.c.j(eVar).o(p10);
        }
        throw new IllegalArgumentException("Given class " + eVar + " is not a " + "read-only" + " collection");
    }

    public final boolean c(@NotNull e eVar) {
        return c.f44290a.k(pm.e.m(eVar));
    }

    public final boolean d(@NotNull e eVar) {
        return c.f44290a.l(pm.e.m(eVar));
    }

    public final e e(@NotNull c cVar, @NotNull h hVar, Integer num) {
        b bVar;
        if (num == null || !Intrinsics.a(cVar, c.f44290a.h())) {
            bVar = c.f44290a.m(cVar);
        } else {
            bVar = k.a(num.intValue());
        }
        if (bVar != null) {
            return hVar.o(bVar.b());
        }
        return null;
    }

    @NotNull
    public final Collection<e> g(@NotNull c cVar, @NotNull h hVar) {
        e f10 = f(this, cVar, hVar, (Integer) null, 4, (Object) null);
        if (f10 == null) {
            return t0.e();
        }
        c p10 = c.f44290a.p(tm.c.m(f10));
        if (p10 == null) {
            return s0.d(f10);
        }
        return r.m(f10, hVar.o(p10));
    }
}
