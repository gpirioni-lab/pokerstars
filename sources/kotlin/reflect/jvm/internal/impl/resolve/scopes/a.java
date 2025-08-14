package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h;
import pl.m;
import pl.u0;
import pl.z0;
import wl.b;

public abstract class a implements h {
    @NotNull
    public Set<f> a() {
        return i().a();
    }

    @NotNull
    public Collection<z0> b(@NotNull f fVar, @NotNull b bVar) {
        return i().b(fVar, bVar);
    }

    @NotNull
    public Collection<u0> c(@NotNull f fVar, @NotNull b bVar) {
        return i().c(fVar, bVar);
    }

    @NotNull
    public Set<f> d() {
        return i().d();
    }

    public h e(@NotNull f fVar, @NotNull b bVar) {
        return i().e(fVar, bVar);
    }

    public Set<f> f() {
        return i().f();
    }

    @NotNull
    public Collection<m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1) {
        return i().g(dVar, function1);
    }

    @NotNull
    public final h h() {
        if (i() instanceof a) {
            return ((a) i()).h();
        }
        return i();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract h i();
}
