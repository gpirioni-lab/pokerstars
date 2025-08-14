package kotlin.reflect.jvm.internal.impl.types.error;

import en.a;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import pl.m;
import pl.u0;

public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k f43020a = new k();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final h0 f43021b = d.f43001a;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f43022c = new a(f.p(String.format(b.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1))));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final g0 f43023d = d(j.CYCLIC_SUPERTYPES, new String[0]);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final g0 f43024e = d(j.ERROR_PROPERTY_TYPE, new String[0]);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final u0 f43025f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Set<u0> f43026g;

    static {
        e eVar = new e();
        f43025f = eVar;
        f43026g = s0.d(eVar);
    }

    private k() {
    }

    @NotNull
    public static final f a(@NotNull g gVar, boolean z10, @NotNull String... strArr) {
        return z10 ? new l(gVar, (String[]) Arrays.copyOf(strArr, strArr.length)) : new f(gVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public static final f b(@NotNull g gVar, @NotNull String... strArr) {
        return a(gVar, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public static final h d(@NotNull j jVar, @NotNull String... strArr) {
        return f43020a.g(jVar, r.j(), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean m(m mVar) {
        if (mVar != null) {
            k kVar = f43020a;
            if (kVar.n(mVar) || kVar.n(mVar.b()) || mVar == f43021b) {
                return true;
            }
        }
        return false;
    }

    private final boolean n(m mVar) {
        return mVar instanceof a;
    }

    public static final boolean o(g0 g0Var) {
        if (g0Var == null) {
            return false;
        }
        f1 K0 = g0Var.K0();
        if (!(K0 instanceof i) || ((i) K0).b() != j.UNINFERRED_TYPE_VARIABLE) {
            return false;
        }
        return true;
    }

    @NotNull
    public final h c(@NotNull j jVar, @NotNull f1 f1Var, @NotNull String... strArr) {
        return f(jVar, r.j(), f1Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public final i e(@NotNull j jVar, @NotNull String... strArr) {
        return new i(jVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public final h f(@NotNull j jVar, @NotNull List<? extends j1> list, @NotNull f1 f1Var, @NotNull String... strArr) {
        return new h(f1Var, b(g.ERROR_TYPE_SCOPE, f1Var.toString()), jVar, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public final h g(@NotNull j jVar, @NotNull List<? extends j1> list, @NotNull String... strArr) {
        return f(jVar, list, e(jVar, (String[]) Arrays.copyOf(strArr, strArr.length)), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @NotNull
    public final a h() {
        return f43022c;
    }

    @NotNull
    public final h0 i() {
        return f43021b;
    }

    @NotNull
    public final Set<u0> j() {
        return f43026g;
    }

    @NotNull
    public final g0 k() {
        return f43024e;
    }

    @NotNull
    public final g0 l() {
        return f43023d;
    }

    @NotNull
    public final String p(@NotNull g0 g0Var) {
        a.u(g0Var);
        return ((i) g0Var.K0()).c(0);
    }
}
