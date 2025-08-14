package kotlin.reflect.jvm.internal.impl.types.checker;

import dn.a;
import dn.d;
import dn.e;
import dn.f;
import dn.g;
import dn.i;
import dn.j;
import dn.k;
import dn.l;
import dn.m;
import dn.n;
import dn.o;
import dn.t;
import dn.u;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.n0;
import kotlin.reflect.jvm.internal.impl.types.checker.b;
import kotlin.reflect.jvm.internal.impl.types.e1;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class p implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p f42970a = new p();

    private p() {
    }

    public boolean A(@NotNull n nVar, @NotNull n nVar2) {
        return b.a.a(this, nVar, nVar2);
    }

    public boolean A0(i iVar) {
        k f10 = f(iVar);
        return (f10 != null ? d(f10) : null) != null;
    }

    public boolean B(@NotNull n nVar) {
        return b.a.I(this, nVar);
    }

    @NotNull
    public e1.c B0(@NotNull k kVar) {
        return b.a.k0(this, kVar);
    }

    public j C(@NotNull g gVar) {
        return b.a.h(this, gVar);
    }

    @NotNull
    public List<i> C0(@NotNull o oVar) {
        return b.a.z(this, oVar);
    }

    @NotNull
    public i D(@NotNull i iVar) {
        return b.a.e0(this, iVar);
    }

    public List<k> D0(k kVar, n nVar) {
        return null;
    }

    @NotNull
    public m E(l lVar, int i10) {
        if (lVar instanceof k) {
            return z0((i) lVar, i10);
        }
        if (lVar instanceof a) {
            return (m) ((a) lVar).get(i10);
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + n0.b(lVar.getClass())).toString());
    }

    public boolean E0(@NotNull n nVar) {
        return b.a.G(this, nVar);
    }

    public o F(@NotNull t tVar) {
        return b.a.w(this, tVar);
    }

    public boolean F0(i iVar) {
        g s02 = s0(iVar);
        return (s02 != null ? R(s02) : null) != null;
    }

    public boolean G(@NotNull d dVar) {
        return b.a.U(this, dVar);
    }

    @NotNull
    public e1 G0(boolean z10, boolean z11) {
        return b.a.f0(this, z10, z11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = b(r0, true);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public dn.i H(dn.i r3) {
        /*
            r2 = this;
            dn.k r0 = r2.f(r3)
            if (r0 == 0) goto L_0x000e
            r1 = 1
            dn.k r0 = r2.b(r0, r1)
            if (r0 == 0) goto L_0x000e
            r3 = r0
        L_0x000e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.p.H(dn.i):dn.i");
    }

    public boolean I(@NotNull m mVar) {
        return b.a.X(this, mVar);
    }

    public boolean J(@NotNull n nVar) {
        return b.a.N(this, nVar);
    }

    public boolean K(@NotNull n nVar) {
        return b.a.Q(this, nVar);
    }

    public boolean L(i iVar) {
        return K(Z(iVar)) && !a0(iVar);
    }

    public boolean M(@NotNull n nVar) {
        return b.a.H(this, nVar);
    }

    @NotNull
    public i N(@NotNull i iVar, boolean z10) {
        return b.a.p0(this, iVar, z10);
    }

    @NotNull
    public i O(@NotNull m mVar) {
        return b.a.v(this, mVar);
    }

    @NotNull
    public Collection<i> P(@NotNull k kVar) {
        return b.a.i0(this, kVar);
    }

    @NotNull
    public u Q(@NotNull m mVar) {
        return b.a.A(this, mVar);
    }

    public f R(@NotNull g gVar) {
        return b.a.f(this, gVar);
    }

    public boolean S(@NotNull k kVar, @NotNull k kVar2) {
        return b.a.E(this, kVar, kVar2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = g(r0);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public dn.k T(dn.i r2) {
        /*
            r1 = this;
            dn.g r0 = r1.s0(r2)
            if (r0 == 0) goto L_0x000c
            dn.k r0 = r1.g(r0)
            if (r0 != 0) goto L_0x0010
        L_0x000c:
            dn.k r0 = r1.f(r2)
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.p.T(dn.i):dn.k");
    }

    @NotNull
    public i U(@NotNull k kVar, @NotNull k kVar2) {
        return b.a.m(this, kVar, kVar2);
    }

    public boolean V(@NotNull i iVar, @NotNull c cVar) {
        return b.a.C(this, iVar, cVar);
    }

    public boolean W(@NotNull n nVar) {
        return b.a.L(this, nVar);
    }

    public int X(@NotNull n nVar) {
        return b.a.h0(this, nVar);
    }

    public boolean Y(i iVar) {
        return y(T(iVar)) != y(i0(iVar));
    }

    @NotNull
    public n Z(i iVar) {
        k f10 = f(iVar);
        if (f10 == null) {
            f10 = T(iVar);
        }
        return c(f10);
    }

    public boolean a(@NotNull k kVar) {
        return b.a.V(this, kVar);
    }

    public boolean a0(@NotNull i iVar) {
        return b.a.R(this, iVar);
    }

    @NotNull
    public k b(@NotNull k kVar, boolean z10) {
        return b.a.q0(this, kVar, z10);
    }

    public boolean b0(i iVar) {
        return (iVar instanceof k) && y((k) iVar);
    }

    @NotNull
    public n c(@NotNull k kVar) {
        return b.a.n0(this, kVar);
    }

    @NotNull
    public i c0(@NotNull List<? extends i> list) {
        return b.a.F(this, list);
    }

    public d d(@NotNull k kVar) {
        return b.a.d(this, kVar);
    }

    @NotNull
    public nm.d d0(@NotNull n nVar) {
        return b.a.p(this, nVar);
    }

    @NotNull
    public k e(@NotNull g gVar) {
        return b.a.o0(this, gVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = p0(r0);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public dn.k e0(dn.k r2) {
        /*
            r1 = this;
            dn.e r0 = r1.r(r2)
            if (r0 == 0) goto L_0x000e
            dn.k r0 = r1.p0(r0)
            if (r0 != 0) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r2 = r0
        L_0x000e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.p.e0(dn.k):dn.k");
    }

    public k f(@NotNull i iVar) {
        return b.a.i(this, iVar);
    }

    public ml.i f0(@NotNull n nVar) {
        return b.a.s(this, nVar);
    }

    @NotNull
    public k g(@NotNull g gVar) {
        return b.a.c0(this, gVar);
    }

    public int g0(l lVar) {
        if (lVar instanceof k) {
            return u((i) lVar);
        }
        if (lVar instanceof a) {
            return ((a) lVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + n0.b(lVar.getClass())).toString());
    }

    public ml.i h(@NotNull n nVar) {
        return b.a.t(this, nVar);
    }

    @NotNull
    public o h0(@NotNull n nVar, int i10) {
        return b.a.q(this, nVar, i10);
    }

    public m i(k kVar, int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < u(kVar)) {
            z10 = true;
        }
        if (z10) {
            return z0(kVar, i10);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = e(r0);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public dn.k i0(dn.i r2) {
        /*
            r1 = this;
            dn.g r0 = r1.s0(r2)
            if (r0 == 0) goto L_0x000c
            dn.k r0 = r1.e(r0)
            if (r0 != 0) goto L_0x0010
        L_0x000c:
            dn.k r0 = r1.f(r2)
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.p.i0(dn.i):dn.k");
    }

    @NotNull
    public i j(@NotNull o oVar) {
        return b.a.u(this, oVar);
    }

    public boolean j0(@NotNull i iVar) {
        return b.a.a0(this, iVar);
    }

    public boolean k(k kVar) {
        return M(c(kVar));
    }

    public boolean k0(@NotNull n nVar) {
        return b.a.J(this, nVar);
    }

    public boolean l(@NotNull k kVar) {
        return b.a.Z(this, kVar);
    }

    public boolean l0(@NotNull n nVar) {
        return b.a.M(this, nVar);
    }

    @NotNull
    public List<o> m(@NotNull n nVar) {
        return b.a.r(this, nVar);
    }

    @NotNull
    public m m0(@NotNull i iVar) {
        return b.a.j(this, iVar);
    }

    @NotNull
    public dn.b n(@NotNull d dVar) {
        return b.a.l(this, dVar);
    }

    public boolean n0(@NotNull d dVar) {
        return b.a.S(this, dVar);
    }

    public boolean o(@NotNull i iVar) {
        return b.a.P(this, iVar);
    }

    public boolean o0(@NotNull i iVar) {
        return b.a.K(this, iVar);
    }

    public i p(@NotNull d dVar) {
        return b.a.d0(this, dVar);
    }

    @NotNull
    public k p0(@NotNull e eVar) {
        return b.a.g0(this, eVar);
    }

    public boolean q(@NotNull n nVar) {
        return b.a.b0(this, nVar);
    }

    public boolean q0(k kVar) {
        return l0(c(kVar));
    }

    public e r(@NotNull k kVar) {
        return b.a.e(this, kVar);
    }

    @NotNull
    public List<m> r0(@NotNull i iVar) {
        return b.a.o(this, iVar);
    }

    public i s(@NotNull i iVar) {
        return b.a.y(this, iVar);
    }

    public g s0(@NotNull i iVar) {
        return b.a.g(this, iVar);
    }

    @NotNull
    public u t(@NotNull o oVar) {
        return b.a.B(this, oVar);
    }

    @NotNull
    public dn.c t0(@NotNull d dVar) {
        return b.a.m0(this, dVar);
    }

    public int u(@NotNull i iVar) {
        return b.a.b(this, iVar);
    }

    public boolean u0(i iVar) {
        k f10 = f(iVar);
        return (f10 != null ? r(f10) : null) != null;
    }

    @NotNull
    public l v(@NotNull k kVar) {
        return b.a.c(this, kVar);
    }

    public boolean v0(@NotNull o oVar, n nVar) {
        return b.a.D(this, oVar, nVar);
    }

    @NotNull
    public Collection<i> w(@NotNull n nVar) {
        return b.a.l0(this, nVar);
    }

    public boolean w0(@NotNull k kVar) {
        return b.a.T(this, kVar);
    }

    public k x(@NotNull k kVar, @NotNull dn.b bVar) {
        return b.a.k(this, kVar, bVar);
    }

    @NotNull
    public m x0(@NotNull dn.c cVar) {
        return b.a.j0(this, cVar);
    }

    public boolean y(@NotNull k kVar) {
        return b.a.O(this, kVar);
    }

    public boolean y0(@NotNull k kVar) {
        return b.a.Y(this, kVar);
    }

    public o z(@NotNull n nVar) {
        return b.a.x(this, nVar);
    }

    @NotNull
    public m z0(@NotNull i iVar, int i10) {
        return b.a.n(this, iVar, i10);
    }
}
