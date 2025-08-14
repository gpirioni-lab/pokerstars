package p1;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import m1.d;
import m1.i;
import p1.e;
import q1.b;
import q1.e;

public class f extends m {
    b M0 = new b(this);
    public e N0 = new e(this);
    private int O0;
    protected b.C0191b P0 = null;
    private boolean Q0 = false;
    protected d R0 = new d();
    int S0;
    int T0;
    int U0;
    int V0;
    public int W0 = 0;
    public int X0 = 0;
    c[] Y0 = new c[4];
    c[] Z0 = new c[4];

    /* renamed from: a1  reason: collision with root package name */
    public boolean f13448a1 = false;

    /* renamed from: b1  reason: collision with root package name */
    public boolean f13449b1 = false;

    /* renamed from: c1  reason: collision with root package name */
    public boolean f13450c1 = false;

    /* renamed from: d1  reason: collision with root package name */
    public int f13451d1 = 0;

    /* renamed from: e1  reason: collision with root package name */
    public int f13452e1 = 0;

    /* renamed from: f1  reason: collision with root package name */
    private int f13453f1 = 257;

    /* renamed from: g1  reason: collision with root package name */
    public boolean f13454g1 = false;

    /* renamed from: h1  reason: collision with root package name */
    private boolean f13455h1 = false;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f13456i1 = false;

    /* renamed from: j1  reason: collision with root package name */
    int f13457j1 = 0;

    /* renamed from: k1  reason: collision with root package name */
    private WeakReference<d> f13458k1 = null;

    /* renamed from: l1  reason: collision with root package name */
    private WeakReference<d> f13459l1 = null;

    /* renamed from: m1  reason: collision with root package name */
    private WeakReference<d> f13460m1 = null;

    /* renamed from: n1  reason: collision with root package name */
    private WeakReference<d> f13461n1 = null;

    /* renamed from: o1  reason: collision with root package name */
    HashSet<e> f13462o1 = new HashSet<>();

    /* renamed from: p1  reason: collision with root package name */
    public b.a f13463p1 = new b.a();

    private void A1(d dVar, i iVar) {
        this.R0.h(iVar, this.R0.q(dVar), 0, 5);
    }

    private void B1(d dVar, i iVar) {
        this.R0.h(this.R0.q(dVar), iVar, 0, 5);
    }

