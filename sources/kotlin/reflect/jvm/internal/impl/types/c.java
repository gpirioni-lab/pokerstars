package kotlin.reflect.jvm.internal.impl.types;

import dn.d;
import dn.i;
import dn.k;
import dn.n;
import dn.p;
import java.util.ArrayDeque;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.e1;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f42938a = new c();

    private c() {
    }

    private final boolean c(e1 e1Var, k kVar, n nVar) {
        p j10 = e1Var.j();
        if (j10.L(kVar)) {
            return true;
        }
        if (j10.y(kVar)) {
            return false;
        }
        if (!e1Var.n() || !j10.y0(kVar)) {
            return j10.A(j10.c(kVar), nVar);
        }
        return true;
    }

    private final boolean e(e1 e1Var, k kVar, k kVar2) {
        p j10 = e1Var.j();
        if (f.f43028b) {
            if (!j10.a(kVar) && !j10.J(j10.c(kVar))) {
                boolean l10 = e1Var.l(kVar);
            }
            if (!j10.a(kVar2)) {
                boolean l11 = e1Var.l(kVar2);
            }
        }
        if (j10.y(kVar2) || j10.u0(kVar) || j10.o(kVar)) {
            return true;
        }
        if ((kVar instanceof d) && j10.G((d) kVar)) {
            return true;
        }
        c cVar = f42938a;
        if (cVar.a(e1Var, kVar, e1.c.b.f42997a)) {
            return true;
        }
        if (!j10.u0(kVar2) && !cVar.a(e1Var, kVar2, e1.c.d.f42999a) && !j10.k(kVar)) {
            return cVar.b(e1Var, kVar, j10.c(kVar2));
        }
        return false;
    }

    public final boolean a(@NotNull e1 e1Var, @NotNull k kVar, @NotNull e1.c cVar) {
        boolean z10;
        e1.c cVar2;
        boolean z11;
        k kVar2 = kVar;
        p j10 = e1Var.j();
        if ((!j10.k(kVar2) || j10.y(kVar2)) && !j10.u0(kVar2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            e1Var.k();
            ArrayDeque<k> h10 = e1Var.h();
            Set<k> i10 = e1Var.i();
            h10.push(kVar2);
            while (!h10.isEmpty()) {
                if (i10.size() <= 1000) {
                    k pop = h10.pop();
                    if (i10.add(pop)) {
                        if (j10.y(pop)) {
                            cVar2 = e1.c.C0794c.f42998a;
                        } else {
                            cVar2 = cVar;
                        }
                        if (!(!Intrinsics.a(cVar2, e1.c.C0794c.f42998a))) {
                            cVar2 = null;
                        }
                        if (cVar2 == null) {
                            continue;
                        } else {
                            p j11 = e1Var.j();
                            for (i a10 : j11.w(j11.c(pop))) {
                                e1 e1Var2 = e1Var;
                                k a11 = cVar2.a(e1Var, a10);
                                if ((!j10.k(a11) || j10.y(a11)) && !j10.u0(a11)) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    e1Var.e();
                                } else {
                                    h10.add(a11);
                                }
                            }
                        }
                    }
                    e1 e1Var3 = e1Var;
                } else {
                    throw new IllegalStateException(("Too many supertypes for type: " + kVar2 + ". Supertypes = " + z.r0(i10, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).toString());
                }
            }
            e1 e1Var4 = e1Var;
            e1Var.e();
            return false;
        }
        return true;
    }

    public final boolean b(@NotNull e1 e1Var, @NotNull k kVar, @NotNull n nVar) {
        e1.c cVar;
        p j10 = e1Var.j();
        if (f42938a.c(e1Var, kVar, nVar)) {
            return true;
        }
        e1Var.k();
        ArrayDeque<k> h10 = e1Var.h();
        Set<k> i10 = e1Var.i();
        h10.push(kVar);
        while (!h10.isEmpty()) {
            if (i10.size() <= 1000) {
                k pop = h10.pop();
                if (i10.add(pop)) {
                    if (j10.y(pop)) {
                        cVar = e1.c.C0794c.f42998a;
                    } else {
                        cVar = e1.c.b.f42997a;
                    }
                    if (!(!Intrinsics.a(cVar, e1.c.C0794c.f42998a))) {
                        cVar = null;
                    }
                    if (cVar == null) {
                        continue;
                    } else {
                        p j11 = e1Var.j();
                        for (i a10 : j11.w(j11.c(pop))) {
                            k a11 = cVar.a(e1Var, a10);
                            if (f42938a.c(e1Var, a11, nVar)) {
                                e1Var.e();
                                return true;
                            }
                            h10.add(a11);
                        }
                        continue;
                    }
                }
            } else {
                throw new IllegalStateException(("Too many supertypes for type: " + kVar + ". Supertypes = " + z.r0(i10, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).toString());
            }
        }
        e1Var.e();
        return false;
    }

    public final boolean d(@NotNull e1 e1Var, @NotNull k kVar, @NotNull k kVar2) {
        return e(e1Var, kVar, kVar2);
    }
}
