package xl;

import am.d;
import am.g;
import em.c0;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.n1;
import pl.u;
import pl.y;
import zl.e;

public final class j0 {
    public static final c a(@NotNull g gVar, @NotNull c0 c0Var) {
        boolean z10;
        Object obj;
        boolean z11;
        if (c0Var.w() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Iterator it = new d(gVar, c0Var, false, 4, (DefaultConstructorMarker) null).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                c cVar = (c) obj;
                nm.c[] f10 = v.f();
                int length = f10.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        z11 = false;
                        continue;
                        break;
                    }
                    if (Intrinsics.a(cVar.f(), f10[i10])) {
                        z11 = true;
                        continue;
                        break;
                    }
                    i10++;
                }
                if (z11) {
                    break;
                }
            }
            return (c) obj;
        }
        throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren't supported".toString());
    }

    public static final boolean b(@NotNull b bVar) {
        return (bVar instanceof y) && Intrinsics.a(bVar.j0(e.H), Boolean.TRUE);
    }

    public static final boolean c(@NotNull x xVar) {
        return xVar.c().invoke(v.e()) == g0.STRICT;
    }

    @NotNull
    public static final u d(@NotNull n1 n1Var) {
        return s.g(n1Var);
    }
}
