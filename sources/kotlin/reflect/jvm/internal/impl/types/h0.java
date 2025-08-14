package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.y0;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.e1;
import pl.f1;
import rl.u;
import rm.n;

public final class h0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f43066a = new h0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Function1<g, o0> f43067b = a.f43068l;

    static final class a extends t implements Function1 {

        /* renamed from: l  reason: collision with root package name */
        public static final a f43068l = new a();

        a() {
            super(1);
        }

        /* renamed from: a */
        public final Void invoke(@NotNull g gVar) {
            return null;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final o0 f43069a;

        /* renamed from: b  reason: collision with root package name */
        private final f1 f43070b;

        public b(o0 o0Var, f1 f1Var) {
            this.f43069a = o0Var;
            this.f43070b = f1Var;
        }

        public final o0 a() {
            return this.f43069a;
        }

        public final f1 b() {
            return this.f43070b;
        }
    }

    static final class c extends t implements Function1<g, o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f1 f43071l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ List<j1> f43072m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ b1 f43073n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ boolean f43074o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(f1 f1Var, List<? extends j1> list, b1 b1Var, boolean z10) {
            super(1);
            this.f43071l = f1Var;
            this.f43072m = list;
            this.f43073n = b1Var;
            this.f43074o = z10;
        }

        /* renamed from: a */
        public final o0 invoke(@NotNull g gVar) {
            b a10 = h0.f43066a.f(this.f43071l, gVar, this.f43072m);
            if (a10 == null) {
                return null;
            }
            o0 a11 = a10.a();
            if (a11 != null) {
                return a11;
            }
            return h0.i(this.f43073n, a10.b(), this.f43072m, this.f43074o, gVar);
        }
    }

    static final class d extends t implements Function1<g, o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f1 f43075l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ List<j1> f43076m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ b1 f43077n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ boolean f43078o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ h f43079p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(f1 f1Var, List<? extends j1> list, b1 b1Var, boolean z10, h hVar) {
            super(1);
            this.f43075l = f1Var;
            this.f43076m = list;
            this.f43077n = b1Var;
            this.f43078o = z10;
            this.f43079p = hVar;
        }

        /* renamed from: a */
        public final o0 invoke(@NotNull g gVar) {
            b a10 = h0.f43066a.f(this.f43075l, gVar, this.f43076m);
            if (a10 == null) {
                return null;
            }
            o0 a11 = a10.a();
            if (a11 != null) {
                return a11;
            }
            return h0.k(this.f43077n, a10.b(), this.f43076m, this.f43078o, this.f43079p);
        }
    }

    private h0() {
    }

    @NotNull
    public static final o0 b(@NotNull e1 e1Var, @NotNull List<? extends j1> list) {
        return new w0(y0.a.f43151a, false).i(x0.f43143e.a((x0) null, e1Var, list), b1.f42936b.h());
    }

    private final h c(f1 f1Var, List<? extends j1> list, g gVar) {
        pl.h n10 = f1Var.n();
        if (n10 instanceof f1) {
            return ((f1) n10).n().m();
        }
        if (n10 instanceof e) {
            if (gVar == null) {
                gVar = tm.c.o(tm.c.p(n10));
            }
            if (list.isEmpty()) {
                return u.b((e) n10, gVar);
            }
            return u.a((e) n10, g1.f43063c.b(f1Var, list), gVar);
        } else if (n10 instanceof e1) {
            return k.a(kotlin.reflect.jvm.internal.impl.types.error.g.SCOPE_FOR_ABBREVIATION_TYPE, true, ((e1) n10).getName().toString());
        } else if (f1Var instanceof f0) {
            return ((f0) f1Var).b();
        } else {
            throw new IllegalStateException("Unsupported classifier: " + n10 + " for constructor: " + f1Var);
        }
    }

    @NotNull
    public static final u1 d(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        if (Intrinsics.a(o0Var, o0Var2)) {
            return o0Var;
        }
        return new b0(o0Var, o0Var2);
    }

    @NotNull
    public static final o0 e(@NotNull b1 b1Var, @NotNull n nVar, boolean z10) {
        return k(b1Var, nVar, r.j(), z10, k.a(kotlin.reflect.jvm.internal.impl.types.error.g.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    /* access modifiers changed from: private */
    public final b f(f1 f1Var, g gVar, List<? extends j1> list) {
        pl.h f10;
        pl.h n10 = f1Var.n();
        if (n10 == null || (f10 = gVar.f(n10)) == null) {
            return null;
        }
        if (f10 instanceof e1) {
            return new b(b((e1) f10, list), (f1) null);
        }
        return new b((o0) null, f10.i().m(gVar));
    }

    @NotNull
    public static final o0 g(@NotNull b1 b1Var, @NotNull e eVar, @NotNull List<? extends j1> list) {
        return j(b1Var, eVar.i(), list, false, (g) null, 16, (Object) null);
    }

    @NotNull
    public static final o0 h(@NotNull b1 b1Var, @NotNull f1 f1Var, @NotNull List<? extends j1> list, boolean z10) {
        return j(b1Var, f1Var, list, z10, (g) null, 16, (Object) null);
    }

    @NotNull
    public static final o0 i(@NotNull b1 b1Var, @NotNull f1 f1Var, @NotNull List<? extends j1> list, boolean z10, g gVar) {
        if (b1Var.isEmpty() && list.isEmpty() && !z10 && f1Var.n() != null) {
            return f1Var.n().n();
        }
        return l(b1Var, f1Var, list, z10, f43066a.c(f1Var, list, gVar), new c(f1Var, list, b1Var, z10));
    }

    public static /* synthetic */ o0 j(b1 b1Var, f1 f1Var, List list, boolean z10, g gVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            gVar = null;
        }
        return i(b1Var, f1Var, list, z10, gVar);
    }

    @NotNull
    public static final o0 k(@NotNull b1 b1Var, @NotNull f1 f1Var, @NotNull List<? extends j1> list, boolean z10, @NotNull h hVar) {
        f1 f1Var2 = f1Var;
        List<? extends j1> list2 = list;
        p0 p0Var = new p0(f1Var2, list2, z10, hVar, new d(f1Var2, list2, b1Var, z10, hVar));
        if (b1Var.isEmpty()) {
            return p0Var;
        }
        return new q0(p0Var, b1Var);
    }

    @NotNull
    public static final o0 l(@NotNull b1 b1Var, @NotNull f1 f1Var, @NotNull List<? extends j1> list, boolean z10, @NotNull h hVar, @NotNull Function1<? super g, ? extends o0> function1) {
        p0 p0Var = new p0(f1Var, list, z10, hVar, function1);
        if (b1Var.isEmpty()) {
            return p0Var;
        }
        return new q0(p0Var, b1Var);
    }
}
