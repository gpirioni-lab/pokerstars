package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.o1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.c1;
import pl.h;
import pl.u0;
import pl.z0;
import qm.d;
import sk.m;
import wl.b;

public final class SubstitutingScope implements h {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final h f42861b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f42862c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final o1 f42863d;

    /* renamed from: e  reason: collision with root package name */
    private Map<pl.m, pl.m> f42864e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final m f42865f = o.a(new SubstitutingScope$_allDescriptors$2(this));

    static final class a extends t implements Function0<o1> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o1 f42866l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(o1 o1Var) {
            super(0);
            this.f42866l = o1Var;
        }

        @NotNull
        /* renamed from: b */
        public final o1 invoke() {
            return this.f42866l.j().c();
        }
    }

    public SubstitutingScope(@NotNull h hVar, @NotNull o1 o1Var) {
        this.f42861b = hVar;
        this.f42862c = o.a(new a(o1Var));
        this.f42863d = d.f(o1Var.j(), false, 1, (Object) null).c();
    }

    private final Collection<pl.m> j() {
        return (Collection) this.f42865f.getValue();
    }

    /* access modifiers changed from: private */
    public final <D extends pl.m> Collection<D> k(Collection<? extends D> collection) {
        if (this.f42863d.k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet g10 = jn.a.g(collection.size());
        Iterator<? extends D> it = collection.iterator();
        while (it.hasNext()) {
            g10.add(l((pl.m) it.next()));
        }
        return g10;
    }

    private final <D extends pl.m> D l(D d10) {
        if (this.f42863d.k()) {
            return d10;
        }
        if (this.f42864e == null) {
            this.f42864e = new HashMap();
        }
        Map<pl.m, pl.m> map = this.f42864e;
        D d11 = map.get(d10);
        if (d11 == null) {
            if (d10 instanceof c1) {
                d11 = ((c1) d10).c(this.f42863d);
                if (d11 != null) {
                    map.put(d10, d11);
                } else {
                    throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d10 + " substitution fails");
                }
            } else {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d10).toString());
            }
        }
        return (pl.m) d11;
    }

    @NotNull
    public Set<f> a() {
        return this.f42861b.a();
    }

    @NotNull
    public Collection<? extends z0> b(@NotNull f fVar, @NotNull b bVar) {
        return k(this.f42861b.b(fVar, bVar));
    }

    @NotNull
    public Collection<? extends u0> c(@NotNull f fVar, @NotNull b bVar) {
        return k(this.f42861b.c(fVar, bVar));
    }

    @NotNull
    public Set<f> d() {
        return this.f42861b.d();
    }

    public h e(@NotNull f fVar, @NotNull b bVar) {
        h e10 = this.f42861b.e(fVar, bVar);
        if (e10 != null) {
            return (h) l(e10);
        }
        return null;
    }

    public Set<f> f() {
        return this.f42861b.f();
    }

    @NotNull
    public Collection<pl.m> g(@NotNull d dVar, @NotNull Function1<? super f, Boolean> function1) {
        return j();
    }
}
