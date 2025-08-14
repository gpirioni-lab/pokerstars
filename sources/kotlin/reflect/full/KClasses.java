package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.d;
import kotlin.reflect.e;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import kotlin.reflect.jvm.internal.u;
import kotlin.reflect.jvm.internal.x;
import kotlin.reflect.p;

public final class KClasses {
    private static final Iterable _get_allSupertypes_$lambda$14(p pVar) {
        d dVar;
        e c10 = pVar.c();
        if (c10 instanceof d) {
            dVar = (d) c10;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            List<p> i10 = dVar.i();
            if (pVar.e().isEmpty()) {
                return i10;
            }
            o1 f10 = o1.f(((u) pVar).m());
            ArrayList arrayList = new ArrayList(s.u(i10, 10));
            for (p pVar2 : i10) {
                g0 p10 = f10.p(((u) pVar2).m(), v1.INVARIANT);
                if (p10 != null) {
                    arrayList.add(new u(p10, (Function0) null, 2, (DefaultConstructorMarker) null));
                } else {
                    throw new x("Type substitution failed: " + pVar2 + " (" + pVar + ')');
                }
            }
            return arrayList;
        }
        throw new x("Supertype not a class: " + pVar);
    }
}