    private void C1(e eVar) {
        int i10 = this.X0 + 1;
        c[] cVarArr = this.Y0;
        if (i10 >= cVarArr.length) {
            this.Y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Y0[this.X0] = new c(eVar, 1, Q1());
        this.X0++;
    }

    public static boolean T1(int i10, e eVar, b.C0191b bVar, b.a aVar, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int i13;
        if (bVar == null) {
            return false;
        }
        if (eVar.V() == 8 || (eVar instanceof h) || (eVar instanceof a)) {
            aVar.f13786e = 0;
            aVar.f13787f = 0;
            return false;
        }
        aVar.f13782a = eVar.A();
        aVar.f13783b = eVar.T();
        aVar.f13784c = eVar.W();
        aVar.f13785d = eVar.x();
        aVar.f13790i = false;
        aVar.f13791j = i11;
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
        if (z10 && eVar.a0(0) && eVar.f13438w == 0 && !z12) {
            aVar.f13782a = e.b.WRAP_CONTENT;
            if (z11 && eVar.f13440x == 0) {
                aVar.f13782a = e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && eVar.a0(1) && eVar.f13440x == 0 && !z13) {
            aVar.f13783b = e.b.WRAP_CONTENT;
            if (z10 && eVar.f13438w == 0) {
                aVar.f13783b = e.b.FIXED;
            }
            z11 = false;
        }
        if (eVar.n0()) {
            aVar.f13782a = e.b.FIXED;
            z10 = false;
        }
        if (eVar.o0()) {
            aVar.f13783b = e.b.FIXED;
            z11 = false;
        }
        if (z12) {
            if (eVar.f13442y[0] == 4) {
                aVar.f13782a = e.b.FIXED;
            } else if (!z11) {
                e.b bVar4 = aVar.f13783b;
                e.b bVar5 = e.b.FIXED;
                if (bVar4 == bVar5) {
                    i13 = aVar.f13785d;
                } else {
                    aVar.f13782a = e.b.WRAP_CONTENT;
                    bVar.b(eVar, aVar);
                    i13 = aVar.f13787f;
                }
                aVar.f13782a = bVar5;
                aVar.f13784c = (int) (eVar.v() * ((float) i13));
            }
        }
        if (z13) {
            if (eVar.f13442y[1] == 4) {
                aVar.f13783b = e.b.FIXED;
            } else if (!z10) {
                e.b bVar6 = aVar.f13782a;
                e.b bVar7 = e.b.FIXED;
                if (bVar6 == bVar7) {
                    i12 = aVar.f13784c;
                } else {
                    aVar.f13783b = e.b.WRAP_CONTENT;
                    bVar.b(eVar, aVar);
                    i12 = aVar.f13786e;
                }
                aVar.f13783b = bVar7;
                if (eVar.w() == -1) {
                    aVar.f13785d = (int) (((float) i12) / eVar.v());
                } else {
                    aVar.f13785d = (int) (eVar.v() * ((float) i12));
                }
            }
        }
        bVar.b(eVar, aVar);
        eVar.k1(aVar.f13786e);
        eVar.L0(aVar.f13787f);
        eVar.K0(aVar.f13789h);
        eVar.A0(aVar.f13788g);
        aVar.f13791j = b.a.f13779k;
        return aVar.f13790i;
    }

    private void V1() {
        this.W0 = 0;
        this.X0 = 0;
    }

    private void x1(e eVar) {
        int i10 = this.W0 + 1;
        c[] cVarArr = this.Z0;
        if (i10 >= cVarArr.length) {
            this.Z0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Z0[this.W0] = new c(eVar, 0, Q1());
        this.W0++;
    }

    /* access modifiers changed from: package-private */
    public void D1(d dVar) {
        WeakReference<d> weakReference = this.f13460m1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f13460m1.get().e()) {
            this.f13460m1 = new WeakReference<>(dVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void E1(d dVar) {
        WeakReference<d> weakReference = this.f13458k1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f13458k1.get().e()) {
            this.f13458k1 = new WeakReference<>(dVar);
        }
    }

    public boolean F1(boolean z10) {
        return this.N0.f(z10);
    }

    public boolean G1(boolean z10) {
        return this.N0.g(z10);
    }

    public boolean H1(boolean z10, int i10) {
        return this.N0.h(z10, i10);
    }

    public void I1(m1.e eVar) {
        this.R0.v(eVar);
    }

    public b.C0191b J1() {
        return this.P0;
    }

    public int K1() {
        return this.f13453f1;
    }

    public d L1() {
        return this.R0;
    }

    public boolean M1() {
        return false;
    }

    public void N1() {
        this.N0.j();
    }

    public void O(StringBuilder sb2) {
        sb2.append(this.f13422o + ":{\n");
        sb2.append("  actualWidth:" + this.f13397b0);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f13399c0);
        sb2.append("\n");
        Iterator<e> it = r1().iterator();
        while (it.hasNext()) {
            it.next().O(sb2);
            sb2.append(",\n");
        }
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
    }

    public void O1() {
        this.N0.k();
    }

    public boolean P1() {
        return this.f13456i1;
    }

    public boolean Q1() {
        return this.Q0;
    }

    public boolean R1() {
        return this.f13455h1;
    }

    public long S1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19 = i17;
        this.S0 = i19;
        int i20 = i18;
        this.T0 = i20;
        return this.M0.d(this, i10, i19, i20, i11, i12, i13, i14, i15, i16);
    }

    public boolean U1(int i10) {
        return (this.f13453f1 & i10) == i10;
    }

    public void W1(b.C0191b bVar) {
        this.P0 = bVar;
        this.N0.n(bVar);
    }

    public void X1(int i10) {
        this.f13453f1 = i10;
        d.f12250r = U1(512);
    }

    public void Y1(int i10) {
        this.O0 = i10;
    }

    public void Z1(boolean z10) {
        this.Q0 = z10;
    }

    public boolean a2(d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean U1 = U1(64);
        q1(dVar, U1);
        int size = this.L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.L0.get(i10);
            eVar.q1(dVar, U1);
            if (eVar.c0()) {
                z10 = true;
            }
        }
        return z10;
    }

    public void b2() {
        this.M0.e(this);
    }

    public void p1(boolean z10, boolean z11) {
        super.p1(z10, z11);
        int size = this.L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.L0.get(i10).p1(z10, z11);
        }
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [boolean] */
    /* JADX WARNING: type inference failed for: r6v3 */
    /* JADX WARNING: type inference failed for: r6v4 */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0310  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0312  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s1() {
        /*
            r18 = this;
            r1 = r18
            r2 = 0
            r1.f13405f0 = r2
            r1.f13407g0 = r2
            r1.f13455h1 = r2
            r1.f13456i1 = r2
            java.util.ArrayList<p1.e> r0 = r1.L0
            int r3 = r0.size()
            int r0 = r18.W()
            int r0 = java.lang.Math.max(r2, r0)
            int r4 = r18.x()
            int r4 = java.lang.Math.max(r2, r4)
            p1.e$b[] r5 = r1.Z
            r6 = 1
            r7 = r5[r6]
            r5 = r5[r2]
            int r8 = r1.O0
            if (r8 != 0) goto L_0x0088
            int r8 = r1.f13453f1
            boolean r8 = p1.k.b(r8, r6)
            if (r8 == 0) goto L_0x0088
            q1.b$b r8 = r18.J1()
            q1.h.h(r1, r8)
            r8 = 0
        L_0x003c:
            if (r8 >= r3) goto L_0x0088
            java.util.ArrayList<p1.e> r9 = r1.L0
            java.lang.Object r9 = r9.get(r8)
            p1.e r9 = (p1.e) r9
            boolean r10 = r9.m0()
            if (r10 == 0) goto L_0x0085
            boolean r10 = r9 instanceof p1.h
            if (r10 != 0) goto L_0x0085
            boolean r10 = r9 instanceof p1.a
            if (r10 != 0) goto L_0x0085
            boolean r10 = r9 instanceof p1.l
            if (r10 != 0) goto L_0x0085
            boolean r10 = r9.l0()
            if (r10 != 0) goto L_0x0085
            p1.e$b r10 = r9.u(r2)
            p1.e$b r11 = r9.u(r6)
            p1.e$b r12 = p1.e.b.MATCH_CONSTRAINT
            if (r10 != r12) goto L_0x0076
            int r10 = r9.f13438w
            if (r10 == r6) goto L_0x0076
            if (r11 != r12) goto L_0x0076
            int r10 = r9.f13440x
            if (r10 == r6) goto L_0x0076
            r10 = 1
            goto L_0x0077
        L_0x0076:
            r10 = 0
        L_0x0077:
            if (r10 != 0) goto L_0x0085
            q1.b$a r10 = new q1.b$a
            r10.<init>()
            q1.b$b r11 = r1.P0
            int r12 = q1.b.a.f13779k
            T1(r2, r9, r11, r10, r12)
        L_0x0085:
            int r8 = r8 + 1
            goto L_0x003c
        L_0x0088:
            r8 = 2
            if (r3 <= r8) goto L_0x00d1
            p1.e$b r9 = p1.e.b.WRAP_CONTENT
            if (r5 == r9) goto L_0x0091
            if (r7 != r9) goto L_0x00d1
        L_0x0091:
            int r10 = r1.f13453f1
            r11 = 1024(0x400, float:1.435E-42)
            boolean r10 = p1.k.b(r10, r11)
            if (r10 == 0) goto L_0x00d1
            q1.b$b r10 = r18.J1()
            boolean r10 = q1.i.c(r1, r10)
            if (r10 == 0) goto L_0x00d1
            if (r5 != r9) goto L_0x00b9
            int r10 = r18.W()
            if (r0 >= r10) goto L_0x00b5
            if (r0 <= 0) goto L_0x00b5
            r1.k1(r0)
            r1.f13455h1 = r6
            goto L_0x00b9
        L_0x00b5:
            int r0 = r18.W()
        L_0x00b9:
            if (r7 != r9) goto L_0x00cd
            int r9 = r18.x()
            if (r4 >= r9) goto L_0x00c9
            if (r4 <= 0) goto L_0x00c9
            r1.L0(r4)
            r1.f13456i1 = r6
            goto L_0x00cd
        L_0x00c9:
            int r4 = r18.x()
        L_0x00cd:
            r9 = r4
            r4 = r0
            r0 = 1
            goto L_0x00d4
        L_0x00d1:
            r9 = r4
            r4 = r0
            r0 = 0
        L_0x00d4:
            r10 = 64
            boolean r11 = r1.U1(r10)
            if (r11 != 0) goto L_0x00e7
            r11 = 128(0x80, float:1.794E-43)
            boolean r11 = r1.U1(r11)
            if (r11 == 0) goto L_0x00e5
            goto L_0x00e7
        L_0x00e5:
            r11 = 0
            goto L_0x00e8
        L_0x00e7:
            r11 = 1
        L_0x00e8:
            m1.d r12 = r1.R0
            r12.f12265h = r2
            r12.f12266i = r2
            int r13 = r1.f13453f1
            if (r13 == 0) goto L_0x00f6
            if (r11 == 0) goto L_0x00f6
            r12.f12266i = r6
        L_0x00f6:
            java.util.ArrayList<p1.e> r11 = r1.L0
            p1.e$b r12 = r18.A()
            p1.e$b r13 = p1.e.b.WRAP_CONTENT
            if (r12 == r13) goto L_0x0109
            p1.e$b r12 = r18.T()
            if (r12 != r13) goto L_0x0107
            goto L_0x0109
        L_0x0107:
            r12 = 0
            goto L_0x010a
        L_0x0109:
            r12 = 1
        L_0x010a:
            r18.V1()
            r13 = 0
        L_0x010e:
            if (r13 >= r3) goto L_0x0124
            java.util.ArrayList<p1.e> r14 = r1.L0
            java.lang.Object r14 = r14.get(r13)
            p1.e r14 = (p1.e) r14
            boolean r15 = r14 instanceof p1.m
            if (r15 == 0) goto L_0x0121
            p1.m r14 = (p1.m) r14
            r14.s1()
        L_0x0121:
            int r13 = r13 + 1
            goto L_0x010e
        L_0x0124:
            boolean r10 = r1.U1(r10)
            r13 = r0
            r0 = 0
            r14 = 1
        L_0x012b:
            if (r14 == 0) goto L_0x0319
            int r15 = r0 + 1
            m1.d r0 = r1.R0     // Catch:{ Exception -> 0x01dc }
            r0.E()     // Catch:{ Exception -> 0x01dc }
            r18.V1()     // Catch:{ Exception -> 0x01dc }
            m1.d r0 = r1.R0     // Catch:{ Exception -> 0x01dc }
            r1.m(r0)     // Catch:{ Exception -> 0x01dc }
            r0 = 0
        L_0x013d:
            if (r0 >= r3) goto L_0x0151
            java.util.ArrayList<p1.e> r6 = r1.L0     // Catch:{ Exception -> 0x01dc }
            java.lang.Object r6 = r6.get(r0)     // Catch:{ Exception -> 0x01dc }
            p1.e r6 = (p1.e) r6     // Catch:{ Exception -> 0x01dc }
            m1.d r2 = r1.R0     // Catch:{ Exception -> 0x01dc }
            r6.m(r2)     // Catch:{ Exception -> 0x01dc }
            int r0 = r0 + 1
            r2 = 0
            r6 = 1
            goto L_0x013d
        L_0x0151:
            m1.d r0 = r1.R0     // Catch:{ Exception -> 0x01dc }
            boolean r14 = r1.w1(r0)     // Catch:{ Exception -> 0x01dc }
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13458k1     // Catch:{ Exception -> 0x01dc }
            r2 = 0
            if (r0 == 0) goto L_0x0177
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            if (r0 == 0) goto L_0x0177
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13458k1     // Catch:{ Exception -> 0x01dc }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            p1.d r0 = (p1.d) r0     // Catch:{ Exception -> 0x01dc }
            m1.d r6 = r1.R0     // Catch:{ Exception -> 0x01dc }
            p1.d r8 = r1.P     // Catch:{ Exception -> 0x01dc }
            m1.i r6 = r6.q(r8)     // Catch:{ Exception -> 0x01dc }
            r1.B1(r0, r6)     // Catch:{ Exception -> 0x01dc }
            r1.f13458k1 = r2     // Catch:{ Exception -> 0x01dc }
        L_0x0177:
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13460m1     // Catch:{ Exception -> 0x01dc }
            if (r0 == 0) goto L_0x0196
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            if (r0 == 0) goto L_0x0196
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13460m1     // Catch:{ Exception -> 0x01dc }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            p1.d r0 = (p1.d) r0     // Catch:{ Exception -> 0x01dc }
            m1.d r6 = r1.R0     // Catch:{ Exception -> 0x01dc }
            p1.d r8 = r1.R     // Catch:{ Exception -> 0x01dc }
            m1.i r6 = r6.q(r8)     // Catch:{ Exception -> 0x01dc }
            r1.A1(r0, r6)     // Catch:{ Exception -> 0x01dc }
            r1.f13460m1 = r2     // Catch:{ Exception -> 0x01dc }
        L_0x0196:
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13459l1     // Catch:{ Exception -> 0x01dc }
            if (r0 == 0) goto L_0x01b5
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            if (r0 == 0) goto L_0x01b5
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13459l1     // Catch:{ Exception -> 0x01dc }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            p1.d r0 = (p1.d) r0     // Catch:{ Exception -> 0x01dc }
            m1.d r6 = r1.R0     // Catch:{ Exception -> 0x01dc }
            p1.d r8 = r1.O     // Catch:{ Exception -> 0x01dc }
            m1.i r6 = r6.q(r8)     // Catch:{ Exception -> 0x01dc }
            r1.B1(r0, r6)     // Catch:{ Exception -> 0x01dc }
            r1.f13459l1 = r2     // Catch:{ Exception -> 0x01dc }
        L_0x01b5:
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13461n1     // Catch:{ Exception -> 0x01dc }
            if (r0 == 0) goto L_0x01d4
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            if (r0 == 0) goto L_0x01d4
            java.lang.ref.WeakReference<p1.d> r0 = r1.f13461n1     // Catch:{ Exception -> 0x01dc }
            java.lang.Object r0 = r0.get()     // Catch:{ Exception -> 0x01dc }
            p1.d r0 = (p1.d) r0     // Catch:{ Exception -> 0x01dc }
            m1.d r6 = r1.R0     // Catch:{ Exception -> 0x01dc }
            p1.d r8 = r1.Q     // Catch:{ Exception -> 0x01dc }
            m1.i r6 = r6.q(r8)     // Catch:{ Exception -> 0x01dc }
            r1.A1(r0, r6)     // Catch:{ Exception -> 0x01dc }
            r1.f13461n1 = r2     // Catch:{ Exception -> 0x01dc }
        L_0x01d4:
            if (r14 == 0) goto L_0x01f6
            m1.d r0 = r1.R0     // Catch:{ Exception -> 0x01dc }
            r0.A()     // Catch:{ Exception -> 0x01dc }
            goto L_0x01f6
        L_0x01dc:
            r0 = move-exception
            r0.printStackTrace()
            java.io.PrintStream r2 = java.lang.System.out
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "EXCEPTION : "
            r6.append(r8)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r2.println(r0)
        L_0x01f6:
            if (r14 == 0) goto L_0x0201
            m1.d r0 = r1.R0
            boolean[] r2 = p1.k.f13508a
            boolean r0 = r1.a2(r0, r2)
            goto L_0x021a
        L_0x0201:
            m1.d r0 = r1.R0
            r1.q1(r0, r10)
            r0 = 0
        L_0x0207:
            if (r0 >= r3) goto L_0x0219
            java.util.ArrayList<p1.e> r2 = r1.L0
            java.lang.Object r2 = r2.get(r0)
            p1.e r2 = (p1.e) r2
            m1.d r6 = r1.R0
            r2.q1(r6, r10)
            int r0 = r0 + 1
            goto L_0x0207
        L_0x0219:
            r0 = 0
        L_0x021a:
            r2 = 8
            if (r12 == 0) goto L_0x028b
            if (r15 >= r2) goto L_0x028b
            boolean[] r6 = p1.k.f13508a
            r8 = 2
            boolean r6 = r6[r8]
            if (r6 == 0) goto L_0x028b
            r6 = 0
            r8 = 0
            r14 = 0
        L_0x022a:
            if (r6 >= r3) goto L_0x0254
            java.util.ArrayList<p1.e> r2 = r1.L0
            java.lang.Object r2 = r2.get(r6)
            p1.e r2 = (p1.e) r2
            r16 = r0
            int r0 = r2.f13405f0
            int r17 = r2.W()
            int r0 = r0 + r17
            int r14 = java.lang.Math.max(r14, r0)
            int r0 = r2.f13407g0
            int r2 = r2.x()
            int r0 = r0 + r2
            int r8 = java.lang.Math.max(r8, r0)
            int r6 = r6 + 1
            r0 = r16
            r2 = 8
            goto L_0x022a
        L_0x0254:
            r16 = r0
            int r0 = r1.f13419m0
            int r0 = java.lang.Math.max(r0, r14)
            int r2 = r1.f13421n0
            int r2 = java.lang.Math.max(r2, r8)
            p1.e$b r6 = p1.e.b.WRAP_CONTENT
            if (r5 != r6) goto L_0x0277
            int r8 = r18.W()
            if (r8 >= r0) goto L_0x0277
            r1.k1(r0)
            p1.e$b[] r0 = r1.Z
            r8 = 0
            r0[r8] = r6
            r13 = 1
            r16 = 1
        L_0x0277:
            if (r7 != r6) goto L_0x028d
            int r0 = r18.x()
            if (r0 >= r2) goto L_0x028d
            r1.L0(r2)
            p1.e$b[] r0 = r1.Z
            r2 = 1
            r0[r2] = r6
            r13 = 1
            r16 = 1
            goto L_0x028d
        L_0x028b:
            r16 = r0
        L_0x028d:
            int r0 = r1.f13419m0
            int r2 = r18.W()
            int r0 = java.lang.Math.max(r0, r2)
            int r2 = r18.W()
            if (r0 <= r2) goto L_0x02aa
            r1.k1(r0)
            p1.e$b[] r0 = r1.Z
            p1.e$b r2 = p1.e.b.FIXED
            r6 = 0
            r0[r6] = r2
            r13 = 1
            r16 = 1
        L_0x02aa:
            int r0 = r1.f13421n0
            int r2 = r18.x()
            int r0 = java.lang.Math.max(r0, r2)
            int r2 = r18.x()
            if (r0 <= r2) goto L_0x02c8
            r1.L0(r0)
            p1.e$b[] r0 = r1.Z
            p1.e$b r2 = p1.e.b.FIXED
            r6 = 1
            r0[r6] = r2
            r2 = 1
            r16 = 1
            goto L_0x02ca
        L_0x02c8:
            r6 = 1
            r2 = r13
        L_0x02ca:
            if (r2 != 0) goto L_0x0309
            p1.e$b[] r0 = r1.Z
            r8 = 0
            r0 = r0[r8]
            p1.e$b r13 = p1.e.b.WRAP_CONTENT
            if (r0 != r13) goto L_0x02eb
            if (r4 <= 0) goto L_0x02eb
            int r0 = r18.W()
            if (r0 <= r4) goto L_0x02eb
            r1.f13455h1 = r6
            p1.e$b[] r0 = r1.Z
            p1.e$b r2 = p1.e.b.FIXED
            r0[r8] = r2
            r1.k1(r4)
            r2 = 1
            r16 = 1
        L_0x02eb:
            p1.e$b[] r0 = r1.Z
            r0 = r0[r6]
            if (r0 != r13) goto L_0x0309
            if (r9 <= 0) goto L_0x0309
            int r0 = r18.x()
            if (r0 <= r9) goto L_0x0309
            r1.f13456i1 = r6
            p1.e$b[] r0 = r1.Z
            p1.e$b r2 = p1.e.b.FIXED
            r0[r6] = r2
            r1.L0(r9)
            r0 = 8
            r2 = 1
            r13 = 1
            goto L_0x030e
        L_0x0309:
            r13 = r2
            r2 = r16
            r0 = 8
        L_0x030e:
            if (r15 <= r0) goto L_0x0312
            r14 = 0
            goto L_0x0313
        L_0x0312:
            r14 = r2
        L_0x0313:
            r0 = r15
            r2 = 0
            r6 = 1
            r8 = 2
            goto L_0x012b
        L_0x0319:
            r1.L0 = r11
            if (r13 == 0) goto L_0x0325
            p1.e$b[] r0 = r1.Z
            r2 = 0
            r0[r2] = r5
            r2 = 1
            r0[r2] = r7
        L_0x0325:
            m1.d r0 = r1.R0
            m1.c r0 = r0.w()
            r1.w0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.f.s1():void");
    }

    public void t0() {
        this.R0.E();
        this.S0 = 0;
        this.U0 = 0;
        this.T0 = 0;
        this.V0 = 0;
        this.f13454g1 = false;
        super.t0();
    }

    /* access modifiers changed from: package-private */
    public void v1(e eVar, int i10) {
        if (i10 == 0) {
            x1(eVar);
        } else if (i10 == 1) {
            C1(eVar);
        }
    }

    public boolean w1(d dVar) {
        int i10;
        boolean U1 = U1(64);
        g(dVar, U1);
        int size = this.L0.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            e eVar = this.L0.get(i11);
            eVar.S0(0, false);
            eVar.S0(1, false);
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                e eVar2 = this.L0.get(i12);
                if (eVar2 instanceof a) {
                    ((a) eVar2).y1();
                }
            }
        }
        this.f13462o1.clear();
        for (int i13 = 0; i13 < size; i13++) {
            e eVar3 = this.L0.get(i13);
            if (eVar3.f()) {
                if (eVar3 instanceof l) {
                    this.f13462o1.add(eVar3);
                } else {
                    eVar3.g(dVar, U1);
                }
            }
        }
        while (this.f13462o1.size() > 0) {
            int size2 = this.f13462o1.size();
            Iterator<e> it = this.f13462o1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                l lVar = (l) it.next();
                if (lVar.v1(this.f13462o1)) {
                    lVar.g(dVar, U1);
                    this.f13462o1.remove(lVar);
                    break;
                }
            }
            if (size2 == this.f13462o1.size()) {
                Iterator<e> it2 = this.f13462o1.iterator();
                while (it2.hasNext()) {
                    it2.next().g(dVar, U1);
                }
                this.f13462o1.clear();
            }
        }
        if (d.f12250r) {
            HashSet hashSet = new HashSet();
            for (int i14 = 0; i14 < size; i14++) {
                e eVar4 = this.L0.get(i14);
                if (!eVar4.f()) {
                    hashSet.add(eVar4);
                }
            }
            if (A() == e.b.WRAP_CONTENT) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            e(this, dVar, hashSet, i10, false);
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                e eVar5 = (e) it3.next();
                k.a(this, dVar, eVar5);
                eVar5.g(dVar, U1);
            }
        } else {
            for (int i15 = 0; i15 < size; i15++) {
                e eVar6 = this.L0.get(i15);
                if (eVar6 instanceof f) {
                    e.b[] bVarArr = eVar6.Z;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar6.P0(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.g1(e.b.FIXED);
                    }
                    eVar6.g(dVar, U1);
                    if (bVar == bVar3) {
                        eVar6.P0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.g1(bVar2);
                    }
                } else {
                    k.a(this, dVar, eVar6);
                    if (!eVar6.f()) {
                        eVar6.g(dVar, U1);
                    }
                }
            }
        }
        if (this.W0 > 0) {
            b.b(this, dVar, (ArrayList<e>) null, 0);
        }
        if (this.X0 > 0) {
            b.b(this, dVar, (ArrayList<e>) null, 1);
        }
        return true;
    }

    public void y1(d dVar) {
        WeakReference<d> weakReference = this.f13461n1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f13461n1.get().e()) {
            this.f13461n1 = new WeakReference<>(dVar);
        }
    }

    public void z1(d dVar) {
        WeakReference<d> weakReference = this.f13459l1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f13459l1.get().e()) {
            this.f13459l1 = new WeakReference<>(dVar);
        }
    }
}
