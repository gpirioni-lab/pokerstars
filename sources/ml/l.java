package ml;

import bn.n;
import com.google.android.gms.ads.RequestConfiguration;
import en.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.e0;
import pl.f;
import pl.t;
import rl.k0;
import rl.m;
import rl.y;

public final class l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final y f43977a;

    static {
        m mVar = new m(k.f43020a.i(), k.f43912n);
        f fVar = f.INTERFACE;
        nm.f g10 = k.f43915q.g();
        a1 a1Var = a1.f45488a;
        n nVar = bn.f.f41416e;
        y yVar = new y(mVar, fVar, false, false, g10, a1Var, nVar);
        yVar.K0(e0.ABSTRACT);
        yVar.M0(t.f45538e);
        yVar.L0(q.e(k0.P0(yVar, g.W.b(), false, v1.IN_VARIANCE, nm.f.m(RequestConfiguration.MAX_AD_CONTENT_RATING_T), 0, nVar)));
        yVar.I0();
        f43977a = yVar;
    }

    @NotNull
    public static final o0 a(@NotNull g0 g0Var) {
        g.q(g0Var);
        h i10 = a.i(g0Var);
        g annotations = g0Var.getAnnotations();
        g0 j10 = g.j(g0Var);
        List<g0> e10 = g.e(g0Var);
        List<j1> l10 = g.l(g0Var);
        ArrayList arrayList = new ArrayList(s.u(l10, 10));
        for (j1 type : l10) {
            arrayList.add(type.getType());
        }
        return g.c(i10, annotations, j10, e10, z.D0(arrayList, h0.j(b1.f42936b.h(), f43977a.i(), q.e(a.a(g.k(g0Var))), false, (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null)), (List) null, a.i(g0Var).I(), false, 128, (Object) null).R0(g0Var.L0());
    }
}
