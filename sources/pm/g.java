package pm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import nm.b;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.e;
import pl.h;
import pl.i0;
import pl.k1;
import pl.m;
import pl.v0;
import pl.z;

public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final c f45575a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final b f45576b;

    static {
        c cVar = new c("kotlin.jvm.JvmInline");
        f45575a = cVar;
        f45576b = b.m(cVar);
    }

    public static final boolean a(@NotNull a aVar) {
        return (aVar instanceof v0) && e(((v0) aVar).T());
    }

    public static final boolean b(@NotNull m mVar) {
        return (mVar instanceof e) && (((e) mVar).S() instanceof z);
    }

    public static final boolean c(@NotNull g0 g0Var) {
        h n10 = g0Var.K0().n();
        if (n10 != null) {
            return b(n10);
        }
        return false;
    }

    public static final boolean d(@NotNull m mVar) {
        return (mVar instanceof e) && (((e) mVar).S() instanceof i0);
    }

    public static final boolean e(@NotNull k1 k1Var) {
        e eVar;
        z<o0> n10;
        if (k1Var.L() == null) {
            m b10 = k1Var.b();
            f fVar = null;
            if (b10 instanceof e) {
                eVar = (e) b10;
            } else {
                eVar = null;
            }
            if (!(eVar == null || (n10 = tm.c.n(eVar)) == null)) {
                fVar = n10.c();
            }
            if (Intrinsics.a(fVar, k1Var.getName())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(@NotNull m mVar) {
        return b(mVar) || d(mVar);
    }

    public static final g0 g(@NotNull g0 g0Var) {
        z<o0> n10;
        h n11 = g0Var.K0().n();
        e eVar = n11 instanceof e ? (e) n11 : null;
        if (eVar == null || (n10 = tm.c.n(eVar)) == null) {
            return null;
        }
        return n10.d();
    }
}
