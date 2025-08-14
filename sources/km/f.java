package km;

import im.c;
import im.i;
import im.n;
import im.q;
import im.r;
import im.s;
import im.u;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class f {
    public static final q a(@NotNull q qVar, @NotNull g gVar) {
        if (qVar.e0()) {
            return qVar.M();
        }
        if (qVar.f0()) {
            return gVar.a(qVar.N());
        }
        return null;
    }

    @NotNull
    public static final List<q> b(@NotNull c cVar, @NotNull g gVar) {
        List<q> s02 = cVar.s0();
        if (!(!s02.isEmpty())) {
            s02 = null;
        }
        if (s02 == null) {
            List<Integer> r02 = cVar.r0();
            s02 = new ArrayList<>(s.u(r02, 10));
            for (Integer intValue : r02) {
                s02.add(gVar.a(intValue.intValue()));
            }
        }
        return s02;
    }

    @NotNull
    public static final List<q> c(@NotNull i iVar, @NotNull g gVar) {
        List<q> T = iVar.T();
        if (!(!T.isEmpty())) {
            T = null;
        }
        if (T == null) {
            List<Integer> S = iVar.S();
            T = new ArrayList<>(s.u(S, 10));
            for (Integer intValue : S) {
                T.add(gVar.a(intValue.intValue()));
            }
        }
        return T;
    }

    @NotNull
    public static final List<q> d(@NotNull n nVar, @NotNull g gVar) {
        List<q> S = nVar.S();
        if (!(!S.isEmpty())) {
            S = null;
        }
        if (S == null) {
            List<Integer> R = nVar.R();
            S = new ArrayList<>(s.u(R, 10));
            for (Integer intValue : R) {
                S.add(gVar.a(intValue.intValue()));
            }
        }
        return S;
    }

    @NotNull
    public static final q e(@NotNull r rVar, @NotNull g gVar) {
        if (rVar.Y()) {
            return rVar.O();
        }
        if (rVar.Z()) {
            return gVar.a(rVar.P());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
    }

    public static final q f(@NotNull q qVar, @NotNull g gVar) {
        if (qVar.j0()) {
            return qVar.W();
        }
        if (qVar.k0()) {
            return gVar.a(qVar.X());
        }
        return null;
    }

    public static final boolean g(@NotNull i iVar) {
        return iVar.q0() || iVar.r0();
    }

    public static final boolean h(@NotNull n nVar) {
        return nVar.n0() || nVar.o0();
    }

    public static final q i(@NotNull c cVar, @NotNull g gVar) {
        if (cVar.j1()) {
            return cVar.E0();
        }
        if (cVar.k1()) {
            return gVar.a(cVar.F0());
        }
        return null;
    }

    public static final q j(@NotNull q qVar, @NotNull g gVar) {
        if (qVar.m0()) {
            return qVar.Z();
        }
        if (qVar.n0()) {
            return gVar.a(qVar.a0());
        }
        return null;
    }

    public static final q k(@NotNull i iVar, @NotNull g gVar) {
        if (iVar.q0()) {
            return iVar.a0();
        }
        if (iVar.r0()) {
            return gVar.a(iVar.b0());
        }
        return null;
    }

    public static final q l(@NotNull n nVar, @NotNull g gVar) {
        if (nVar.n0()) {
            return nVar.Z();
        }
        if (nVar.o0()) {
            return gVar.a(nVar.a0());
        }
        return null;
    }

    @NotNull
    public static final q m(@NotNull i iVar, @NotNull g gVar) {
        if (iVar.s0()) {
            return iVar.c0();
        }
        if (iVar.t0()) {
            return gVar.a(iVar.d0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
    }

    @NotNull
    public static final q n(@NotNull n nVar, @NotNull g gVar) {
        if (nVar.p0()) {
            return nVar.b0();
        }
        if (nVar.q0()) {
            return gVar.a(nVar.c0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
    }

    @NotNull
    public static final List<q> o(@NotNull c cVar, @NotNull g gVar) {
        List<q> V0 = cVar.V0();
        if (!(!V0.isEmpty())) {
            V0 = null;
        }
        if (V0 == null) {
            List<Integer> U0 = cVar.U0();
            V0 = new ArrayList<>(s.u(U0, 10));
            for (Integer intValue : U0) {
                V0.add(gVar.a(intValue.intValue()));
            }
        }
        return V0;
    }

    public static final q p(@NotNull q.b bVar, @NotNull g gVar) {
        if (bVar.w()) {
            return bVar.t();
        }
        if (bVar.x()) {
            return gVar.a(bVar.u());
        }
        return null;
    }

    @NotNull
    public static final q q(@NotNull u uVar, @NotNull g gVar) {
        if (uVar.N()) {
            return uVar.H();
        }
        if (uVar.O()) {
            return gVar.a(uVar.I());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
    }

    @NotNull
    public static final q r(@NotNull r rVar, @NotNull g gVar) {
        if (rVar.c0()) {
            return rVar.V();
        }
        if (rVar.d0()) {
            return gVar.a(rVar.W());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
    }

    @NotNull
    public static final List<q> s(@NotNull s sVar, @NotNull g gVar) {
        List<q> N = sVar.N();
        if (!(!N.isEmpty())) {
            N = null;
        }
        if (N == null) {
            List<Integer> M = sVar.M();
            N = new ArrayList<>(s.u(M, 10));
            for (Integer intValue : M) {
                N.add(gVar.a(intValue.intValue()));
            }
        }
        return N;
    }

    public static final q t(@NotNull u uVar, @NotNull g gVar) {
        if (uVar.P()) {
            return uVar.J();
        }
        if (uVar.Q()) {
            return gVar.a(uVar.K());
        }
        return null;
    }
}
