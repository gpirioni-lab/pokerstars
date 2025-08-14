package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jn.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import org.jetbrains.annotations.NotNull;
import pl.i;
import pl.m;
import pl.u0;
import pl.z0;

public final class b implements h {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f42867d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f42868b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final h[] f42869c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a(@NotNull String str, @NotNull Iterable<? extends h> iterable) {
            f fVar = new f();
            for (h hVar : iterable) {
                if (hVar != h.b.f42914b) {
                    if (hVar instanceof b) {
                        boolean unused = w.A(fVar, ((b) hVar).f42869c);
                    } else {
                        fVar.add(hVar);
                    }
                }
            }
            return b(str, fVar);
        }

        @NotNull
        public final h b(@NotNull String str, @NotNull List<? extends h> list) {
            int size = list.size();
            if (size == 0) {
                return h.b.f42914b;
            }
            if (size != 1) {
                return new b(str, (h[]) list.toArray(new h[0]), (DefaultConstructorMarker) null);
            }
            return (h) list.get(0);
        }
    }

    private b(String str, h[] hVarArr) {
        this.f42868b = str;
        this.f42869c = hVarArr;
    }

    public /* synthetic */ b(String str, h[] hVarArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, hVarArr);
    }

    @NotNull
    public Set<nm.f> a() {
        h[] hVarArr = this.f42869c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (h a10 : hVarArr) {
            boolean unused = w.z(linkedHashSet, a10.a());
        }
        return linkedHashSet;
    }

    @NotNull
    public Collection<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        h[] hVarArr = this.f42869c;
        int length = hVarArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length == 1) {
            return hVarArr[0].b(fVar, bVar);
        }
        Collection<z0> collection = null;
        for (h b10 : hVarArr) {
            collection = in.a.a(collection, b10.b(fVar, bVar));
        }
        if (collection == null) {
            return t0.e();
        }
        return collection;
    }

    @NotNull
    public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        h[] hVarArr = this.f42869c;
        int length = hVarArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length == 1) {
            return hVarArr[0].c(fVar, bVar);
        }
        Collection<u0> collection = null;
        for (h c10 : hVarArr) {
            collection = in.a.a(collection, c10.c(fVar, bVar));
        }
        if (collection == null) {
            return t0.e();
        }
        return collection;
    }

    @NotNull
    public Set<nm.f> d() {
        h[] hVarArr = this.f42869c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (h d10 : hVarArr) {
            boolean unused = w.z(linkedHashSet, d10.d());
        }
        return linkedHashSet;
    }

    public pl.h e(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        pl.h hVar = null;
        for (h e10 : this.f42869c) {
            pl.h e11 = e10.e(fVar, bVar);
            if (e11 != null) {
                if (!(e11 instanceof i) || !((i) e11).k0()) {
                    return e11;
                }
                if (hVar == null) {
                    hVar = e11;
                }
            }
        }
        return hVar;
    }

    public Set<nm.f> f() {
        return j.a(m.t(this.f42869c));
    }

    @NotNull
    public Collection<m> g(@NotNull d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        h[] hVarArr = this.f42869c;
        int length = hVarArr.length;
        if (length == 0) {
            return r.j();
        }
        if (length == 1) {
            return hVarArr[0].g(dVar, function1);
        }
        Collection<m> collection = null;
        for (h g10 : hVarArr) {
            collection = in.a.a(collection, g10.g(dVar, function1));
        }
        if (collection == null) {
            return t0.e();
        }
        return collection;
    }

    @NotNull
    public String toString() {
        return this.f42868b;
    }
}
