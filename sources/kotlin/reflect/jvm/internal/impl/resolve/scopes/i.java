package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import jn.e;
import kotlin.jvm.functions.Function1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h;
import pl.m;
import pl.u0;
import pl.z0;
import wl.b;

public abstract class i implements h {
    @NotNull
    public Set<f> a() {
        Collection<m> g10 = g(d.f42892v, e.a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (T next : g10) {
            if (next instanceof z0) {
                linkedHashSet.add(((z0) next).getName());
            }
        }
        return linkedHashSet;
    }

    @NotNull
    public Collection<? extends z0> b(@NotNull f fVar, @NotNull b bVar) {
        return r.j();
    }

    @NotNull
    public Collection<? extends u0> c(@NotNull f fVar, @NotNull b bVar) {
        return r.j();
    }

    @NotNull
    public Set<f> d() {
        Collection<m> g10 = g(d.f42893w, e.a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (T next : g10) {
            if (next instanceof z0) {
                linkedHashSet.add(((z0) next).getName());
            }
        }
        return linkedHashSet;
    }

    public h e(@NotNull f fVar, @NotNull b bVar) {
        return null;
    }

    public Set<f> f() {
        return null;
    }

    @NotNull
    public Collection<m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1) {
        return r.j();
    }
}
