package ym;

import an.d;
import an.f;
import java.util.Iterator;
import java.util.Set;
import km.g;
import km.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.e;
import pl.l0;
import pl.o0;

public final class i {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f46978c = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final Set<nm.b> f46979d = s0.d(nm.b.m(k.a.f43931d.l()));
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k f46980a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<a, e> f46981b;

    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final nm.b f46982a;

        /* renamed from: b  reason: collision with root package name */
        private final g f46983b;

        public a(@NotNull nm.b bVar, g gVar) {
            this.f46982a = bVar;
            this.f46983b = gVar;
        }

        public final g a() {
            return this.f46983b;
        }

        @NotNull
        public final nm.b b() {
            return this.f46982a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.a(this.f46982a, ((a) obj).f46982a);
        }

        public int hashCode() {
            return this.f46982a.hashCode();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Set<nm.b> a() {
            return i.f46979d;
        }
    }

    static final class c extends t implements Function1<a, e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f46984l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(i iVar) {
            super(1);
            this.f46984l = iVar;
        }

        /* renamed from: a */
        public final e invoke(@NotNull a aVar) {
            return this.f46984l.c(aVar);
        }
    }

    public i(@NotNull k kVar) {
        this.f46980a = kVar;
        this.f46981b = kVar.u().g(new c(this));
    }

    /* access modifiers changed from: private */
    public final e c(a aVar) {
        m mVar;
        T t10;
        boolean z10;
        d dVar;
        nm.b b10 = aVar.b();
        for (ql.b a10 : this.f46980a.k()) {
            e a11 = a10.a(b10);
            if (a11 != null) {
                return a11;
            }
        }
        if (f46979d.contains(b10)) {
            return null;
        }
        g a12 = aVar.a();
        if (a12 == null && (a12 = this.f46980a.e().a(b10)) == null) {
            return null;
        }
        km.c a13 = a12.a();
        im.c b11 = a12.b();
        km.a c10 = a12.c();
        a1 d10 = a12.d();
        nm.b g10 = b10.g();
        if (g10 != null) {
            e e10 = e(this, g10, (g) null, 2, (Object) null);
            if (e10 instanceof d) {
                dVar = (d) e10;
            } else {
                dVar = null;
            }
            if (dVar == null || !dVar.e1(b10.j())) {
                return null;
            }
            mVar = dVar.X0();
        } else {
            Iterator<T> it = o0.c(this.f46980a.r(), b10.h()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    t10 = null;
                    break;
                }
                t10 = it.next();
                l0 l0Var = (l0) t10;
                if (!(l0Var instanceof o) || ((o) l0Var).I0(b10.j())) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    break;
                }
            }
            l0 l0Var2 = (l0) t10;
            if (l0Var2 == null) {
                return null;
            }
            mVar = this.f46980a.a(l0Var2, a13, new g(b11.c1()), h.f42518b.a(b11.e1()), c10, (f) null);
        }
        return new d(mVar, b11, a13, c10, d10);
    }

    public static /* synthetic */ e e(i iVar, nm.b bVar, g gVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar = null;
        }
        return iVar.d(bVar, gVar);
    }

    public final e d(@NotNull nm.b bVar, g gVar) {
        return this.f46981b.invoke(new a(bVar, gVar));
    }
}
