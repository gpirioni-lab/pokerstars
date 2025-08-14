package kotlin.reflect.jvm.internal.impl.types.checker;

import dn.b;
import en.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.types.checker.f;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.g1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public final class j {
    private static final List<j1> a(u1 u1Var, b bVar) {
        u1 u1Var2;
        boolean z10;
        if (u1Var.I0().size() != u1Var.K0().getParameters().size()) {
            return null;
        }
        List<j1> I0 = u1Var.I0();
        boolean z11 = true;
        if (!(I0 instanceof Collection) || !I0.isEmpty()) {
            Iterator<T> it = I0.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((j1) it.next()).b() == v1.INVARIANT) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (!z10) {
                        z11 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z11) {
            return null;
        }
        List<Pair> a12 = z.a1(I0, u1Var.K0().getParameters());
        ArrayList arrayList = new ArrayList(s.u(a12, 10));
        for (Pair pair : a12) {
            j1 j1Var = (j1) pair.a();
            f1 f1Var = (f1) pair.b();
            if (j1Var.b() != v1.INVARIANT) {
                if (j1Var.a() || j1Var.b() != v1.IN_VARIANCE) {
                    u1Var2 = null;
                } else {
                    u1Var2 = j1Var.getType().N0();
                }
                j1Var = a.a(new i(bVar, u1Var2, j1Var, f1Var));
            }
            arrayList.add(j1Var);
        }
        o1 c10 = g1.f43063c.b(u1Var.K0(), arrayList).c();
        int size = I0.size();
        for (int i10 = 0; i10 < size; i10++) {
            j1 j1Var2 = I0.get(i10);
            j1 j1Var3 = (j1) arrayList.get(i10);
            if (j1Var2.b() != v1.INVARIANT) {
                List<g0> upperBounds = u1Var.K0().getParameters().get(i10).getUpperBounds();
                ArrayList arrayList2 = new ArrayList();
                for (g0 n10 : upperBounds) {
                    arrayList2.add(f.a.f42953a.a(c10.n(n10, v1.INVARIANT).N0()));
                }
                if (!j1Var2.a() && j1Var2.b() == v1.OUT_VARIANCE) {
                    arrayList2.add(f.a.f42953a.a(j1Var2.getType().N0()));
                }
                ((i) j1Var3.getType()).K0().e(arrayList2);
            }
        }
        return arrayList;
    }

    public static final o0 b(@NotNull o0 o0Var, @NotNull b bVar) {
        List<j1> a10 = a(o0Var, bVar);
        if (a10 != null) {
            return c(o0Var, a10);
        }
        return null;
    }

    private static final o0 c(u1 u1Var, List<? extends j1> list) {
        return h0.j(u1Var.J0(), u1Var.K0(), list, u1Var.L0(), (g) null, 16, (Object) null);
    }
}
