package gm;

import hm.a;
import im.l;
import java.util.Collection;
import java.util.Set;
import jn.c;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import mm.e;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import ym.g;
import ym.k;
import ym.s;

public final class i {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f41673b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final Set<a.C0757a> f41674c = s0.d(a.C0757a.CLASS);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Set<a.C0757a> f41675d = t0.i(a.C0757a.FILE_FACADE, a.C0757a.MULTIFILE_CLASS_PART);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final e f41676e = new e(1, 1, 2);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final e f41677f = new e(1, 1, 11);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final e f41678g = new e(1, 1, 13);

    /* renamed from: a  reason: collision with root package name */
    public k f41679a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e a() {
            return i.f41678g;
        }
    }

    static final class b extends t implements Function0<Collection<? extends f>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f41680l = new b();

        b() {
            super(0);
        }

        @NotNull
        public final Collection<f> invoke() {
            return r.j();
        }
    }

    private final an.e c(s sVar) {
        if (d().g().e()) {
            return an.e.STABLE;
        }
        if (sVar.c().j()) {
            return an.e.FIR_UNSTABLE;
        }
        if (sVar.c().k()) {
            return an.e.IR_UNSTABLE;
        }
        return an.e.STABLE;
    }

    private final s<e> e(s sVar) {
        if (g() || sVar.c().d().h(f())) {
            return null;
        }
        return new s(sVar.c().d(), e.f43998i, f(), f().k(sVar.c().d().j()), sVar.getLocation(), sVar.g());
    }

    private final e f() {
        return c.a(d().g());
    }

    private final boolean g() {
        return d().g().f();
    }

    private final boolean h(s sVar) {
        if (d().g().b() || !sVar.c().i() || !Intrinsics.a(sVar.c().d(), f41677f)) {
            return false;
        }
        return true;
    }

    private final boolean i(s sVar) {
        if ((!d().g().g() || (!sVar.c().i() && !Intrinsics.a(sVar.c().d(), f41676e))) && !h(sVar)) {
            return false;
        }
        return true;
    }

    private final String[] k(s sVar, Set<? extends a.C0757a> set) {
        hm.a c10 = sVar.c();
        String[] a10 = c10.a();
        if (a10 == null) {
            a10 = c10.b();
        }
        if (a10 == null || !set.contains(c10.c())) {
            return null;
        }
        return a10;
    }

    public final h b(@NotNull l0 l0Var, @NotNull s sVar) {
        String[] g10;
        Pair<mm.f, l> pair;
        String[] k10 = k(sVar, f41675d);
        if (k10 == null || (g10 = sVar.c().g()) == null) {
            return null;
        }
        try {
            pair = mm.i.m(k10, g10);
        } catch (kotlin.reflect.jvm.internal.impl.protobuf.k e10) {
            throw new IllegalStateException("Could not read data from " + sVar.getLocation(), e10);
        } catch (Throwable th2) {
            if (g() || sVar.c().d().h(f())) {
                throw th2;
            }
            pair = null;
        }
        if (pair == null) {
            return null;
        }
        l b10 = pair.b();
        mm.f a10 = pair.a();
        m mVar = new m(sVar, b10, a10, e(sVar), i(sVar), c(sVar));
        return new an.i(l0Var, b10, a10, sVar.c().d(), mVar, d(), "scope for " + mVar + " in " + l0Var, b.f41680l);
    }

    @NotNull
    public final k d() {
        k kVar = this.f41679a;
        if (kVar != null) {
            return kVar;
        }
        return null;
    }

    public final g j(@NotNull s sVar) {
        String[] g10;
        Pair<mm.f, im.c> pair;
        String[] k10 = k(sVar, f41674c);
        if (k10 == null || (g10 = sVar.c().g()) == null) {
            return null;
        }
        try {
            pair = mm.i.i(k10, g10);
        } catch (kotlin.reflect.jvm.internal.impl.protobuf.k e10) {
            throw new IllegalStateException("Could not read data from " + sVar.getLocation(), e10);
        } catch (Throwable th2) {
            if (g() || sVar.c().d().h(f())) {
                throw th2;
            }
            pair = null;
        }
        if (pair == null) {
            return null;
        }
        return new g(pair.a(), pair.b(), sVar.c().d(), new u(sVar, e(sVar), i(sVar), c(sVar)));
    }

    public final pl.e l(@NotNull s sVar) {
        g j10 = j(sVar);
        if (j10 == null) {
            return null;
        }
        return d().f().d(sVar.g(), j10);
    }

    public final void m(@NotNull g gVar) {
        n(gVar.a());
    }

    public final void n(@NotNull k kVar) {
        this.f41679a = kVar;
    }
}
