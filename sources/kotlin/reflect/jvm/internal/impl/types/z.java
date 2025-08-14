package kotlin.reflect.jvm.internal.impl.types;

import dn.i;
import dn.k;
import dn.n;
import dn.o;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;

public final class z {
    public static final i a(@NotNull p1 p1Var, @NotNull i iVar) {
        return b(p1Var, iVar, new HashSet());
    }

    private static final i b(p1 p1Var, i iVar, HashSet<n> hashSet) {
        i iVar2;
        boolean z10;
        i iVar3;
        n Z = p1Var.Z(iVar);
        if (!hashSet.add(Z)) {
            return null;
        }
        o z11 = p1Var.z(Z);
        if (z11 != null) {
            i j10 = p1Var.j(z11);
            iVar2 = b(p1Var, j10, hashSet);
            if (iVar2 == null) {
                return null;
            }
            if (p1Var.W(p1Var.Z(j10)) || ((j10 instanceof k) && p1Var.w0((k) j10))) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((iVar2 instanceof k) && p1Var.w0((k) iVar2) && p1Var.a0(iVar) && z10) {
                iVar3 = p1Var.H(j10);
            } else if (!p1Var.a0(iVar2) && p1Var.b0(iVar)) {
                iVar3 = p1Var.H(iVar2);
            }
            return iVar3;
        } else if (!p1Var.W(Z)) {
            return iVar;
        } else {
            i s10 = p1Var.s(iVar);
            if (s10 == null || (iVar2 = b(p1Var, s10, hashSet)) == null) {
                return null;
            }
            if (p1Var.a0(iVar)) {
                if (p1Var.a0(iVar2)) {
                    return iVar;
                }
                if (!(iVar2 instanceof k) || !p1Var.w0((k) iVar2)) {
                    return p1Var.H(iVar2);
                }
                return iVar;
            }
        }
        return iVar2;
    }
}
