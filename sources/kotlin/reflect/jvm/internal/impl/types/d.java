package kotlin.reflect.jvm.internal.impl.types;

import dn.g;
import dn.i;
import dn.k;
import dn.m;
import dn.p;
import org.jetbrains.annotations.NotNull;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f42978a = new d();

    private d() {
    }

    private final boolean a(p pVar, k kVar, k kVar2) {
        boolean z10;
        boolean z11;
        if (pVar.u(kVar) == pVar.u(kVar2) && pVar.y(kVar) == pVar.y(kVar2)) {
            if (pVar.r(kVar) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (pVar.r(kVar2) == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 == z11 && pVar.A(pVar.c(kVar), pVar.c(kVar2))) {
                if (pVar.S(kVar, kVar2)) {
                    return true;
                }
                int u10 = pVar.u(kVar);
                for (int i10 = 0; i10 < u10; i10++) {
                    m z02 = pVar.z0(kVar, i10);
                    m z03 = pVar.z0(kVar2, i10);
                    if (pVar.I(z02) != pVar.I(z03)) {
                        return false;
                    }
                    if (!pVar.I(z02) && (pVar.Q(z02) != pVar.Q(z03) || !c(pVar, pVar.O(z02), pVar.O(z03)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final boolean c(p pVar, i iVar, i iVar2) {
        if (iVar == iVar2) {
            return true;
        }
        k f10 = pVar.f(iVar);
        k f11 = pVar.f(iVar2);
        if (f10 != null && f11 != null) {
            return a(pVar, f10, f11);
        }
        g s02 = pVar.s0(iVar);
        g s03 = pVar.s0(iVar2);
        if (s02 == null || s03 == null || !a(pVar, pVar.g(s02), pVar.g(s03)) || !a(pVar, pVar.e(s02), pVar.e(s03))) {
            return false;
        }
        return true;
    }

    public final boolean b(@NotNull p pVar, @NotNull i iVar, @NotNull i iVar2) {
        return c(pVar, iVar, iVar2);
    }
}
