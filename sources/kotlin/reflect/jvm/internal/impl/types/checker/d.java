package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.u1;
import kotlin.reflect.jvm.internal.impl.types.w;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class d {
    @NotNull
    public static final u1 a(@NotNull List<? extends u1> list) {
        o0 o0Var;
        int size = list.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types".toString());
        } else if (size == 1) {
            return (u1) z.H0(list);
        } else {
            ArrayList arrayList = new ArrayList(s.u(list, 10));
            boolean z10 = false;
            boolean z11 = false;
            for (u1 u1Var : list) {
                if (z10 || i0.a(u1Var)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (u1Var instanceof o0) {
                    o0Var = (o0) u1Var;
                } else if (!(u1Var instanceof a0)) {
                    throw new r();
                } else if (w.a(u1Var)) {
                    return u1Var;
                } else {
                    o0Var = ((a0) u1Var).S0();
                    z11 = true;
                }
                arrayList.add(o0Var);
            }
            if (z10) {
                return k.d(j.INTERSECTION_OF_ERROR_TYPES, list.toString());
            } else if (!z11) {
                return v.f42974a.c(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList(s.u(list, 10));
                for (u1 d10 : list) {
                    arrayList2.add(d0.d(d10));
                }
                v vVar = v.f42974a;
                return h0.d(vVar.c(arrayList), vVar.c(arrayList2));
            }
        }
    }
}
