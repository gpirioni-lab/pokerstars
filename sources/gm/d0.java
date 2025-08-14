package gm;

import dn.i;
import dn.n;
import fm.s;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.p1;
import nm.b;
import nm.d;
import ol.c;
import org.jetbrains.annotations.NotNull;
import um.e;

public final class d0 {
    @NotNull
    public static final <T> T a(@NotNull o<T> oVar, @NotNull T t10, boolean z10) {
        return z10 ? oVar.b(t10) : t10;
    }

    public static final <T> T b(@NotNull p1 p1Var, @NotNull i iVar, @NotNull o<T> oVar, @NotNull c0 c0Var) {
        b bVar;
        n Z = p1Var.Z(iVar);
        if (!p1Var.M(Z)) {
            return null;
        }
        ml.i h10 = p1Var.h(Z);
        boolean z10 = true;
        if (h10 != null) {
            T d10 = oVar.d(h10);
            if (!p1Var.a0(iVar) && !s.c(p1Var, iVar)) {
                z10 = false;
            }
            return a(oVar, d10, z10);
        }
        ml.i f02 = p1Var.f0(Z);
        if (f02 != null) {
            return oVar.a('[' + e.get(f02).getDesc());
        }
        if (p1Var.q(Z)) {
            d d02 = p1Var.d0(Z);
            if (d02 != null) {
                bVar = c.f44290a.n(d02);
            } else {
                bVar = null;
            }
            if (bVar != null) {
                if (!c0Var.a()) {
                    List<c.a> i10 = c.f44290a.i();
                    if (!(i10 instanceof Collection) || !i10.isEmpty()) {
                        Iterator<T> it = i10.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (Intrinsics.a(((c.a) it.next()).d(), bVar)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    z10 = false;
                    if (z10) {
                        return null;
                    }
                }
                return oVar.e(um.d.b(bVar).f());
            }
        }
        return null;
    }
}
