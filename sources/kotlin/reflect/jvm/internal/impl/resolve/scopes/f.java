package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.e1;
import pl.h;
import pl.i;
import pl.m;
import wl.b;

public final class f extends i {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h f42907b;

    public f(@NotNull h hVar) {
        this.f42907b = hVar;
    }

    @NotNull
    public Set<nm.f> a() {
        return this.f42907b.a();
    }

    @NotNull
    public Set<nm.f> d() {
        return this.f42907b.d();
    }

    public h e(@NotNull nm.f fVar, @NotNull b bVar) {
        e eVar;
        h e10 = this.f42907b.e(fVar, bVar);
        if (e10 == null) {
            return null;
        }
        if (e10 instanceof e) {
            eVar = (e) e10;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            return eVar;
        }
        if (e10 instanceof e1) {
            return (e1) e10;
        }
        return null;
    }

    public Set<nm.f> f() {
        return this.f42907b.f();
    }

    @NotNull
    /* renamed from: h */
    public List<h> g(@NotNull d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        d n10 = dVar.n(d.f42873c.c());
        if (n10 == null) {
            return r.j();
        }
        Collection<m> g10 = this.f42907b.g(n10, function1);
        ArrayList arrayList = new ArrayList();
        for (T next : g10) {
            if (next instanceof i) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public String toString() {
        return "Classes from " + this.f42907b;
    }
}
