package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.i;
import pl.m;
import pl.y;
import tm.c;

public final class u0 {

    public static final class a extends g1 {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ List<f1> f43135d;

        a(List<? extends f1> list) {
            this.f43135d = list;
        }

        public j1 k(@NotNull f1 f1Var) {
            if (this.f43135d.contains(f1Var)) {
                return r1.s((f1) f1Var.n());
            }
            return null;
        }
    }

    private static final g0 a(List<? extends f1> list, List<? extends g0> list2, h hVar) {
        g0 p10 = o1.g(new a(list)).p((g0) z.h0(list2), v1.OUT_VARIANCE);
        if (p10 == null) {
            return hVar.y();
        }
        return p10;
    }

    @NotNull
    public static final g0 b(@NotNull f1 f1Var) {
        m b10 = f1Var.b();
        if (b10 instanceof i) {
            List<f1> parameters = ((i) b10).i().getParameters();
            ArrayList arrayList = new ArrayList(s.u(parameters, 10));
            for (f1 i10 : parameters) {
                arrayList.add(i10.i());
            }
            return a(arrayList, f1Var.getUpperBounds(), c.j(f1Var));
        } else if (b10 instanceof y) {
            List<f1> typeParameters = ((y) b10).getTypeParameters();
            ArrayList arrayList2 = new ArrayList(s.u(typeParameters, 10));
            for (f1 i11 : typeParameters) {
                arrayList2.add(i11.i());
            }
            return a(arrayList2, f1Var.getUpperBounds(), c.j(f1Var));
        } else {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
    }
}
