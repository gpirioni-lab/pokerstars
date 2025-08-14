package xl;

import gm.n;
import gm.x;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.j1;
import pl.y;
import pm.f;
import zl.c;
import zl.e;

public final class t implements f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f46859a = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: type inference failed for: r6v6, types: [pl.h] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final boolean b(pl.y r6) {
            /*
                r5 = this;
                java.util.List r0 = r6.h()
                int r0 = r0.size()
                r1 = 1
                r2 = 0
                if (r0 == r1) goto L_0x000d
                return r2
            L_0x000d:
                pl.m r0 = r6.b()
                boolean r3 = r0 instanceof pl.e
                r4 = 0
                if (r3 == 0) goto L_0x0019
                pl.e r0 = (pl.e) r0
                goto L_0x001a
            L_0x0019:
                r0 = r4
            L_0x001a:
                if (r0 != 0) goto L_0x001d
                return r2
            L_0x001d:
                java.util.List r6 = r6.h()
                java.lang.Object r6 = kotlin.collections.z.H0(r6)
                pl.j1 r6 = (pl.j1) r6
                kotlin.reflect.jvm.internal.impl.types.g0 r6 = r6.getType()
                kotlin.reflect.jvm.internal.impl.types.f1 r6 = r6.K0()
                pl.h r6 = r6.n()
                boolean r3 = r6 instanceof pl.e
                if (r3 == 0) goto L_0x003a
                r4 = r6
                pl.e r4 = (pl.e) r4
            L_0x003a:
                if (r4 != 0) goto L_0x003d
                return r2
            L_0x003d:
                boolean r6 = ml.h.r0(r0)
                if (r6 == 0) goto L_0x0052
                nm.c r6 = tm.c.l(r0)
                nm.c r0 = tm.c.l(r4)
                boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r0)
                if (r6 == 0) goto L_0x0052
                goto L_0x0053
            L_0x0052:
                r1 = 0
            L_0x0053:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: xl.t.a.b(pl.y):boolean");
        }

        private final n c(y yVar, j1 j1Var) {
            if (x.e(yVar) || b(yVar)) {
                return x.g(en.a.w(j1Var.getType()));
            }
            return x.g(j1Var.getType());
        }

        public final boolean a(@NotNull pl.a aVar, @NotNull pl.a aVar2) {
            if ((aVar2 instanceof e) && (aVar instanceof y)) {
                e eVar = (e) aVar2;
                eVar.h().size();
                y yVar = (y) aVar;
                yVar.h().size();
                for (Pair pair : z.a1(eVar.a().h(), yVar.a().h())) {
                    if ((c((y) aVar2, (j1) pair.a()) instanceof n.d) != (c(yVar, (j1) pair.b()) instanceof n.d)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private final boolean c(pl.a aVar, pl.a aVar2, pl.e eVar) {
        y yVar;
        boolean z10;
        if ((aVar instanceof b) && (aVar2 instanceof y) && !h.g0(aVar2)) {
            y yVar2 = (y) aVar2;
            if (!f.f46814n.l(yVar2.getName()) && !i0.f46827a.k(yVar2.getName())) {
                return false;
            }
            b e10 = h0.e((b) aVar);
            boolean z11 = aVar instanceof y;
            if (z11) {
                yVar = (y) aVar;
            } else {
                yVar = null;
            }
            if (yVar == null || yVar2.A0() != yVar.A0()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if ((!z10) && (e10 == null || !yVar2.A0())) {
                return true;
            }
            if ((eVar instanceof c) && yVar2.r0() == null && e10 != null && !h0.f(eVar, e10)) {
                if (!(e10 instanceof y) || !z11 || f.k((y) e10) == null || !Intrinsics.a(x.c(yVar2, false, false, 2, (Object) null), x.c(((y) aVar).a(), false, false, 2, (Object) null))) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @NotNull
    public f.a a() {
        return f.a.CONFLICTS_ONLY;
    }

    @NotNull
    public f.b b(@NotNull pl.a aVar, @NotNull pl.a aVar2, pl.e eVar) {
        if (c(aVar, aVar2, eVar)) {
            return f.b.INCOMPATIBLE;
        }
        if (f46859a.a(aVar, aVar2)) {
            return f.b.INCOMPATIBLE;
        }
        return f.b.UNKNOWN;
    }
}
