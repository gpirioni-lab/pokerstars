package tl;

import em.g;
import em.u;
import java.util.Set;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;
import ul.l;
import ul.w;
import xl.p;

public final class d implements p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ClassLoader f46516a;

    public d(@NotNull ClassLoader classLoader) {
        this.f46516a = classLoader;
    }

    public Set<String> a(@NotNull c cVar) {
        return null;
    }

    public u b(@NotNull c cVar, boolean z10) {
        return new w(cVar);
    }

    public g c(@NotNull p.a aVar) {
        b a10 = aVar.a();
        c h10 = a10.h();
        String K = r.K(a10.i().b(), '.', '$', false, 4, (Object) null);
        if (!h10.d()) {
            K = h10.b() + '.' + K;
        }
        Class<?> a11 = e.a(this.f46516a, K);
        if (a11 != null) {
            return new l(a11);
        }
        return null;
    }
}
