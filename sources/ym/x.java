package ym;

import im.m;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import km.a;
import km.c;
import kotlin.jvm.functions.Function1;
import nm.b;
import org.jetbrains.annotations.NotNull;
import pl.a1;

public final class x implements h {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f47067a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a f47068b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function1<b, a1> f47069c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<b, im.c> f47070d;

    public x(@NotNull m mVar, @NotNull c cVar, @NotNull a aVar, @NotNull Function1<? super b, ? extends a1> function1) {
        this.f47067a = cVar;
        this.f47068b = aVar;
        this.f47069c = function1;
        List<im.c> E = mVar.E();
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(E, 10)), 16));
        for (T next : E) {
            linkedHashMap.put(w.a(this.f47067a, ((im.c) next).z0()), next);
        }
        this.f47070d = linkedHashMap;
    }

    public g a(@NotNull b bVar) {
        im.c cVar = this.f47070d.get(bVar);
        if (cVar == null) {
            return null;
        }
        return new g(this.f47067a, cVar, this.f47068b, this.f47069c.invoke(bVar));
    }

    @NotNull
    public final Collection<b> b() {
        return this.f47070d.keySet();
    }
}
