package xl;

import cm.g;
import cm.h;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.j1;
import pl.x0;
import pl.z0;
import pm.f;
import pm.k;

public final class l implements f {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f46843a;

        static {
            int[] iArr = new int[k.i.a.values().length];
            try {
                iArr[k.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f46843a = iArr;
        }
    }

    static final class b extends t implements Function1<j1, g0> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f46844l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(j1 j1Var) {
            return j1Var.getType();
        }
    }

    @NotNull
    public f.a a() {
        return f.a.SUCCESS_ONLY;
    }

    @NotNull
    public f.b b(@NotNull pl.a aVar, @NotNull pl.a aVar2, e eVar) {
        k.i.a aVar3;
        g0 g0Var;
        boolean z10;
        boolean z11;
        if (aVar2 instanceof zl.e) {
            zl.e eVar2 = (zl.e) aVar2;
            if (!(!eVar2.getTypeParameters().isEmpty())) {
                k.i w10 = k.w(aVar, aVar2);
                if (w10 != null) {
                    aVar3 = w10.c();
                } else {
                    aVar3 = null;
                }
                if (aVar3 != null) {
                    return f.b.UNKNOWN;
                }
                Sequence E = q.E(q.B(z.V(eVar2.h()), b.f46844l), eVar2.getReturnType());
                x0 L = eVar2.L();
                if (L != null) {
                    g0Var = L.getType();
                } else {
                    g0Var = null;
                }
                Iterator it = q.D(E, r.n(g0Var)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    g0 g0Var2 = (g0) it.next();
                    if (!(!g0Var2.I0().isEmpty()) || (g0Var2.N0() instanceof h)) {
                        z11 = false;
                        continue;
                    } else {
                        z11 = true;
                        continue;
                    }
                    if (z11) {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    return f.b.UNKNOWN;
                }
                pl.a aVar4 = (pl.a) aVar.c(new g((i1) null, 1, (DefaultConstructorMarker) null).c());
                if (aVar4 == null) {
                    return f.b.UNKNOWN;
                }
                if (aVar4 instanceof z0) {
                    z0 z0Var = (z0) aVar4;
                    if (!z0Var.getTypeParameters().isEmpty()) {
                        aVar4 = z0Var.s().r(r.j()).build();
                    }
                }
                if (a.f46843a[k.f45579f.F(aVar4, aVar2, false).c().ordinal()] == 1) {
                    return f.b.OVERRIDABLE;
                }
                return f.b.UNKNOWN;
            }
        }
        return f.b.UNKNOWN;
    }
}
