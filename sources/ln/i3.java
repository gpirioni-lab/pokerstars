package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import org.jetbrains.annotations.NotNull;
import qn.j;
import qn.k;

public final class i3 {
    public static final Object a(@NotNull d<? super Unit> dVar) {
        j jVar;
        Object obj;
        CoroutineContext context = dVar.getContext();
        c2.i(context);
        d d10 = c.d(dVar);
        if (d10 instanceof j) {
            jVar = (j) d10;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            obj = Unit.f39065a;
        } else {
            if (jVar.f45856d.Z0(context)) {
                jVar.p(context, Unit.f39065a);
            } else {
                h3 h3Var = new h3();
                CoroutineContext plus = context.plus(h3Var);
                Unit unit = Unit.f39065a;
                jVar.p(plus, unit);
                if (h3Var.f43784a) {
                    if (k.d(jVar)) {
                        obj = d.f();
                    } else {
                        obj = unit;
                    }
                }
            }
            obj = d.f();
        }
        if (obj == d.f()) {
            h.c(dVar);
        }
        if (obj == d.f()) {
            return obj;
        }
        return Unit.f39065a;
    }
}
