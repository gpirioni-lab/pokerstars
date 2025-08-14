package q1;

import java.util.ArrayList;
import m1.d;
import p1.d;
import p1.e;
import p1.f;
import p1.h;
import p1.i;
import p1.k;
import p1.l;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<e> f13776a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private a f13777b = new a();

    /* renamed from: c  reason: collision with root package name */
    private f f13778c;

    public static class a {

        /* renamed from: k  reason: collision with root package name */
        public static int f13779k = 0;

        /* renamed from: l  reason: collision with root package name */
        public static int f13780l = 1;

        /* renamed from: m  reason: collision with root package name */
        public static int f13781m = 2;

        /* renamed from: a  reason: collision with root package name */
        public e.b f13782a;

        /* renamed from: b  reason: collision with root package name */
        public e.b f13783b;

        /* renamed from: c  reason: collision with root package name */
        public int f13784c;

        /* renamed from: d  reason: collision with root package name */
        public int f13785d;

        /* renamed from: e  reason: collision with root package name */
        public int f13786e;

        /* renamed from: f  reason: collision with root package name */
        public int f13787f;

        /* renamed from: g  reason: collision with root package name */
        public int f13788g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f13789h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f13790i;

        /* renamed from: j  reason: collision with root package name */
        public int f13791j;
    }

    /* renamed from: q1.b$b  reason: collision with other inner class name */
    public interface C0191b {
        void a();

        void b(e eVar, a aVar);
    }

    public b(f fVar) {
        this.f13778c = fVar;
    }

    private boolean a(C0191b bVar, e eVar, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        this.f13777b.f13782a = eVar.A();
        this.f13777b.f13783b = eVar.T();
        this.f13777b.f13784c = eVar.W();
        this.f13777b.f13785d = eVar.x();
        a aVar = this.f13777b;
        aVar.f13790i = false;
        aVar.f13791j = i10;
        e.b bVar2 = aVar.f13782a;
        e.b bVar3 = e.b.MATCH_CONSTRAINT;
        if (bVar2 == bVar3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (aVar.f13783b == bVar3) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 || eVar.f13401d0 <= 0.0f) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (!z11 || eVar.f13401d0 <= 0.0f) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z12 && eVar.f13442y[0] == 4) {
            aVar.f13782a = e.b.FIXED;
        }
        if (z13 && eVar.f13442y[1] == 4) {
            aVar.f13783b = e.b.FIXED;
        }
        bVar.b(eVar, aVar);
        eVar.k1(this.f13777b.f13786e);
        eVar.L0(this.f13777b.f13787f);
        eVar.K0(this.f13777b.f13789h);
        eVar.A0(this.f13777b.f13788g);
        a aVar2 = this.f13777b;
        aVar2.f13791j = a.f13779k;
        return aVar2.f13790i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008d, code lost:
        if (r8 != r9) goto L_0x0097;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0094, code lost:
        if (r5.f13401d0 <= 0.0f) goto L_0x0097;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b(p1.f r13) {
        /*
            r12 = this;
            java.util.ArrayList<p1.e> r0 = r13.L0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.U1(r1)
            q1.b$b r2 = r13.J1()
            r3 = 0
            r4 = 0
        L_0x0012:
            if (r4 >= r0) goto L_0x00a4
            java.util.ArrayList<p1.e> r5 = r13.L0
            java.lang.Object r5 = r5.get(r4)
            p1.e r5 = (p1.e) r5
            boolean r6 = r5 instanceof p1.h
            if (r6 == 0) goto L_0x0022
            goto L_0x00a0
        L_0x0022:
            boolean r6 = r5 instanceof p1.a
            if (r6 == 0) goto L_0x0028
            goto L_0x00a0
        L_0x0028:
            boolean r6 = r5.l0()
            if (r6 == 0) goto L_0x0030
            goto L_0x00a0
        L_0x0030:
            if (r1 == 0) goto L_0x0047
            q1.l r6 = r5.f13402e
            if (r6 == 0) goto L_0x0047
            q1.n r7 = r5.f13404f
            if (r7 == 0) goto L_0x0047
            q1.g r6 = r6.f13851e
            boolean r6 = r6.f13812j
            if (r6 == 0) goto L_0x0047
            q1.g r6 = r7.f13851e
            boolean r6 = r6.f13812j
            if (r6 == 0) goto L_0x0047
            goto L_0x00a0
        L_0x0047:
            p1.e$b r6 = r5.u(r3)
            r7 = 1
            p1.e$b r8 = r5.u(r7)
            p1.e$b r9 = p1.e.b.MATCH_CONSTRAINT
            if (r6 != r9) goto L_0x0060
            int r10 = r5.f13438w
            if (r10 == r7) goto L_0x0060
            if (r8 != r9) goto L_0x0060
            int r10 = r5.f13440x
            if (r10 == r7) goto L_0x0060
            r10 = 1
            goto L_0x0061
        L_0x0060:
            r10 = 0
        L_0x0061:
            if (r10 != 0) goto L_0x0097
            boolean r11 = r13.U1(r7)
            if (r11 == 0) goto L_0x0097
            boolean r11 = r5 instanceof p1.l
            if (r11 != 0) goto L_0x0097
            if (r6 != r9) goto L_0x007c
            int r11 = r5.f13438w
            if (r11 != 0) goto L_0x007c
            if (r8 == r9) goto L_0x007c
            boolean r11 = r5.i0()
            if (r11 != 0) goto L_0x007c
            r10 = 1
        L_0x007c:
            if (r8 != r9) goto L_0x008b
            int r11 = r5.f13440x
            if (r11 != 0) goto L_0x008b
            if (r6 == r9) goto L_0x008b
            boolean r11 = r5.i0()
            if (r11 != 0) goto L_0x008b
            r10 = 1
        L_0x008b:
            if (r6 == r9) goto L_0x008f
            if (r8 != r9) goto L_0x0097
        L_0x008f:
            float r6 = r5.f13401d0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x0097
            goto L_0x0098
        L_0x0097:
            r7 = r10
        L_0x0098:
            if (r7 == 0) goto L_0x009b
            goto L_0x00a0
        L_0x009b:
            int r6 = q1.b.a.f13779k
            r12.a(r2, r5, r6)
        L_0x00a0:
            int r4 = r4 + 1
            goto L_0x0012
        L_0x00a4:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.b.b(p1.f):void");
    }

    private void c(f fVar, String str, int i10, int i11, int i12) {
        int I = fVar.I();
        int H = fVar.H();
        fVar.a1(0);
        fVar.Z0(0);
        fVar.k1(i11);
        fVar.L0(i12);
        fVar.a1(I);
        fVar.Z0(H);
        this.f13778c.Y1(i10);
        this.f13778c.s1();
    }

    public long d(f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19;
        boolean z10;
        int i20;
        f fVar2;
        int i21;
        boolean z11;
        int i22;
        boolean z12;
        b bVar = this;
        f fVar3 = fVar;
        int i23 = i10;
        int i24 = i13;
        int i25 = i15;
        C0191b J1 = fVar.J1();
        int size = fVar3.L0.size();
        int W = fVar.W();
        int x10 = fVar.x();
        boolean b10 = k.b(i23, 128);
        boolean z13 = b10 || k.b(i23, 64);
        if (z13) {
            int i26 = 0;
            while (true) {
                if (i26 >= size) {
                    break;
                }
                e eVar = fVar3.L0.get(i26);
                e.b A = eVar.A();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                boolean z14 = (A == bVar2) && (eVar.T() == bVar2) && eVar.v() > 0.0f;
                if ((!eVar.i0() || !z14) && ((!eVar.k0() || !z14) && !(eVar instanceof l) && !eVar.i0() && !eVar.k0())) {
                    i26++;
                }
            }
            z13 = false;
        }
        if (z13) {
            boolean z15 = d.f12250r;
        }
        boolean z16 = z13 & ((i24 == 1073741824 && i25 == 1073741824) || b10);
        if (z16) {
            int min = Math.min(fVar.G(), i14);
            int min2 = Math.min(fVar.F(), i16);
            if (i24 == 1073741824 && fVar.W() != min) {
                fVar3.k1(min);
                fVar.N1();
            }
            if (i25 == 1073741824 && fVar.x() != min2) {
                fVar3.L0(min2);
                fVar.N1();
            }
            if (i24 == 1073741824 && i25 == 1073741824) {
                z10 = fVar3.F1(b10);
                i19 = 2;
            } else {
                boolean G1 = fVar3.G1(b10);
                if (i24 == 1073741824) {
                    G1 &= fVar3.H1(b10, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i25 == 1073741824) {
                    z10 = fVar3.H1(b10, 1) & G1;
                    i19++;
                } else {
                    z10 = G1;
                }
            }
            if (z10) {
                fVar3.p1(i24 == 1073741824, i25 == 1073741824);
            }
        } else {
            z10 = false;
            i19 = 0;
        }
        if (z10 && i19 == 2) {
            return 0;
        }
        int K1 = fVar.K1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = bVar.f13776a.size();
        if (size > 0) {
            c(fVar, "First pass", 0, W, x10);
        }
        if (size2 > 0) {
            e.b A2 = fVar.A();
            e.b bVar3 = e.b.WRAP_CONTENT;
            boolean z17 = A2 == bVar3;
            boolean z18 = fVar.T() == bVar3;
            int max = Math.max(fVar.W(), bVar.f13778c.I());
            int max2 = Math.max(fVar.x(), bVar.f13778c.H());
            int i27 = 0;
            boolean z19 = false;
            while (i27 < size2) {
                e eVar2 = bVar.f13776a.get(i27);
                if (!(eVar2 instanceof l)) {
                    i22 = K1;
                } else {
                    int W2 = eVar2.W();
                    int x11 = eVar2.x();
                    i22 = K1;
                    boolean a10 = bVar.a(J1, eVar2, a.f13780l) | z19;
                    int W3 = eVar2.W();
                    boolean z20 = a10;
                    int x12 = eVar2.x();
                    if (W3 != W2) {
                        eVar2.k1(W3);
                        if (z17 && eVar2.M() > max) {
                            max = Math.max(max, eVar2.M() + eVar2.o(d.b.RIGHT).f());
                        }
                        z12 = true;
                    } else {
                        z12 = z20;
                    }
                    if (x12 != x11) {
                        eVar2.L0(x12);
                        if (z18 && eVar2.r() > max2) {
                            max2 = Math.max(max2, eVar2.r() + eVar2.o(d.b.BOTTOM).f());
                        }
                        z12 = true;
                    }
                    z19 = z12 | ((l) eVar2).F1();
                }
                i27++;
                f fVar4 = fVar;
                K1 = i22;
            }
            int i28 = K1;
            int i29 = 0;
            int i30 = 2;
            while (i29 < i30) {
                int i31 = 0;
                while (i31 < size2) {
                    e eVar3 = bVar.f13776a.get(i31);
                    if ((!(eVar3 instanceof i) || (eVar3 instanceof l)) && !(eVar3 instanceof h) && eVar3.V() != 8 && ((!z16 || !eVar3.f13402e.f13851e.f13812j || !eVar3.f13404f.f13851e.f13812j) && !(eVar3 instanceof l))) {
                        int W4 = eVar3.W();
                        int x13 = eVar3.x();
                        z11 = z16;
                        int p10 = eVar3.p();
                        int i32 = a.f13780l;
                        i21 = size2;
                        if (i29 == 1) {
                            i32 = a.f13781m;
                        }
                        boolean a11 = bVar.a(J1, eVar3, i32) | z19;
                        int W5 = eVar3.W();
                        int x14 = eVar3.x();
                        if (W5 != W4) {
                            eVar3.k1(W5);
                            if (z17 && eVar3.M() > max) {
                                max = Math.max(max, eVar3.M() + eVar3.o(d.b.RIGHT).f());
                            }
                            a11 = true;
                        }
                        if (x14 != x13) {
                            eVar3.L0(x14);
                            if (z18 && eVar3.r() > max2) {
                                max2 = Math.max(max2, eVar3.r() + eVar3.o(d.b.BOTTOM).f());
                            }
                            a11 = true;
                        }
                        z19 = (!eVar3.Z() || p10 == eVar3.p()) ? a11 : true;
                    } else {
                        z11 = z16;
                        i21 = size2;
                    }
                    i31++;
                    bVar = this;
                    z16 = z11;
                    size2 = i21;
                }
                boolean z21 = z16;
                int i33 = size2;
                if (!z19) {
                    break;
                }
                i29++;
                c(fVar, "intermediate pass", i29, W, x10);
                bVar = this;
                z16 = z21;
                size2 = i33;
                i30 = 2;
                z19 = false;
            }
            fVar2 = fVar;
            i20 = i28;
        } else {
            fVar2 = fVar;
            i20 = K1;
        }
        fVar2.X1(i20);
        return 0;
    }

    public void e(f fVar) {
        this.f13776a.clear();
        int size = fVar.L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = fVar.L0.get(i10);
            e.b A = eVar.A();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (A == bVar || eVar.T() == bVar) {
                this.f13776a.add(eVar);
            }
        }
        fVar.N1();
    }
}
