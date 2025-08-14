package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jn.f;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import pl.z0;

public final class m extends a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f42921d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f42922b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final h f42923c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a(@NotNull String str, @NotNull Collection<? extends g0> collection) {
            ArrayList arrayList = new ArrayList(s.u(collection, 10));
            for (g0 m10 : collection) {
                arrayList.add(m10.m());
            }
            f<h> b10 = in.a.b(arrayList);
            h b11 = b.f42867d.b(str, b10);
            if (b10.size() <= 1) {
                return b11;
            }
            return new m(str, b11, (DefaultConstructorMarker) null);
        }
    }

    static final class b extends t implements Function1<pl.a, pl.a> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f42924l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final pl.a invoke(@NotNull pl.a aVar) {
            return aVar;
        }
    }

    static final class c extends t implements Function1<z0, pl.a> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f42925l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final pl.a invoke(@NotNull z0 z0Var) {
            return z0Var;
        }
    }

    static final class d extends t implements Function1<u0, pl.a> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f42926l = new d();

        d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final pl.a invoke(@NotNull u0 u0Var) {
            return u0Var;
        }
    }

    private m(String str, h hVar) {
        this.f42922b = str;
        this.f42923c = hVar;
    }

    public /* synthetic */ m(String str, h hVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, hVar);
    }

    @NotNull
    public static final h j(@NotNull String str, @NotNull Collection<? extends g0> collection) {
        return f42921d.a(str, collection);
    }

    @NotNull
    public Collection<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        return pm.m.a(super.b(fVar, bVar), c.f42925l);
    }

    @NotNull
    public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
        return pm.m.a(super.c(fVar, bVar), d.f42926l);
    }

    @NotNull
    public Collection<pl.m> g(@NotNull d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
        Collection<pl.m> g10 = super.g(dVar, function1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T next : g10) {
            if (((pl.m) next) instanceof pl.a) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        return z.C0(pm.m.a((List) pair.a(), b.f42924l), (List) pair.b());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public h i() {
        return this.f42923c;
    }
}
