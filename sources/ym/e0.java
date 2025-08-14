package ym;

import dn.k;
import im.c;
import im.q;
import java.util.ArrayList;
import java.util.List;
import km.g;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.h1;
import pl.i0;
import pl.z;
import sk.y;

public final class e0 {
    public static final <T extends k> h1<T> a(@NotNull c cVar, @NotNull km.c cVar2, @NotNull g gVar, @NotNull Function1<? super q, ? extends T> function1, @NotNull Function1<? super f, ? extends T> function12) {
        k kVar;
        List<Object> list;
        if (cVar.G0() > 0) {
            List<Integer> H0 = cVar.H0();
            ArrayList arrayList = new ArrayList(s.u(H0, 10));
            for (Integer intValue : H0) {
                arrayList.add(w.b(cVar2, intValue.intValue()));
            }
            Pair a10 = y.a(Integer.valueOf(cVar.K0()), Integer.valueOf(cVar.J0()));
            if (Intrinsics.a(a10, y.a(Integer.valueOf(arrayList.size()), 0))) {
                List<Integer> L0 = cVar.L0();
                list = new ArrayList<>(s.u(L0, 10));
                for (Integer intValue2 : L0) {
                    list.add(gVar.a(intValue2.intValue()));
                }
            } else if (Intrinsics.a(a10, y.a(0, Integer.valueOf(arrayList.size())))) {
                list = cVar.M0();
            } else {
                throw new IllegalStateException(("class " + w.b(cVar2, cVar.z0()) + " has illegal multi-field value class representation").toString());
            }
            ArrayList arrayList2 = new ArrayList(s.u(list, 10));
            for (Object invoke : list) {
                arrayList2.add(function1.invoke(invoke));
            }
            return new i0(z.a1(arrayList, arrayList2));
        } else if (!cVar.i1()) {
            return null;
        } else {
            f b10 = w.b(cVar2, cVar.D0());
            q i10 = km.f.i(cVar, gVar);
            if ((i10 != null && (kVar = (k) function1.invoke(i10)) != null) || (kVar = (k) function12.invoke(b10)) != null) {
                return new z(b10, kVar);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + w.b(cVar2, cVar.z0()) + " with property " + b10).toString());
        }
    }
}
