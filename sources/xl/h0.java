package xl;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.o0;
import ml.h;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.t0;
import pl.u0;
import pl.z0;

public final class h0 {

    static final class a extends t implements Function1<pl.b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46822l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull pl.b bVar) {
            return Boolean.valueOf(i.f46825a.b(tm.c.s(bVar)));
        }
    }

    static final class b extends t implements Function1<pl.b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f46823l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull pl.b bVar) {
            return Boolean.valueOf(e.f46808n.j((z0) bVar));
        }
    }

    static final class c extends t implements Function1<pl.b, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f46824l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull pl.b bVar) {
            return Boolean.valueOf(h.g0(bVar) && f.m(bVar) != null);
        }
    }

    public static final boolean a(@NotNull pl.b bVar) {
        return d(bVar) != null;
    }

    public static final String b(@NotNull pl.b bVar) {
        pl.b s10;
        f i10;
        pl.b c10 = c(bVar);
        if (c10 == null || (s10 = tm.c.s(c10)) == null) {
            return null;
        }
        if (s10 instanceof u0) {
            return i.f46825a.a(s10);
        }
        if (!(s10 instanceof z0) || (i10 = e.f46808n.i((z0) s10)) == null) {
            return null;
        }
        return i10.c();
    }

    private static final pl.b c(pl.b bVar) {
        if (h.g0(bVar)) {
            return d(bVar);
        }
        return null;
    }

    public static final <T extends pl.b> T d(@NotNull T t10) {
        boolean z10;
        if (!i0.f46827a.g().contains(t10.getName()) && !g.f46817a.d().contains(tm.c.s(t10).getName())) {
            return null;
        }
        if (t10 instanceof u0) {
            z10 = true;
        } else {
            z10 = t10 instanceof t0;
        }
        if (z10) {
            return tm.c.f(t10, false, a.f46822l, 1, (Object) null);
        }
        if (t10 instanceof z0) {
            return tm.c.f(t10, false, b.f46823l, 1, (Object) null);
        }
        return null;
    }

    public static final <T extends pl.b> T e(@NotNull T t10) {
        T d10 = d(t10);
        if (d10 != null) {
            return d10;
        }
        if (!f.f46814n.l(t10.getName())) {
            return null;
        }
        return tm.c.f(t10, false, c.f46824l, 1, (Object) null);
    }

    public static final boolean f(@NotNull e eVar, @NotNull pl.a aVar) {
        o0 n10 = ((e) aVar.b()).n();
        e s10 = pm.e.s(eVar);
        while (true) {
            boolean z10 = false;
            if (s10 == null) {
                return false;
            }
            if (!(s10 instanceof zl.c)) {
                if (kotlin.reflect.jvm.internal.impl.types.checker.t.b(s10.n(), n10) != null) {
                    z10 = true;
                }
                if (z10) {
                    return !h.g0(s10);
                }
            }
            s10 = pm.e.s(s10);
        }
    }

    public static final boolean g(@NotNull pl.b bVar) {
        return tm.c.s(bVar).b() instanceof zl.c;
    }

    public static final boolean h(@NotNull pl.b bVar) {
        return g(bVar) || h.g0(bVar);
    }
}
