package tm;

import java.util.ArrayList;
import java.util.Collection;
import jn.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.checker.w;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.sequences.Sequence;
import nm.d;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h;
import pl.h0;
import pl.h1;
import pl.i;
import pl.j1;
import pl.l0;
import pl.m;
import pl.t0;
import pl.z;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final f f46532a = f.m("value");

    /* synthetic */ class a extends o implements Function1<j1, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f46533a = new a();

        a() {
            super(1);
        }

        @NotNull
        public final String getName() {
            return "declaresDefaultValue";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(j1.class);
        }

        @NotNull
        public final String getSignature() {
            return "declaresDefaultValue()Z";
        }

        @NotNull
        /* renamed from: j */
        public final Boolean invoke(@NotNull j1 j1Var) {
            return Boolean.valueOf(j1Var.y0());
        }
    }

    public static final class b extends b.C0770b<pl.b, pl.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m0<pl.b> f46534a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function1<pl.b, Boolean> f46535b;

        b(m0<pl.b> m0Var, Function1<? super pl.b, Boolean> function1) {
            this.f46534a = m0Var;
            this.f46535b = function1;
        }

        /* renamed from: d */
        public void b(@NotNull pl.b bVar) {
            if (this.f46534a.f39149a == null && this.f46535b.invoke(bVar).booleanValue()) {
                this.f46534a.f39149a = bVar;
            }
        }

        /* renamed from: e */
        public boolean c(@NotNull pl.b bVar) {
            return this.f46534a.f39149a == null;
        }

        /* renamed from: f */
        public pl.b a() {
            return (pl.b) this.f46534a.f39149a;
        }
    }

    /* renamed from: tm.c$c  reason: collision with other inner class name */
    static final class C0863c extends t implements Function1<m, m> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0863c f46536l = new C0863c();

        C0863c() {
            super(1);
        }

        /* renamed from: a */
        public final m invoke(@NotNull m mVar) {
            return mVar.b();
        }
    }

    public static final boolean c(@NotNull j1 j1Var) {
        return jn.b.e(q.e(j1Var), a.f46530a, a.f46533a).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final Iterable d(j1 j1Var) {
        Collection<j1> e10 = j1Var.e();
        ArrayList arrayList = new ArrayList(s.u(e10, 10));
        for (j1 a10 : e10) {
            arrayList.add(a10.a());
        }
        return arrayList;
    }

    public static final pl.b e(@NotNull pl.b bVar, boolean z10, @NotNull Function1<? super pl.b, Boolean> function1) {
        return (pl.b) jn.b.b(q.e(bVar), new b(z10), new b(new m0(), function1));
    }

    public static /* synthetic */ pl.b f(pl.b bVar, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return e(bVar, z10, function1);
    }

    /* access modifiers changed from: private */
    public static final Iterable g(boolean z10, pl.b bVar) {
        Collection<? extends pl.b> collection = null;
        if (z10) {
            if (bVar != null) {
                bVar = bVar.a();
            } else {
                bVar = null;
            }
        }
        if (bVar != null) {
            collection = bVar.e();
        }
        if (collection == null) {
            return r.j();
        }
        return collection;
    }

    public static final nm.c h(@NotNull m mVar) {
        d m10 = m(mVar);
        if (!m10.f()) {
            m10 = null;
        }
        if (m10 != null) {
            return m10.l();
        }
        return null;
    }

    public static final e i(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar) {
        h n10 = cVar.getType().K0().n();
        if (n10 instanceof e) {
            return (e) n10;
        }
        return null;
    }

    @NotNull
    public static final ml.h j(@NotNull m mVar) {
        return p(mVar).l();
    }

    public static final nm.b k(h hVar) {
        m b10;
        nm.b k10;
        if (hVar == null || (b10 = hVar.b()) == null) {
            return null;
        }
        if (b10 instanceof l0) {
            return new nm.b(((l0) b10).f(), hVar.getName());
        }
        if (!(b10 instanceof i) || (k10 = k((h) b10)) == null) {
            return null;
        }
        return k10.d(hVar.getName());
    }

    @NotNull
    public static final nm.c l(@NotNull m mVar) {
        return pm.e.n(mVar);
    }

    @NotNull
    public static final d m(@NotNull m mVar) {
        return pm.e.m(mVar);
    }

    public static final z<o0> n(e eVar) {
        h1 S = eVar != null ? eVar.S() : null;
        if (S instanceof z) {
            return (z) S;
        }
        return null;
    }

    @NotNull
    public static final g o(@NotNull h0 h0Var) {
        w wVar;
        kotlin.reflect.jvm.internal.impl.types.checker.o oVar = (kotlin.reflect.jvm.internal.impl.types.checker.o) h0Var.C0(kotlin.reflect.jvm.internal.impl.types.checker.h.a());
        if (oVar != null) {
            wVar = (w) oVar.a();
        } else {
            wVar = null;
        }
        if (wVar instanceof w.a) {
            return ((w.a) wVar).b();
        }
        return g.a.f42954a;
    }

    @NotNull
    public static final h0 p(@NotNull m mVar) {
        return pm.e.g(mVar);
    }

    @NotNull
    public static final Sequence<m> q(@NotNull m mVar) {
        return q.q(r(mVar), 1);
    }

    @NotNull
    public static final Sequence<m> r(@NotNull m mVar) {
        return o.i(mVar, C0863c.f46536l);
    }

    @NotNull
    public static final pl.b s(@NotNull pl.b bVar) {
        return bVar instanceof t0 ? ((t0) bVar).T() : bVar;
    }

    public static final e t(@NotNull e eVar) {
        for (g0 next : eVar.n().K0().i()) {
            if (!ml.h.b0(next)) {
                h n10 = next.K0().n();
                if (pm.e.w(n10)) {
                    return (e) n10;
                }
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
        r2 = (kotlin.reflect.jvm.internal.impl.types.checker.w) r2.a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean u(@org.jetbrains.annotations.NotNull pl.h0 r2) {
        /*
            pl.g0 r0 = kotlin.reflect.jvm.internal.impl.types.checker.h.a()
            java.lang.Object r2 = r2.C0(r0)
            kotlin.reflect.jvm.internal.impl.types.checker.o r2 = (kotlin.reflect.jvm.internal.impl.types.checker.o) r2
            r0 = 1
            r1 = 0
            if (r2 == 0) goto L_0x001d
            java.lang.Object r2 = r2.a()
            kotlin.reflect.jvm.internal.impl.types.checker.w r2 = (kotlin.reflect.jvm.internal.impl.types.checker.w) r2
            if (r2 == 0) goto L_0x001d
            boolean r2 = r2.a()
            if (r2 != r0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tm.c.u(pl.h0):boolean");
    }

    public static final e v(@NotNull h0 h0Var, @NotNull nm.c cVar, @NotNull wl.b bVar) {
        cVar.d();
        h e10 = h0Var.A(cVar.e()).m().e(cVar.g(), bVar);
        if (e10 instanceof e) {
            return (e) e10;
        }
        return null;
    }
}
