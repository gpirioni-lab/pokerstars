package q1;

import java.util.ArrayList;
import java.util.Iterator;
import p1.a;
import p1.d;
import p1.e;
import p1.f;
import q1.b;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static b.a f13816a = new b.a();

    /* renamed from: b  reason: collision with root package name */
    private static int f13817b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static int f13818c = 0;

    private static boolean a(int i10, e eVar) {
        f fVar;
        boolean z10;
        boolean z11;
        e.b bVar;
        e.b bVar2;
        e.b A = eVar.A();
        e.b T = eVar.T();
        if (eVar.K() != null) {
            fVar = (f) eVar.K();
        } else {
            fVar = null;
        }
        if (fVar != null) {
            e.b A2 = fVar.A();
            e.b bVar3 = e.b.FIXED;
        }
        if (fVar != null) {
            e.b T2 = fVar.T();
            e.b bVar4 = e.b.FIXED;
        }
        e.b bVar5 = e.b.FIXED;
        if (A == bVar5 || eVar.n0() || A == e.b.WRAP_CONTENT || ((A == (bVar2 = e.b.MATCH_CONSTRAINT) && eVar.f13438w == 0 && eVar.f13401d0 == 0.0f && eVar.a0(0)) || (A == bVar2 && eVar.f13438w == 1 && eVar.d0(0, eVar.W())))) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (T == bVar5 || eVar.o0() || T == e.b.WRAP_CONTENT || ((T == (bVar = e.b.MATCH_CONSTRAINT) && eVar.f13440x == 0 && eVar.f13401d0 == 0.0f && eVar.a0(1)) || (T == bVar && eVar.f13440x == 1 && eVar.d0(1, eVar.x())))) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (eVar.f13401d0 > 0.0f && (z10 || z11)) {
            return true;
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }

    private static void b(int i10, e eVar, b.C0191b bVar, boolean z10) {
        boolean z11;
        d dVar;
        d dVar2;
        boolean z12;
        d dVar3;
        d dVar4;
        e eVar2 = eVar;
        b.C0191b bVar2 = bVar;
        boolean z13 = z10;
        if (!eVar.g0()) {
            f13817b++;
            if (!(eVar2 instanceof f) && eVar.m0()) {
                int i11 = i10 + 1;
                if (a(i11, eVar2)) {
                    f.T1(i11, eVar2, bVar2, new b.a(), b.a.f13779k);
                }
            }
            d o10 = eVar2.o(d.b.LEFT);
            d o11 = eVar2.o(d.b.RIGHT);
            int e10 = o10.e();
            int e11 = o11.e();
            if (o10.d() != null && o10.n()) {
                Iterator<d> it = o10.d().iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    e eVar3 = next.f13387d;
                    int i12 = i10 + 1;
                    boolean a10 = a(i12, eVar3);
                    if (eVar3.m0() && a10) {
                        f.T1(i12, eVar3, bVar2, new b.a(), b.a.f13779k);
                    }
                    if ((next != eVar3.O || (dVar4 = eVar3.Q.f13389f) == null || !dVar4.n()) && (next != eVar3.Q || (dVar3 = eVar3.O.f13389f) == null || !dVar3.n())) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    e.b A = eVar3.A();
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    if (A != bVar3 || a10) {
                        if (!eVar3.m0()) {
                            d dVar5 = eVar3.O;
                            if (next == dVar5 && eVar3.Q.f13389f == null) {
                                int f10 = dVar5.f() + e10;
                                eVar3.F0(f10, eVar3.W() + f10);
                                b(i12, eVar3, bVar2, z13);
                            } else {
                                d dVar6 = eVar3.Q;
                                if (next == dVar6 && dVar5.f13389f == null) {
                                    int f11 = e10 - dVar6.f();
                                    eVar3.F0(f11 - eVar3.W(), f11);
                                    b(i12, eVar3, bVar2, z13);
                                } else if (z12 && !eVar3.i0()) {
                                    d(i12, bVar2, eVar3, z13);
                                }
                            }
                        }
                    } else if (eVar3.A() == bVar3 && eVar3.A >= 0 && eVar3.f13444z >= 0 && ((eVar3.V() == 8 || (eVar3.f13438w == 0 && eVar3.v() == 0.0f)) && !eVar3.i0() && !eVar3.l0() && z12 && !eVar3.i0())) {
                        e(i12, eVar2, bVar2, eVar3, z13);
                    }
                }
            }
            if (!(eVar2 instanceof p1.h)) {
                if (o11.d() != null && o11.n()) {
                    Iterator<d> it2 = o11.d().iterator();
                    while (it2.hasNext()) {
                        d next2 = it2.next();
                        e eVar4 = next2.f13387d;
                        int i13 = i10 + 1;
                        boolean a11 = a(i13, eVar4);
                        if (eVar4.m0() && a11) {
                            f.T1(i13, eVar4, bVar2, new b.a(), b.a.f13779k);
                        }
                        if ((next2 != eVar4.O || (dVar2 = eVar4.Q.f13389f) == null || !dVar2.n()) && (next2 != eVar4.Q || (dVar = eVar4.O.f13389f) == null || !dVar.n())) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        e.b A2 = eVar4.A();
                        e.b bVar4 = e.b.MATCH_CONSTRAINT;
                        if (A2 != bVar4 || a11) {
                            if (!eVar4.m0()) {
                                d dVar7 = eVar4.O;
                                if (next2 == dVar7 && eVar4.Q.f13389f == null) {
                                    int f12 = dVar7.f() + e11;
                                    eVar4.F0(f12, eVar4.W() + f12);
                                    b(i13, eVar4, bVar2, z13);
                                } else {
                                    d dVar8 = eVar4.Q;
                                    if (next2 == dVar8 && dVar7.f13389f == null) {
                                        int f13 = e11 - dVar8.f();
                                        eVar4.F0(f13 - eVar4.W(), f13);
                                        b(i13, eVar4, bVar2, z13);
                                    } else if (z11 && !eVar4.i0()) {
                                        d(i13, bVar2, eVar4, z13);
                                    }
                                }
                            }
                        } else if (eVar4.A() == bVar4 && eVar4.A >= 0 && eVar4.f13444z >= 0) {
                            if ((eVar4.V() == 8 || (eVar4.f13438w == 0 && eVar4.v() == 0.0f)) && !eVar4.i0() && !eVar4.l0() && z11 && !eVar4.i0()) {
                                e(i13, eVar2, bVar2, eVar4, z13);
                            }
                        }
                    }
                }
                eVar.q0();
            }
        }
    }

    private static void c(int i10, a aVar, b.C0191b bVar, int i11, boolean z10) {
        if (!aVar.t1()) {
            return;
        }
        if (i11 == 0) {
            b(i10 + 1, aVar, bVar, z10);
        } else {
            i(i10 + 1, aVar, bVar);
        }
    }

    private static void d(int i10, b.C0191b bVar, e eVar, boolean z10) {
        float f10;
        float y10 = eVar.y();
        int e10 = eVar.O.f13389f.e();
        int e11 = eVar.Q.f13389f.e();
        int f11 = eVar.O.f() + e10;
        int f12 = e11 - eVar.Q.f();
        if (e10 == e11) {
            y10 = 0.5f;
        } else {
            e10 = f11;
            e11 = f12;
        }
        int W = eVar.W();
        int i11 = (e11 - e10) - W;
        if (e10 > e11) {
            i11 = (e10 - e11) - W;
        }
        if (i11 > 0) {
            f10 = (y10 * ((float) i11)) + 0.5f;
        } else {
            f10 = y10 * ((float) i11);
        }
        int i12 = ((int) f10) + e10;
        int i13 = i12 + W;
        if (e10 > e11) {
            i13 = i12 - W;
        }
        eVar.F0(i12, i13);
        b(i10 + 1, eVar, bVar, z10);
    }

    private static void e(int i10, e eVar, b.C0191b bVar, e eVar2, boolean z10) {
        int i11;
        float y10 = eVar2.y();
        int e10 = eVar2.O.f13389f.e() + eVar2.O.f();
        int e11 = eVar2.Q.f13389f.e() - eVar2.Q.f();
        if (e11 >= e10) {
            int W = eVar2.W();
            if (eVar2.V() != 8) {
                int i12 = eVar2.f13438w;
                if (i12 == 2) {
                    if (eVar instanceof f) {
                        i11 = eVar.W();
                    } else {
                        i11 = eVar.K().W();
                    }
                    W = (int) (eVar2.y() * 0.5f * ((float) i11));
                } else if (i12 == 0) {
                    W = e11 - e10;
                }
                W = Math.max(eVar2.f13444z, W);
                int i13 = eVar2.A;
                if (i13 > 0) {
                    W = Math.min(i13, W);
                }
            }
            int i14 = e10 + ((int) ((y10 * ((float) ((e11 - e10) - W))) + 0.5f));
            eVar2.F0(i14, W + i14);
            b(i10 + 1, eVar2, bVar, z10);
        }
    }

    private static void f(int i10, b.C0191b bVar, e eVar) {
        float f10;
        float R = eVar.R();
        int e10 = eVar.P.f13389f.e();
        int e11 = eVar.R.f13389f.e();
        int f11 = eVar.P.f() + e10;
        int f12 = e11 - eVar.R.f();
        if (e10 == e11) {
            R = 0.5f;
        } else {
            e10 = f11;
            e11 = f12;
        }
        int x10 = eVar.x();
        int i11 = (e11 - e10) - x10;
        if (e10 > e11) {
            i11 = (e10 - e11) - x10;
        }
        if (i11 > 0) {
            f10 = (R * ((float) i11)) + 0.5f;
        } else {
            f10 = R * ((float) i11);
        }
        int i12 = (int) f10;
        int i13 = e10 + i12;
        int i14 = i13 + x10;
        if (e10 > e11) {
            i13 = e10 - i12;
            i14 = i13 - x10;
        }
        eVar.I0(i13, i14);
        i(i10 + 1, eVar, bVar);
    }

    private static void g(int i10, e eVar, b.C0191b bVar, e eVar2) {
        int i11;
        float R = eVar2.R();
        int e10 = eVar2.P.f13389f.e() + eVar2.P.f();
        int e11 = eVar2.R.f13389f.e() - eVar2.R.f();
        if (e11 >= e10) {
            int x10 = eVar2.x();
            if (eVar2.V() != 8) {
                int i12 = eVar2.f13440x;
                if (i12 == 2) {
                    if (eVar instanceof f) {
                        i11 = eVar.x();
                    } else {
                        i11 = eVar.K().x();
                    }
                    x10 = (int) (R * 0.5f * ((float) i11));
                } else if (i12 == 0) {
                    x10 = e11 - e10;
                }
                x10 = Math.max(eVar2.C, x10);
                int i13 = eVar2.D;
                if (i13 > 0) {
                    x10 = Math.min(i13, x10);
                }
            }
            int i14 = e10 + ((int) ((R * ((float) ((e11 - e10) - x10))) + 0.5f));
            eVar2.I0(i14, x10 + i14);
            i(i10 + 1, eVar2, bVar);
        }
    }

    public static void h(f fVar, b.C0191b bVar) {
        e.b A = fVar.A();
        e.b T = fVar.T();
        f13817b = 0;
        f13818c = 0;
        fVar.v0();
        ArrayList<e> r12 = fVar.r1();
        int size = r12.size();
        for (int i10 = 0; i10 < size; i10++) {
            r12.get(i10).v0();
        }
        boolean Q1 = fVar.Q1();
        if (A == e.b.FIXED) {
            fVar.F0(0, fVar.W());
        } else {
            fVar.G0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            e eVar = r12.get(i11);
            if (eVar instanceof p1.h) {
                p1.h hVar = (p1.h) eVar;
                if (hVar.s1() == 1) {
                    if (hVar.t1() != -1) {
                        hVar.w1(hVar.t1());
                    } else if (hVar.u1() != -1 && fVar.n0()) {
                        hVar.w1(fVar.W() - hVar.u1());
                    } else if (fVar.n0()) {
                        hVar.w1((int) ((hVar.v1() * ((float) fVar.W())) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((eVar instanceof a) && ((a) eVar).x1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                e eVar2 = r12.get(i12);
                if (eVar2 instanceof p1.h) {
                    p1.h hVar2 = (p1.h) eVar2;
                    if (hVar2.s1() == 1) {
                        b(0, hVar2, bVar, Q1);
                    }
                }
            }
        }
        b(0, fVar, bVar, Q1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                e eVar3 = r12.get(i13);
                if (eVar3 instanceof a) {
                    a aVar = (a) eVar3;
                    if (aVar.x1() == 0) {
                        c(0, aVar, bVar, 0, Q1);
                    }
                }
            }
        }
        if (T == e.b.FIXED) {
            fVar.I0(0, fVar.x());
        } else {
            fVar.H0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            e eVar4 = r12.get(i14);
            if (eVar4 instanceof p1.h) {
                p1.h hVar3 = (p1.h) eVar4;
                if (hVar3.s1() == 0) {
                    if (hVar3.t1() != -1) {
                        hVar3.w1(hVar3.t1());
                    } else if (hVar3.u1() != -1 && fVar.o0()) {
                        hVar3.w1(fVar.x() - hVar3.u1());
                    } else if (fVar.o0()) {
                        hVar3.w1((int) ((hVar3.v1() * ((float) fVar.x())) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((eVar4 instanceof a) && ((a) eVar4).x1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                e eVar5 = r12.get(i15);
                if (eVar5 instanceof p1.h) {
                    p1.h hVar4 = (p1.h) eVar5;
                    if (hVar4.s1() == 0) {
                        i(1, hVar4, bVar);
                    }
                }
            }
        }
        i(0, fVar, bVar);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                e eVar6 = r12.get(i16);
                if (eVar6 instanceof a) {
                    a aVar2 = (a) eVar6;
                    if (aVar2.x1() == 1) {
                        c(0, aVar2, bVar, 1, Q1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            e eVar7 = r12.get(i17);
            if (eVar7.m0() && a(0, eVar7)) {
                f.T1(0, eVar7, bVar, f13816a, b.a.f13779k);
                if (!(eVar7 instanceof p1.h)) {
                    b(0, eVar7, bVar, Q1);
                    i(0, eVar7, bVar);
                } else if (((p1.h) eVar7).s1() == 0) {
                    i(0, eVar7, bVar);
                } else {
                    b(0, eVar7, bVar, Q1);
                }
            }
        }
    }

    private static void i(int i10, e eVar, b.C0191b bVar) {
        boolean z10;
        d dVar;
        d dVar2;
        boolean z11;
        d dVar3;
        d dVar4;
        e eVar2 = eVar;
        b.C0191b bVar2 = bVar;
        if (!eVar.p0()) {
            f13818c++;
            if (!(eVar2 instanceof f) && eVar.m0()) {
                int i11 = i10 + 1;
                if (a(i11, eVar2)) {
                    f.T1(i11, eVar2, bVar2, new b.a(), b.a.f13779k);
                }
            }
            d o10 = eVar2.o(d.b.TOP);
            d o11 = eVar2.o(d.b.BOTTOM);
            int e10 = o10.e();
            int e11 = o11.e();
            if (o10.d() != null && o10.n()) {
                Iterator<d> it = o10.d().iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    e eVar3 = next.f13387d;
                    int i12 = i10 + 1;
                    boolean a10 = a(i12, eVar3);
                    if (eVar3.m0() && a10) {
                        f.T1(i12, eVar3, bVar2, new b.a(), b.a.f13779k);
                    }
                    if ((next != eVar3.P || (dVar4 = eVar3.R.f13389f) == null || !dVar4.n()) && (next != eVar3.R || (dVar3 = eVar3.P.f13389f) == null || !dVar3.n())) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    e.b T = eVar3.T();
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    if (T != bVar3 || a10) {
                        if (!eVar3.m0()) {
                            d dVar5 = eVar3.P;
                            if (next == dVar5 && eVar3.R.f13389f == null) {
                                int f10 = dVar5.f() + e10;
                                eVar3.I0(f10, eVar3.x() + f10);
                                i(i12, eVar3, bVar2);
                            } else {
                                d dVar6 = eVar3.R;
                                if (next == dVar6 && dVar5.f13389f == null) {
                                    int f11 = e10 - dVar6.f();
                                    eVar3.I0(f11 - eVar3.x(), f11);
                                    i(i12, eVar3, bVar2);
                                } else if (z11 && !eVar3.k0()) {
                                    f(i12, bVar2, eVar3);
                                }
                            }
                        }
                    } else if (eVar3.T() == bVar3 && eVar3.D >= 0 && eVar3.C >= 0) {
                        if ((eVar3.V() == 8 || (eVar3.f13440x == 0 && eVar3.v() == 0.0f)) && !eVar3.k0() && !eVar3.l0() && z11 && !eVar3.k0()) {
                            g(i12, eVar2, bVar2, eVar3);
                        }
                    }
                }
            }
            if (!(eVar2 instanceof p1.h)) {
                if (o11.d() != null && o11.n()) {
                    Iterator<d> it2 = o11.d().iterator();
                    while (it2.hasNext()) {
                        d next2 = it2.next();
                        e eVar4 = next2.f13387d;
                        int i13 = i10 + 1;
                        boolean a11 = a(i13, eVar4);
                        if (eVar4.m0() && a11) {
                            f.T1(i13, eVar4, bVar2, new b.a(), b.a.f13779k);
                        }
                        if ((next2 != eVar4.P || (dVar2 = eVar4.R.f13389f) == null || !dVar2.n()) && (next2 != eVar4.R || (dVar = eVar4.P.f13389f) == null || !dVar.n())) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        e.b T2 = eVar4.T();
                        e.b bVar4 = e.b.MATCH_CONSTRAINT;
                        if (T2 != bVar4 || a11) {
                            if (!eVar4.m0()) {
                                d dVar7 = eVar4.P;
                                if (next2 == dVar7 && eVar4.R.f13389f == null) {
                                    int f12 = dVar7.f() + e11;
                                    eVar4.I0(f12, eVar4.x() + f12);
                                    i(i13, eVar4, bVar2);
                                } else {
                                    d dVar8 = eVar4.R;
                                    if (next2 == dVar8 && dVar7.f13389f == null) {
                                        int f13 = e11 - dVar8.f();
                                        eVar4.I0(f13 - eVar4.x(), f13);
                                        i(i13, eVar4, bVar2);
                                    } else if (z10 && !eVar4.k0()) {
                                        f(i13, bVar2, eVar4);
                                    }
                                }
                            }
                        } else if (eVar4.T() == bVar4 && eVar4.D >= 0 && eVar4.C >= 0) {
                            if ((eVar4.V() == 8 || (eVar4.f13440x == 0 && eVar4.v() == 0.0f)) && !eVar4.k0() && !eVar4.l0() && z10 && !eVar4.k0()) {
                                g(i13, eVar2, bVar2, eVar4);
                            }
                        }
                    }
                }
                d o12 = eVar2.o(d.b.BASELINE);
                if (o12.d() != null && o12.n()) {
                    int e12 = o12.e();
                    Iterator<d> it3 = o12.d().iterator();
                    while (it3.hasNext()) {
                        d next3 = it3.next();
                        e eVar5 = next3.f13387d;
                        int i14 = i10 + 1;
                        boolean a12 = a(i14, eVar5);
                        if (eVar5.m0() && a12) {
                            f.T1(i14, eVar5, bVar2, new b.a(), b.a.f13779k);
                        }
                        if ((eVar5.T() != e.b.MATCH_CONSTRAINT || a12) && !eVar5.m0() && next3 == eVar5.S) {
                            eVar5.E0(next3.f() + e12);
                            try {
                                i(i14, eVar5, bVar2);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
                eVar.r0();
            }
        }
    }
}
