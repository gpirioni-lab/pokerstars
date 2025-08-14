package tl;

import gm.q;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ml.k;
import mm.e;
import nm.b;
import nm.c;
import org.jetbrains.annotations.NotNull;
import zm.a;
import zm.d;

public final class g implements q {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ClassLoader f46520a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final d f46521b = new d();

    public g(@NotNull ClassLoader classLoader) {
        this.f46520a = classLoader;
    }

    private final q.a d(String str) {
        f a10;
        Class<?> a11 = e.a(this.f46520a, str);
        if (a11 == null || (a10 = f.f46517c.a(a11)) == null) {
            return null;
        }
        return new q.a.b(a10, (byte[]) null, 2, (DefaultConstructorMarker) null);
    }

    public q.a a(@NotNull em.g gVar, @NotNull e eVar) {
        String b10;
        c f10 = gVar.f();
        if (f10 == null || (b10 = f10.b()) == null) {
            return null;
        }
        return d(b10);
    }

    public InputStream b(@NotNull c cVar) {
        if (!cVar.i(k.f43919u)) {
            return null;
        }
        return this.f46521b.a(a.f47130r.r(cVar));
    }

    public q.a c(@NotNull b bVar, @NotNull e eVar) {
        return d(h.b(bVar));
    }
}
