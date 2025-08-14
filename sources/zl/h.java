package zl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.j1;
import rl.l0;
import tm.c;

public final class h {
    @NotNull
    public static final List<j1> a(@NotNull Collection<? extends g0> collection, @NotNull Collection<? extends j1> collection2, @NotNull a aVar) {
        g0 g0Var;
        collection.size();
        collection2.size();
        List<Pair> a12 = z.a1(collection, collection2);
        ArrayList arrayList = new ArrayList(s.u(a12, 10));
        for (Pair pair : a12) {
            g0 g0Var2 = (g0) pair.a();
            j1 j1Var = (j1) pair.b();
            int index = j1Var.getIndex();
            g annotations = j1Var.getAnnotations();
            f name = j1Var.getName();
            boolean y02 = j1Var.y0();
            boolean q02 = j1Var.q0();
            boolean o02 = j1Var.o0();
            if (j1Var.t0() != null) {
                g0Var = c.p(aVar).l().k(g0Var2);
            } else {
                g0Var = null;
            }
            arrayList.add(new l0(aVar, (j1) null, index, annotations, name, g0Var2, y02, q02, o02, g0Var, j1Var.getSource()));
        }
        return arrayList;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [kotlin.reflect.jvm.internal.impl.resolve.scopes.h] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final bm.l b(@org.jetbrains.annotations.NotNull pl.e r3) {
        /*
            pl.e r3 = tm.c.t(r3)
            r0 = 0
            if (r3 != 0) goto L_0x0008
            return r0
        L_0x0008:
            kotlin.reflect.jvm.internal.impl.resolve.scopes.h r1 = r3.l0()
            boolean r2 = r1 instanceof bm.l
            if (r2 == 0) goto L_0x0013
            r0 = r1
            bm.l r0 = (bm.l) r0
        L_0x0013:
            if (r0 != 0) goto L_0x0019
            bm.l r0 = b(r3)
        L_0x0019:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zl.h.b(pl.e):bm.l");
    }
}
