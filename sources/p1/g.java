package p1;

import java.util.ArrayList;
import m1.d;
import p1.e;

public class g extends l {
    /* access modifiers changed from: private */

    /* renamed from: a1  reason: collision with root package name */
    public int f13464a1 = -1;
    /* access modifiers changed from: private */

    /* renamed from: b1  reason: collision with root package name */
    public int f13465b1 = -1;
    /* access modifiers changed from: private */

    /* renamed from: c1  reason: collision with root package name */
    public int f13466c1 = -1;
    /* access modifiers changed from: private */

    /* renamed from: d1  reason: collision with root package name */
    public int f13467d1 = -1;
    /* access modifiers changed from: private */

    /* renamed from: e1  reason: collision with root package name */
    public int f13468e1 = -1;
    /* access modifiers changed from: private */

    /* renamed from: f1  reason: collision with root package name */
    public int f13469f1 = -1;
    /* access modifiers changed from: private */

    /* renamed from: g1  reason: collision with root package name */
    public float f13470g1 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: h1  reason: collision with root package name */
    public float f13471h1 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public float f13472i1 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: j1  reason: collision with root package name */
    public float f13473j1 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: k1  reason: collision with root package name */
    public float f13474k1 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: l1  reason: collision with root package name */
    public float f13475l1 = 0.5f;
    /* access modifiers changed from: private */

    /* renamed from: m1  reason: collision with root package name */
    public int f13476m1 = 0;
    /* access modifiers changed from: private */

    /* renamed from: n1  reason: collision with root package name */
    public int f13477n1 = 0;
    /* access modifiers changed from: private */

    /* renamed from: o1  reason: collision with root package name */
    public int f13478o1 = 2;
    /* access modifiers changed from: private */

    /* renamed from: p1  reason: collision with root package name */
    public int f13479p1 = 2;

    /* renamed from: q1  reason: collision with root package name */
    private int f13480q1 = 0;

    /* renamed from: r1  reason: collision with root package name */
    private int f13481r1 = -1;

    /* renamed from: s1  reason: collision with root package name */
    private int f13482s1 = 0;

    /* renamed from: t1  reason: collision with root package name */
    private ArrayList<a> f13483t1 = new ArrayList<>();

    /* renamed from: u1  reason: collision with root package name */
    private e[] f13484u1 = null;

    /* renamed from: v1  reason: collision with root package name */
    private e[] f13485v1 = null;

    /* renamed from: w1  reason: collision with root package name */
    private int[] f13486w1 = null;
    /* access modifiers changed from: private */

    /* renamed from: x1  reason: collision with root package name */
    public e[] f13487x1;
    /* access modifiers changed from: private */

    /* renamed from: y1  reason: collision with root package name */
    public int f13488y1 = 0;

    private class a {

        /* renamed from: a  reason: collision with root package name */
        private int f13489a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public e f13490b = null;

        /* renamed from: c  reason: collision with root package name */
        int f13491c = 0;

        /* renamed from: d  reason: collision with root package name */
        private d f13492d;

        /* renamed from: e  reason: collision with root package name */
        private d f13493e;

        /* renamed from: f  reason: collision with root package name */
        private d f13494f;

        /* renamed from: g  reason: collision with root package name */
        private d f13495g;

        /* renamed from: h  reason: collision with root package name */
        private int f13496h = 0;

        /* renamed from: i  reason: collision with root package name */
        private int f13497i = 0;

        /* renamed from: j  reason: collision with root package name */
        private int f13498j = 0;

        /* renamed from: k  reason: collision with root package name */
        private int f13499k = 0;

        /* renamed from: l  reason: collision with root package name */
        private int f13500l = 0;

        /* renamed from: m  reason: collision with root package name */
        private int f13501m = 0;

        /* renamed from: n  reason: collision with root package name */
        private int f13502n = 0;

        /* renamed from: o  reason: collision with root package name */
        private int f13503o = 0;

        /* renamed from: p  reason: collision with root package name */
        private int f13504p = 0;

        /* renamed from: q  reason: collision with root package name */
        private int f13505q = 0;

        public a(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11) {
            this.f13489a = i10;
            this.f13492d = dVar;
            this.f13493e = dVar2;
            this.f13494f = dVar3;
            this.f13495g = dVar4;
            this.f13496h = g.this.z1();
            this.f13497i = g.this.B1();
            this.f13498j = g.this.A1();
            this.f13499k = g.this.y1();
            this.f13505q = i11;
        }

        private void h() {
            this.f13500l = 0;
            this.f13501m = 0;
            this.f13490b = null;
            this.f13491c = 0;
            int i10 = this.f13503o;
            int i11 = 0;
            while (i11 < i10 && this.f13502n + i11 < g.this.f13488y1) {
                e eVar = g.this.f13487x1[this.f13502n + i11];
                if (this.f13489a == 0) {
                    int W = eVar.W();
                    int P1 = g.this.f13476m1;
                    if (eVar.V() == 8) {
                        P1 = 0;
                    }
                    this.f13500l += W + P1;
                    int c22 = g.this.k2(eVar, this.f13505q);
                    if (this.f13490b == null || this.f13491c < c22) {
                        this.f13490b = eVar;
                        this.f13491c = c22;
                        this.f13501m = c22;
                    }
                } else {
                    int b22 = g.this.l2(eVar, this.f13505q);
                    int c23 = g.this.k2(eVar, this.f13505q);
                    int Q1 = g.this.f13477n1;
                    if (eVar.V() == 8) {
                        Q1 = 0;
                    }
                    this.f13501m += c23 + Q1;
                    if (this.f13490b == null || this.f13491c < b22) {
                        this.f13490b = eVar;
                        this.f13491c = b22;
                        this.f13500l = b22;
                    }
                }
                i11++;
            }
        }

        public void b(e eVar) {
            int i10 = 0;
            if (this.f13489a == 0) {
                int b22 = g.this.l2(eVar, this.f13505q);
                if (eVar.A() == e.b.MATCH_CONSTRAINT) {
                    this.f13504p++;
                    b22 = 0;
                }
                int P1 = g.this.f13476m1;
                if (eVar.V() != 8) {
                    i10 = P1;
                }
                this.f13500l += b22 + i10;
                int c22 = g.this.k2(eVar, this.f13505q);
                if (this.f13490b == null || this.f13491c < c22) {
                    this.f13490b = eVar;
                    this.f13491c = c22;
                    this.f13501m = c22;
                }
            } else {
                int b23 = g.this.l2(eVar, this.f13505q);
                int c23 = g.this.k2(eVar, this.f13505q);
                if (eVar.T() == e.b.MATCH_CONSTRAINT) {
                    this.f13504p++;
                    c23 = 0;
                }
                int Q1 = g.this.f13477n1;
                if (eVar.V() != 8) {
                    i10 = Q1;
                }
                this.f13501m += c23 + i10;
                if (this.f13490b == null || this.f13491c < b23) {
                    this.f13490b = eVar;
                    this.f13491c = b23;
                    this.f13500l = b23;
                }
            }
            this.f13503o++;
        }

        public void c() {
            this.f13491c = 0;
            this.f13490b = null;
            this.f13500l = 0;
            this.f13501m = 0;
            this.f13502n = 0;
            this.f13503o = 0;
            this.f13504p = 0;
        }

        /* JADX WARNING: Removed duplicated region for block: B:57:0x00e1  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void d(boolean r17, int r18, boolean r19) {
            /*
                r16 = this;
                r0 = r16
                int r1 = r0.f13503o
                r2 = 0
                r3 = 0
            L_0x0006:
                if (r3 >= r1) goto L_0x0027
                int r4 = r0.f13502n
                int r4 = r4 + r3
                p1.g r5 = p1.g.this
                int r5 = r5.f13488y1
                if (r4 < r5) goto L_0x0014
                goto L_0x0027
            L_0x0014:
                p1.g r4 = p1.g.this
                p1.e[] r4 = r4.f13487x1
                int r5 = r0.f13502n
                int r5 = r5 + r3
                r4 = r4[r5]
                if (r4 == 0) goto L_0x0024
                r4.u0()
            L_0x0024:
                int r3 = r3 + 1
                goto L_0x0006
            L_0x0027:
                if (r1 == 0) goto L_0x0382
                p1.e r3 = r0.f13490b
                if (r3 != 0) goto L_0x002f
                goto L_0x0382
            L_0x002f:
                if (r19 == 0) goto L_0x0035
                if (r18 != 0) goto L_0x0035
                r4 = 1
                goto L_0x0036
            L_0x0035:
                r4 = 0
            L_0x0036:
                r5 = -1
                r6 = 0
                r7 = -1
                r8 = -1
            L_0x003a:
                if (r6 >= r1) goto L_0x0069
                if (r17 == 0) goto L_0x0042
                int r9 = r1 + -1
                int r9 = r9 - r6
                goto L_0x0043
            L_0x0042:
                r9 = r6
            L_0x0043:
                int r10 = r0.f13502n
                int r10 = r10 + r9
                p1.g r11 = p1.g.this
                int r11 = r11.f13488y1
                if (r10 < r11) goto L_0x004f
                goto L_0x0069
            L_0x004f:
                p1.g r10 = p1.g.this
                p1.e[] r10 = r10.f13487x1
                int r11 = r0.f13502n
                int r11 = r11 + r9
                r9 = r10[r11]
                if (r9 == 0) goto L_0x0066
                int r9 = r9.V()
                if (r9 != 0) goto L_0x0066
                if (r7 != r5) goto L_0x0065
                r7 = r6
            L_0x0065:
                r8 = r6
            L_0x0066:
                int r6 = r6 + 1
                goto L_0x003a
            L_0x0069:
                r6 = 0
                int r9 = r0.f13489a
                if (r9 != 0) goto L_0x020c
                p1.e r9 = r0.f13490b
                p1.g r10 = p1.g.this
                int r10 = r10.f13465b1
                r9.e1(r10)
                int r10 = r0.f13497i
                if (r18 <= 0) goto L_0x0084
                p1.g r11 = p1.g.this
                int r11 = r11.f13477n1
                int r10 = r10 + r11
            L_0x0084:
                p1.d r11 = r9.P
                p1.d r12 = r0.f13493e
                r11.a(r12, r10)
                if (r19 == 0) goto L_0x0096
                p1.d r10 = r9.R
                p1.d r11 = r0.f13495g
                int r12 = r0.f13499k
                r10.a(r11, r12)
            L_0x0096:
                if (r18 <= 0) goto L_0x00a3
                p1.d r10 = r0.f13493e
                p1.e r10 = r10.f13387d
                p1.d r10 = r10.R
                p1.d r11 = r9.P
                r10.a(r11, r2)
            L_0x00a3:
                p1.g r10 = p1.g.this
                int r10 = r10.f13479p1
                r11 = 3
                if (r10 != r11) goto L_0x00dd
                boolean r10 = r9.Z()
                if (r10 != 0) goto L_0x00dd
                r10 = 0
            L_0x00b3:
                if (r10 >= r1) goto L_0x00dd
                if (r17 == 0) goto L_0x00bb
                int r12 = r1 + -1
                int r12 = r12 - r10
                goto L_0x00bc
            L_0x00bb:
                r12 = r10
            L_0x00bc:
                int r13 = r0.f13502n
                int r13 = r13 + r12
                p1.g r14 = p1.g.this
                int r14 = r14.f13488y1
                if (r13 < r14) goto L_0x00c8
                goto L_0x00dd
            L_0x00c8:
                p1.g r13 = p1.g.this
                p1.e[] r13 = r13.f13487x1
                int r14 = r0.f13502n
                int r14 = r14 + r12
                r12 = r13[r14]
                boolean r13 = r12.Z()
                if (r13 == 0) goto L_0x00da
                goto L_0x00de
            L_0x00da:
                int r10 = r10 + 1
                goto L_0x00b3
            L_0x00dd:
                r12 = r9
            L_0x00de:
                r10 = 0
            L_0x00df:
                if (r10 >= r1) goto L_0x0382
                if (r17 == 0) goto L_0x00e7
                int r13 = r1 + -1
                int r13 = r13 - r10
                goto L_0x00e8
            L_0x00e7:
                r13 = r10
            L_0x00e8:
                int r14 = r0.f13502n
                int r14 = r14 + r13
                p1.g r15 = p1.g.this
                int r15 = r15.f13488y1
                if (r14 < r15) goto L_0x00f5
                goto L_0x0382
            L_0x00f5:
                p1.g r14 = p1.g.this
                p1.e[] r14 = r14.f13487x1
                int r15 = r0.f13502n
                int r15 = r15 + r13
                r14 = r14[r15]
                if (r14 != 0) goto L_0x0106
                r14 = r6
            L_0x0103:
                r6 = 3
                goto L_0x0206
            L_0x0106:
                if (r10 != 0) goto L_0x0111
                p1.d r15 = r14.O
                p1.d r11 = r0.f13492d
                int r3 = r0.f13496h
                r14.k(r15, r11, r3)
            L_0x0111:
                if (r13 != 0) goto L_0x016f
                p1.g r3 = p1.g.this
                int r3 = r3.f13464a1
                r11 = 1065353216(0x3f800000, float:1.0)
                p1.g r13 = p1.g.this
                float r13 = r13.f13470g1
                if (r17 == 0) goto L_0x0125
                float r13 = r11 - r13
            L_0x0125:
                int r15 = r0.f13502n
                if (r15 != 0) goto L_0x0149
                p1.g r15 = p1.g.this
                int r15 = r15.f13466c1
                if (r15 == r5) goto L_0x0149
                p1.g r3 = p1.g.this
                int r3 = r3.f13466c1
                if (r17 == 0) goto L_0x0141
                p1.g r13 = p1.g.this
                float r13 = r13.f13472i1
            L_0x013f:
                float r11 = r11 - r13
                goto L_0x0147
            L_0x0141:
                p1.g r11 = p1.g.this
                float r11 = r11.f13472i1
            L_0x0147:
                r13 = r11
                goto L_0x0169
            L_0x0149:
                if (r19 == 0) goto L_0x0169
                p1.g r15 = p1.g.this
                int r15 = r15.f13468e1
                if (r15 == r5) goto L_0x0169
                p1.g r3 = p1.g.this
                int r3 = r3.f13468e1
                if (r17 == 0) goto L_0x0162
                p1.g r13 = p1.g.this
                float r13 = r13.f13474k1
                goto L_0x013f
            L_0x0162:
                p1.g r11 = p1.g.this
                float r11 = r11.f13474k1
                goto L_0x0147
            L_0x0169:
                r14.N0(r3)
                r14.M0(r13)
            L_0x016f:
                int r3 = r1 + -1
                if (r10 != r3) goto L_0x017c
                p1.d r3 = r14.Q
                p1.d r11 = r0.f13494f
                int r13 = r0.f13498j
                r14.k(r3, r11, r13)
            L_0x017c:
                if (r6 == 0) goto L_0x01a7
                p1.d r3 = r14.O
                p1.d r11 = r6.Q
                p1.g r13 = p1.g.this
                int r13 = r13.f13476m1
                r3.a(r11, r13)
                if (r10 != r7) goto L_0x0194
                p1.d r3 = r14.O
                int r11 = r0.f13496h
                r3.u(r11)
            L_0x0194:
                p1.d r3 = r6.Q
                p1.d r11 = r14.O
                r3.a(r11, r2)
                r3 = 1
                int r11 = r8 + 1
                if (r10 != r11) goto L_0x01a7
                p1.d r3 = r6.Q
                int r6 = r0.f13498j
                r3.u(r6)
            L_0x01a7:
                if (r14 == r9) goto L_0x0103
                p1.g r3 = p1.g.this
                int r3 = r3.f13479p1
                r6 = 3
                if (r3 != r6) goto L_0x01c8
                boolean r3 = r12.Z()
                if (r3 == 0) goto L_0x01c8
                if (r14 == r12) goto L_0x01c8
                boolean r3 = r14.Z()
                if (r3 == 0) goto L_0x01c8
                p1.d r3 = r14.S
                p1.d r11 = r12.S
                r3.a(r11, r2)
                goto L_0x0206
            L_0x01c8:
                p1.g r3 = p1.g.this
                int r3 = r3.f13479p1
                if (r3 == 0) goto L_0x01ff
                r11 = 1
                if (r3 == r11) goto L_0x01f7
                if (r4 == 0) goto L_0x01e8
                p1.d r3 = r14.P
                p1.d r11 = r0.f13493e
                int r13 = r0.f13497i
                r3.a(r11, r13)
                p1.d r3 = r14.R
                p1.d r11 = r0.f13495g
                int r13 = r0.f13499k
                r3.a(r11, r13)
                goto L_0x0206
            L_0x01e8:
                p1.d r3 = r14.P
                p1.d r11 = r9.P
                r3.a(r11, r2)
                p1.d r3 = r14.R
                p1.d r11 = r9.R
                r3.a(r11, r2)
                goto L_0x0206
            L_0x01f7:
                p1.d r3 = r14.R
                p1.d r11 = r9.R
                r3.a(r11, r2)
                goto L_0x0206
            L_0x01ff:
                p1.d r3 = r14.P
                p1.d r11 = r9.P
                r3.a(r11, r2)
            L_0x0206:
                int r10 = r10 + 1
                r6 = r14
                r11 = 3
                goto L_0x00df
            L_0x020c:
                p1.e r3 = r0.f13490b
                p1.g r9 = p1.g.this
                int r9 = r9.f13464a1
                r3.N0(r9)
                int r9 = r0.f13496h
                if (r18 <= 0) goto L_0x0222
                p1.g r10 = p1.g.this
                int r10 = r10.f13476m1
                int r9 = r9 + r10
            L_0x0222:
                if (r17 == 0) goto L_0x0244
                p1.d r10 = r3.Q
                p1.d r11 = r0.f13494f
                r10.a(r11, r9)
                if (r19 == 0) goto L_0x0236
                p1.d r9 = r3.O
                p1.d r10 = r0.f13492d
                int r11 = r0.f13498j
                r9.a(r10, r11)
            L_0x0236:
                if (r18 <= 0) goto L_0x0263
                p1.d r9 = r0.f13494f
                p1.e r9 = r9.f13387d
                p1.d r9 = r9.O
                p1.d r10 = r3.Q
                r9.a(r10, r2)
                goto L_0x0263
            L_0x0244:
                p1.d r10 = r3.O
                p1.d r11 = r0.f13492d
                r10.a(r11, r9)
                if (r19 == 0) goto L_0x0256
                p1.d r9 = r3.Q
                p1.d r10 = r0.f13494f
                int r11 = r0.f13498j
                r9.a(r10, r11)
            L_0x0256:
                if (r18 <= 0) goto L_0x0263
                p1.d r9 = r0.f13492d
                p1.e r9 = r9.f13387d
                p1.d r9 = r9.Q
                p1.d r10 = r3.O
                r9.a(r10, r2)
            L_0x0263:
                r9 = 0
            L_0x0264:
                if (r9 >= r1) goto L_0x0382
                int r10 = r0.f13502n
                int r10 = r10 + r9
                p1.g r11 = p1.g.this
                int r11 = r11.f13488y1
                if (r10 < r11) goto L_0x0273
                goto L_0x0382
            L_0x0273:
                p1.g r10 = p1.g.this
                p1.e[] r10 = r10.f13487x1
                int r11 = r0.f13502n
                int r11 = r11 + r9
                r10 = r10[r11]
                if (r10 != 0) goto L_0x0283
                r12 = 1
                goto L_0x037e
            L_0x0283:
                if (r9 != 0) goto L_0x02cf
                p1.d r11 = r10.P
                p1.d r12 = r0.f13493e
                int r13 = r0.f13497i
                r10.k(r11, r12, r13)
                p1.g r11 = p1.g.this
                int r11 = r11.f13465b1
                p1.g r12 = p1.g.this
                float r12 = r12.f13471h1
                int r13 = r0.f13502n
                if (r13 != 0) goto L_0x02b3
                p1.g r13 = p1.g.this
                int r13 = r13.f13467d1
                if (r13 == r5) goto L_0x02b3
                p1.g r11 = p1.g.this
                int r11 = r11.f13467d1
                p1.g r12 = p1.g.this
                float r12 = r12.f13473j1
                goto L_0x02c9
            L_0x02b3:
                if (r19 == 0) goto L_0x02c9
                p1.g r13 = p1.g.this
                int r13 = r13.f13469f1
                if (r13 == r5) goto L_0x02c9
                p1.g r11 = p1.g.this
                int r11 = r11.f13469f1
                p1.g r12 = p1.g.this
                float r12 = r12.f13475l1
            L_0x02c9:
                r10.e1(r11)
                r10.d1(r12)
            L_0x02cf:
                int r11 = r1 + -1
                if (r9 != r11) goto L_0x02dc
                p1.d r11 = r10.R
                p1.d r12 = r0.f13495g
                int r13 = r0.f13499k
                r10.k(r11, r12, r13)
            L_0x02dc:
                if (r6 == 0) goto L_0x0307
                p1.d r11 = r10.P
                p1.d r12 = r6.R
                p1.g r13 = p1.g.this
                int r13 = r13.f13477n1
                r11.a(r12, r13)
                if (r9 != r7) goto L_0x02f4
                p1.d r11 = r10.P
                int r12 = r0.f13497i
                r11.u(r12)
            L_0x02f4:
                p1.d r11 = r6.R
                p1.d r12 = r10.P
                r11.a(r12, r2)
                r11 = 1
                int r12 = r8 + 1
                if (r9 != r12) goto L_0x0307
                p1.d r6 = r6.R
                int r11 = r0.f13499k
                r6.u(r11)
            L_0x0307:
                if (r10 == r3) goto L_0x037c
                r6 = 2
                if (r17 == 0) goto L_0x0339
                p1.g r11 = p1.g.this
                int r11 = r11.f13478o1
                if (r11 == 0) goto L_0x0331
                r12 = 1
                if (r11 == r12) goto L_0x0329
                if (r11 == r6) goto L_0x031a
                goto L_0x037c
            L_0x031a:
                p1.d r6 = r10.O
                p1.d r11 = r3.O
                r6.a(r11, r2)
                p1.d r6 = r10.Q
                p1.d r11 = r3.Q
                r6.a(r11, r2)
                goto L_0x037c
            L_0x0329:
                p1.d r6 = r10.O
                p1.d r11 = r3.O
                r6.a(r11, r2)
                goto L_0x037c
            L_0x0331:
                p1.d r6 = r10.Q
                p1.d r11 = r3.Q
                r6.a(r11, r2)
                goto L_0x037c
            L_0x0339:
                p1.g r11 = p1.g.this
                int r11 = r11.f13478o1
                if (r11 == 0) goto L_0x0373
                r12 = 1
                if (r11 == r12) goto L_0x036b
                if (r11 == r6) goto L_0x0347
                goto L_0x037d
            L_0x0347:
                if (r4 == 0) goto L_0x035c
                p1.d r6 = r10.O
                p1.d r11 = r0.f13492d
                int r13 = r0.f13496h
                r6.a(r11, r13)
                p1.d r6 = r10.Q
                p1.d r11 = r0.f13494f
                int r13 = r0.f13498j
                r6.a(r11, r13)
                goto L_0x037d
            L_0x035c:
                p1.d r6 = r10.O
                p1.d r11 = r3.O
                r6.a(r11, r2)
                p1.d r6 = r10.Q
                p1.d r11 = r3.Q
                r6.a(r11, r2)
                goto L_0x037d
            L_0x036b:
                p1.d r6 = r10.Q
                p1.d r11 = r3.Q
                r6.a(r11, r2)
                goto L_0x037d
            L_0x0373:
                r12 = 1
                p1.d r6 = r10.O
                p1.d r11 = r3.O
                r6.a(r11, r2)
                goto L_0x037d
            L_0x037c:
                r12 = 1
            L_0x037d:
                r6 = r10
            L_0x037e:
                int r9 = r9 + 1
                goto L_0x0264
            L_0x0382:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p1.g.a.d(boolean, int, boolean):void");
        }

        public int e() {
            if (this.f13489a == 1) {
                return this.f13501m - g.this.f13477n1;
            }
            return this.f13501m;
        }

        public int f() {
            if (this.f13489a == 0) {
                return this.f13500l - g.this.f13476m1;
            }
            return this.f13500l;
        }

        public void g(int i10) {
            int i11 = this.f13504p;
            if (i11 != 0) {
                int i12 = this.f13503o;
                int i13 = i10 / i11;
                int i14 = 0;
                while (i14 < i12 && this.f13502n + i14 < g.this.f13488y1) {
                    e eVar = g.this.f13487x1[this.f13502n + i14];
                    if (this.f13489a == 0) {
                        if (eVar != null && eVar.A() == e.b.MATCH_CONSTRAINT && eVar.f13438w == 0) {
                            g.this.D1(eVar, e.b.FIXED, i13, eVar.T(), eVar.x());
                        }
                    } else if (eVar != null && eVar.T() == e.b.MATCH_CONSTRAINT && eVar.f13440x == 0) {
                        g.this.D1(eVar, eVar.A(), eVar.W(), e.b.FIXED, i13);
                    }
                    i14++;
                }
                h();
            }
        }

        public void i(int i10) {
            this.f13502n = i10;
        }

        public void j(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11, int i12, int i13, int i14, int i15) {
            this.f13489a = i10;
            this.f13492d = dVar;
            this.f13493e = dVar2;
            this.f13494f = dVar3;
            this.f13495g = dVar4;
            this.f13496h = i11;
            this.f13497i = i12;
            this.f13498j = i13;
            this.f13499k = i14;
            this.f13505q = i15;
        }
    }

    private void j2(boolean z10) {
        e eVar;
        float f10;
        int i10;
        if (this.f13486w1 != null && this.f13485v1 != null && this.f13484u1 != null) {
            for (int i11 = 0; i11 < this.f13488y1; i11++) {
                this.f13487x1[i11].u0();
            }
            int[] iArr = this.f13486w1;
            int i12 = iArr[0];
            int i13 = iArr[1];
            e eVar2 = null;
            float f11 = this.f13470g1;
            int i14 = 0;
            while (i14 < i12) {
                if (z10) {
                    i10 = (i12 - i14) - 1;
                    f10 = 1.0f - this.f13470g1;
                } else {
                    f10 = f11;
                    i10 = i14;
                }
                e eVar3 = this.f13485v1[i10];
                if (!(eVar3 == null || eVar3.V() == 8)) {
                    if (i14 == 0) {
                        eVar3.k(eVar3.O, this.O, z1());
                        eVar3.N0(this.f13464a1);
                        eVar3.M0(f10);
                    }
                    if (i14 == i12 - 1) {
                        eVar3.k(eVar3.Q, this.Q, A1());
                    }
                    if (i14 > 0 && eVar2 != null) {
                        eVar3.k(eVar3.O, eVar2.Q, this.f13476m1);
                        eVar2.k(eVar2.Q, eVar3.O, 0);
                    }
                    eVar2 = eVar3;
                }
                i14++;
                f11 = f10;
            }
            for (int i15 = 0; i15 < i13; i15++) {
                e eVar4 = this.f13484u1[i15];
                if (!(eVar4 == null || eVar4.V() == 8)) {
                    if (i15 == 0) {
                        eVar4.k(eVar4.P, this.P, B1());
                        eVar4.e1(this.f13465b1);
                        eVar4.d1(this.f13471h1);
                    }
                    if (i15 == i13 - 1) {
                        eVar4.k(eVar4.R, this.R, y1());
                    }
                    if (i15 > 0 && eVar2 != null) {
                        eVar4.k(eVar4.P, eVar2.R, this.f13477n1);
                        eVar2.k(eVar2.R, eVar4.P, 0);
                    }
                    eVar2 = eVar4;
                }
            }
            for (int i16 = 0; i16 < i12; i16++) {
                for (int i17 = 0; i17 < i13; i17++) {
                    int i18 = (i17 * i12) + i16;
                    if (this.f13482s1 == 1) {
                        i18 = (i16 * i13) + i17;
                    }
                    e[] eVarArr = this.f13487x1;
                    if (!(i18 >= eVarArr.length || (eVar = eVarArr[i18]) == null || eVar.V() == 8)) {
                        e eVar5 = this.f13485v1[i16];
                        e eVar6 = this.f13484u1[i17];
                        if (eVar != eVar5) {
                            eVar.k(eVar.O, eVar5.O, 0);
                            eVar.k(eVar.Q, eVar5.Q, 0);
                        }
                        if (eVar != eVar6) {
                            eVar.k(eVar.P, eVar6.P, 0);
                            eVar.k(eVar.R, eVar6.R, 0);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final int k2(e eVar, int i10) {
        if (eVar == null) {
            return 0;
        }
        if (eVar.T() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f13440x;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.E * ((float) i10));
                if (i12 != eVar.x()) {
                    eVar.Y0(true);
                    D1(eVar, eVar.A(), eVar.W(), e.b.FIXED, i12);
                }
                return i12;
            } else if (i11 == 1) {
                return eVar.x();
            } else {
                if (i11 == 3) {
                    return (int) ((((float) eVar.W()) * eVar.f13401d0) + 0.5f);
                }
            }
        }
        return eVar.x();
    }

    /* access modifiers changed from: private */
    public final int l2(e eVar, int i10) {
        if (eVar == null) {
            return 0;
        }
        if (eVar.A() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f13438w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.B * ((float) i10));
                if (i12 != eVar.W()) {
                    eVar.Y0(true);
                    D1(eVar, e.b.FIXED, i12, eVar.T(), eVar.x());
                }
                return i12;
            } else if (i11 == 1) {
                return eVar.W();
            } else {
                if (i11 == 3) {
                    return (int) ((((float) eVar.x()) * eVar.f13401d0) + 0.5f);
                }
            }
        }
        return eVar.W();
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x011d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x005e  */
    private void m2(p1.e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            r10 = this;
            r0 = 0
            if (r13 != 0) goto L_0x0026
            int r1 = r10.f13481r1
            if (r1 > 0) goto L_0x0023
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x000a:
            if (r2 >= r12) goto L_0x0023
            if (r2 <= 0) goto L_0x0011
            int r4 = r10.f13476m1
            int r3 = r3 + r4
        L_0x0011:
            r4 = r11[r2]
            if (r4 != 0) goto L_0x0016
            goto L_0x0020
        L_0x0016:
            int r4 = r10.l2(r4, r14)
            int r3 = r3 + r4
            if (r3 <= r14) goto L_0x001e
            goto L_0x0023
        L_0x001e:
            int r1 = r1 + 1
        L_0x0020:
            int r2 = r2 + 1
            goto L_0x000a
        L_0x0023:
            r2 = r1
            r1 = 0
            goto L_0x0047
        L_0x0026:
            int r1 = r10.f13481r1
            if (r1 > 0) goto L_0x0046
            r1 = 0
            r2 = 0
            r3 = 0
        L_0x002d:
            if (r2 >= r12) goto L_0x0046
            if (r2 <= 0) goto L_0x0034
            int r4 = r10.f13477n1
            int r3 = r3 + r4
        L_0x0034:
            r4 = r11[r2]
            if (r4 != 0) goto L_0x0039
            goto L_0x0043
        L_0x0039:
            int r4 = r10.k2(r4, r14)
            int r3 = r3 + r4
            if (r3 <= r14) goto L_0x0041
            goto L_0x0046
        L_0x0041:
            int r1 = r1 + 1
        L_0x0043:
            int r2 = r2 + 1
            goto L_0x002d
        L_0x0046:
            r2 = 0
        L_0x0047:
            int[] r3 = r10.f13486w1
            if (r3 != 0) goto L_0x0050
            r3 = 2
            int[] r3 = new int[r3]
            r10.f13486w1 = r3
        L_0x0050:
            r3 = 1
            if (r1 != 0) goto L_0x0055
            if (r13 == r3) goto L_0x0059
        L_0x0055:
            if (r2 != 0) goto L_0x005b
            if (r13 != 0) goto L_0x005b
        L_0x0059:
            r4 = 1
            goto L_0x005c
        L_0x005b:
            r4 = 0
        L_0x005c:
            if (r4 != 0) goto L_0x011d
            if (r13 != 0) goto L_0x006a
            float r1 = (float) r12
            float r5 = (float) r2
            float r1 = r1 / r5
            double r5 = (double) r1
            double r5 = java.lang.Math.ceil(r5)
            int r1 = (int) r5
            goto L_0x0073
        L_0x006a:
            float r2 = (float) r12
            float r5 = (float) r1
            float r2 = r2 / r5
            double r5 = (double) r2
            double r5 = java.lang.Math.ceil(r5)
            int r2 = (int) r5
        L_0x0073:
            p1.e[] r5 = r10.f13485v1
            r6 = 0
            if (r5 == 0) goto L_0x0080
            int r7 = r5.length
            if (r7 >= r2) goto L_0x007c
            goto L_0x0080
        L_0x007c:
            java.util.Arrays.fill(r5, r6)
            goto L_0x0084
        L_0x0080:
            p1.e[] r5 = new p1.e[r2]
            r10.f13485v1 = r5
        L_0x0084:
            p1.e[] r5 = r10.f13484u1
            if (r5 == 0) goto L_0x0090
            int r7 = r5.length
            if (r7 >= r1) goto L_0x008c
            goto L_0x0090
        L_0x008c:
            java.util.Arrays.fill(r5, r6)
            goto L_0x0094
        L_0x0090:
            p1.e[] r5 = new p1.e[r1]
            r10.f13484u1 = r5
        L_0x0094:
            r5 = 0
        L_0x0095:
            if (r5 >= r2) goto L_0x00d9
            r6 = 0
        L_0x0098:
            if (r6 >= r1) goto L_0x00d6
            int r7 = r6 * r2
            int r7 = r7 + r5
            if (r13 != r3) goto L_0x00a2
            int r7 = r5 * r1
            int r7 = r7 + r6
        L_0x00a2:
            int r8 = r11.length
            if (r7 < r8) goto L_0x00a6
            goto L_0x00d3
        L_0x00a6:
            r7 = r11[r7]
            if (r7 != 0) goto L_0x00ab
            goto L_0x00d3
        L_0x00ab:
            int r8 = r10.l2(r7, r14)
            p1.e[] r9 = r10.f13485v1
            r9 = r9[r5]
            if (r9 == 0) goto L_0x00bb
            int r9 = r9.W()
            if (r9 >= r8) goto L_0x00bf
        L_0x00bb:
            p1.e[] r8 = r10.f13485v1
            r8[r5] = r7
        L_0x00bf:
            int r8 = r10.k2(r7, r14)
            p1.e[] r9 = r10.f13484u1
            r9 = r9[r6]
            if (r9 == 0) goto L_0x00cf
            int r9 = r9.x()
            if (r9 >= r8) goto L_0x00d3
        L_0x00cf:
            p1.e[] r8 = r10.f13484u1
            r8[r6] = r7
        L_0x00d3:
            int r6 = r6 + 1
            goto L_0x0098
        L_0x00d6:
            int r5 = r5 + 1
            goto L_0x0095
        L_0x00d9:
            r5 = 0
            r6 = 0
        L_0x00db:
            if (r5 >= r2) goto L_0x00f0
            p1.e[] r7 = r10.f13485v1
            r7 = r7[r5]
            if (r7 == 0) goto L_0x00ed
            if (r5 <= 0) goto L_0x00e8
            int r8 = r10.f13476m1
            int r6 = r6 + r8
        L_0x00e8:
            int r7 = r10.l2(r7, r14)
            int r6 = r6 + r7
        L_0x00ed:
            int r5 = r5 + 1
            goto L_0x00db
        L_0x00f0:
            r5 = 0
            r7 = 0
        L_0x00f2:
            if (r5 >= r1) goto L_0x0107
            p1.e[] r8 = r10.f13484u1
            r8 = r8[r5]
            if (r8 == 0) goto L_0x0104
            if (r5 <= 0) goto L_0x00ff
            int r9 = r10.f13477n1
            int r7 = r7 + r9
        L_0x00ff:
            int r8 = r10.k2(r8, r14)
            int r7 = r7 + r8
        L_0x0104:
            int r5 = r5 + 1
            goto L_0x00f2
        L_0x0107:
            r15[r0] = r6
            r15[r3] = r7
            if (r13 != 0) goto L_0x0115
            if (r6 <= r14) goto L_0x0059
            if (r2 <= r3) goto L_0x0059
            int r2 = r2 + -1
            goto L_0x005c
        L_0x0115:
            if (r7 <= r14) goto L_0x0059
            if (r1 <= r3) goto L_0x0059
            int r1 = r1 + -1
            goto L_0x005c
        L_0x011d:
            int[] r11 = r10.f13486w1
            r11[r0] = r2
            r11[r3] = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.g.m2(p1.e[], int, int, int, int[]):void");
    }

    private void n2(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        d dVar;
        int i14;
        int i15;
        int i16;
        d dVar2;
        int i17;
        int i18;
        int i19 = i10;
        int i20 = i12;
        if (i19 != 0) {
            this.f13483t1.clear();
            a aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
            this.f13483t1.add(aVar);
            if (i11 == 0) {
                i13 = 0;
                int i21 = 0;
                int i22 = 0;
                while (i22 < i19) {
                    e eVar = eVarArr[i22];
                    int l22 = l2(eVar, i20);
                    if (eVar.A() == e.b.MATCH_CONSTRAINT) {
                        i13++;
                    }
                    int i23 = i13;
                    boolean z10 = (i21 == i20 || (this.f13476m1 + i21) + l22 > i20) && aVar.f13490b != null;
                    if (!z10 && i22 > 0 && (i18 = this.f13481r1) > 0 && i22 % i18 == 0) {
                        z10 = true;
                    }
                    if (z10) {
                        aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                        aVar.i(i22);
                        this.f13483t1.add(aVar);
                    } else if (i22 > 0) {
                        i21 += this.f13476m1 + l22;
                        aVar.b(eVar);
                        i22++;
                        i13 = i23;
                    }
                    i21 = l22;
                    aVar.b(eVar);
                    i22++;
                    i13 = i23;
                }
            } else {
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i26 < i19) {
                    e eVar2 = eVarArr[i26];
                    int k22 = k2(eVar2, i20);
                    if (eVar2.T() == e.b.MATCH_CONSTRAINT) {
                        i13++;
                    }
                    int i27 = i13;
                    boolean z11 = (i25 == i20 || (this.f13477n1 + i25) + k22 > i20) && aVar.f13490b != null;
                    if (!z11 && i26 > 0 && (i17 = this.f13481r1) > 0 && i26 % i17 == 0) {
                        z11 = true;
                    }
                    if (z11) {
                        aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                        aVar.i(i26);
                        this.f13483t1.add(aVar);
                    } else if (i26 > 0) {
                        i25 += this.f13477n1 + k22;
                        aVar.b(eVar2);
                        i26++;
                        i24 = i27;
                    }
                    i25 = k22;
                    aVar.b(eVar2);
                    i26++;
                    i24 = i27;
                }
            }
            int size = this.f13483t1.size();
            d dVar3 = this.O;
            d dVar4 = this.P;
            d dVar5 = this.Q;
            d dVar6 = this.R;
            int z12 = z1();
            int B1 = B1();
            int A1 = A1();
            int y12 = y1();
            e.b A = A();
            e.b bVar = e.b.WRAP_CONTENT;
            boolean z13 = A == bVar || T() == bVar;
            if (i13 > 0 && z13) {
                for (int i28 = 0; i28 < size; i28++) {
                    a aVar2 = this.f13483t1.get(i28);
                    if (i11 == 0) {
                        aVar2.g(i20 - aVar2.f());
                    } else {
                        aVar2.g(i20 - aVar2.e());
                    }
                }
            }
            int i29 = B1;
            int i30 = A1;
            int i31 = 0;
            int i32 = 0;
            int i33 = 0;
            int i34 = z12;
            d dVar7 = dVar4;
            d dVar8 = dVar3;
            int i35 = y12;
            while (i33 < size) {
                a aVar3 = this.f13483t1.get(i33);
                if (i11 == 0) {
                    if (i33 < size - 1) {
                        dVar2 = this.f13483t1.get(i33 + 1).f13490b.P;
                        i16 = 0;
                    } else {
                        dVar2 = this.R;
                        i16 = y1();
                    }
                    d dVar9 = aVar3.f13490b.R;
                    d dVar10 = dVar8;
                    d dVar11 = dVar8;
                    int i36 = i31;
                    d dVar12 = dVar7;
                    int i37 = i32;
                    d dVar13 = dVar5;
                    d dVar14 = dVar5;
                    i14 = i33;
                    aVar3.j(i11, dVar10, dVar12, dVar13, dVar2, i34, i29, i30, i16, i12);
                    int max = Math.max(i37, aVar3.f());
                    i31 = i36 + aVar3.e();
                    if (i14 > 0) {
                        i31 += this.f13477n1;
                    }
                    dVar8 = dVar11;
                    i32 = max;
                    dVar7 = dVar9;
                    i29 = 0;
                    dVar = dVar14;
                    int i38 = i16;
                    dVar6 = dVar2;
                    i35 = i38;
                } else {
                    d dVar15 = dVar8;
                    int i39 = i31;
                    int i40 = i32;
                    i14 = i33;
                    if (i14 < size - 1) {
                        dVar = this.f13483t1.get(i14 + 1).f13490b.O;
                        i15 = 0;
                    } else {
                        dVar = this.Q;
                        i15 = A1();
                    }
                    d dVar16 = aVar3.f13490b.Q;
                    aVar3.j(i11, dVar15, dVar7, dVar, dVar6, i34, i29, i15, i35, i12);
                    i32 = i40 + aVar3.f();
                    int max2 = Math.max(i39, aVar3.e());
                    if (i14 > 0) {
                        i32 += this.f13476m1;
                    }
                    i31 = max2;
                    i30 = i15;
                    dVar8 = dVar16;
                    i34 = 0;
                }
                i33 = i14 + 1;
                int i41 = i12;
                dVar5 = dVar;
            }
            iArr[0] = i32;
            iArr[1] = i31;
        }
    }

    private void o2(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        d dVar;
        int i14;
        int i15;
        int i16;
        d dVar2;
        int i17;
        int i18;
        int i19 = i10;
        int i20 = i12;
        if (i19 != 0) {
            this.f13483t1.clear();
            a aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
            this.f13483t1.add(aVar);
            if (i11 == 0) {
                int i21 = 0;
                i13 = 0;
                int i22 = 0;
                int i23 = 0;
                while (i23 < i19) {
                    int i24 = i21 + 1;
                    e eVar = eVarArr[i23];
                    int l22 = l2(eVar, i20);
                    if (eVar.A() == e.b.MATCH_CONSTRAINT) {
                        i13++;
                    }
                    int i25 = i13;
                    boolean z10 = (i22 == i20 || (this.f13476m1 + i22) + l22 > i20) && aVar.f13490b != null;
                    if (!z10 && i23 > 0 && (i18 = this.f13481r1) > 0 && i24 > i18) {
                        z10 = true;
                    }
                    if (z10) {
                        aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                        aVar.i(i23);
                        this.f13483t1.add(aVar);
                        i21 = i24;
                        i22 = l22;
                    } else {
                        i22 = i23 > 0 ? i22 + this.f13476m1 + l22 : l22;
                        i21 = 0;
                    }
                    aVar.b(eVar);
                    i23++;
                    i13 = i25;
                }
            } else {
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                while (i28 < i19) {
                    e eVar2 = eVarArr[i28];
                    int k22 = k2(eVar2, i20);
                    if (eVar2.T() == e.b.MATCH_CONSTRAINT) {
                        i13++;
                    }
                    int i29 = i13;
                    boolean z11 = (i26 == i20 || (this.f13477n1 + i26) + k22 > i20) && aVar.f13490b != null;
                    if (!z11 && i28 > 0 && (i17 = this.f13481r1) > 0 && i17 < 0) {
                        z11 = true;
                    }
                    if (z11) {
                        aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                        aVar.i(i28);
                        this.f13483t1.add(aVar);
                    } else if (i28 > 0) {
                        i26 += this.f13477n1 + k22;
                        aVar.b(eVar2);
                        i28++;
                        i27 = i29;
                    }
                    i26 = k22;
                    aVar.b(eVar2);
                    i28++;
                    i27 = i29;
                }
            }
            int size = this.f13483t1.size();
            d dVar3 = this.O;
            d dVar4 = this.P;
            d dVar5 = this.Q;
            d dVar6 = this.R;
            int z12 = z1();
            int B1 = B1();
            int A1 = A1();
            int y12 = y1();
            e.b A = A();
            e.b bVar = e.b.WRAP_CONTENT;
            boolean z13 = A == bVar || T() == bVar;
            if (i13 > 0 && z13) {
                for (int i30 = 0; i30 < size; i30++) {
                    a aVar2 = this.f13483t1.get(i30);
                    if (i11 == 0) {
                        aVar2.g(i20 - aVar2.f());
                    } else {
                        aVar2.g(i20 - aVar2.e());
                    }
                }
            }
            int i31 = B1;
            int i32 = A1;
            int i33 = 0;
            int i34 = 0;
            int i35 = 0;
            int i36 = z12;
            d dVar7 = dVar4;
            d dVar8 = dVar3;
            int i37 = y12;
            while (i35 < size) {
                a aVar3 = this.f13483t1.get(i35);
                if (i11 == 0) {
                    if (i35 < size - 1) {
                        dVar2 = this.f13483t1.get(i35 + 1).f13490b.P;
                        i16 = 0;
                    } else {
                        dVar2 = this.R;
                        i16 = y1();
                    }
                    d dVar9 = aVar3.f13490b.R;
                    d dVar10 = dVar8;
                    d dVar11 = dVar8;
                    int i38 = i33;
                    d dVar12 = dVar7;
                    int i39 = i34;
                    d dVar13 = dVar5;
                    d dVar14 = dVar5;
                    i14 = i35;
                    aVar3.j(i11, dVar10, dVar12, dVar13, dVar2, i36, i31, i32, i16, i12);
                    int max = Math.max(i39, aVar3.f());
                    i33 = i38 + aVar3.e();
                    if (i14 > 0) {
                        i33 += this.f13477n1;
                    }
                    dVar8 = dVar11;
                    i34 = max;
                    dVar7 = dVar9;
                    i31 = 0;
                    dVar = dVar14;
                    int i40 = i16;
                    dVar6 = dVar2;
                    i37 = i40;
                } else {
                    d dVar15 = dVar8;
                    int i41 = i33;
                    int i42 = i34;
                    i14 = i35;
                    if (i14 < size - 1) {
                        dVar = this.f13483t1.get(i14 + 1).f13490b.O;
                        i15 = 0;
                    } else {
                        dVar = this.Q;
                        i15 = A1();
                    }
                    d dVar16 = aVar3.f13490b.Q;
                    aVar3.j(i11, dVar15, dVar7, dVar, dVar6, i36, i31, i15, i37, i12);
                    i34 = i42 + aVar3.f();
                    int max2 = Math.max(i41, aVar3.e());
                    if (i14 > 0) {
                        i34 += this.f13476m1;
                    }
                    i33 = max2;
                    i32 = i15;
                    dVar8 = dVar16;
                    i36 = 0;
                }
                i35 = i14 + 1;
                int i43 = i12;
                dVar5 = dVar;
            }
            iArr[0] = i34;
            iArr[1] = i33;
        }
    }

    private void p2(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        int i13 = i10;
        if (i13 != 0) {
            if (this.f13483t1.size() == 0) {
                aVar = new a(i11, this.O, this.P, this.Q, this.R, i12);
                this.f13483t1.add(aVar);
            } else {
                a aVar2 = this.f13483t1.get(0);
                aVar2.c();
                aVar = aVar2;
                int i14 = i11;
                aVar.j(i14, this.O, this.P, this.Q, this.R, z1(), B1(), A1(), y1(), i12);
            }
            for (int i15 = 0; i15 < i13; i15++) {
                aVar.b(eVarArr[i15]);
            }
            iArr[0] = aVar.f();
            iArr[1] = aVar.e();
        }
    }

    public void A2(float f10) {
        this.f13475l1 = f10;
    }

    public void B2(int i10) {
        this.f13469f1 = i10;
    }

    /* JADX WARNING: type inference failed for: r11v2 */
    /* JADX WARNING: type inference failed for: r11v10 */
    /* JADX WARNING: type inference failed for: r11v19 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void C1(int r19, int r20, int r21, int r22) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            int r0 = r6.M0
            r11 = 0
            if (r0 <= 0) goto L_0x001c
            boolean r0 = r18.E1()
            if (r0 != 0) goto L_0x001c
            r6.H1(r11, r11)
            r6.G1(r11)
            return
        L_0x001c:
            int r12 = r18.z1()
            int r13 = r18.A1()
            int r14 = r18.B1()
            int r15 = r18.y1()
            r0 = 2
            int[] r5 = new int[r0]
            int r1 = r8 - r12
            int r1 = r1 - r13
            int r2 = r6.f13482s1
            r4 = 1
            if (r2 != r4) goto L_0x003a
            int r1 = r10 - r14
            int r1 = r1 - r15
        L_0x003a:
            r16 = r1
            r1 = -1
            if (r2 != 0) goto L_0x004c
            int r2 = r6.f13464a1
            if (r2 != r1) goto L_0x0045
            r6.f13464a1 = r11
        L_0x0045:
            int r2 = r6.f13465b1
            if (r2 != r1) goto L_0x0058
            r6.f13465b1 = r11
            goto L_0x0058
        L_0x004c:
            int r2 = r6.f13464a1
            if (r2 != r1) goto L_0x0052
            r6.f13464a1 = r11
        L_0x0052:
            int r2 = r6.f13465b1
            if (r2 != r1) goto L_0x0058
            r6.f13465b1 = r11
        L_0x0058:
            p1.e[] r1 = r6.L0
            r2 = 0
            r3 = 0
        L_0x005c:
            int r11 = r6.M0
            r0 = 8
            if (r2 >= r11) goto L_0x0072
            p1.e[] r11 = r6.L0
            r11 = r11[r2]
            int r11 = r11.V()
            if (r11 != r0) goto L_0x006e
            int r3 = r3 + 1
        L_0x006e:
            int r2 = r2 + 1
            r0 = 2
            goto L_0x005c
        L_0x0072:
            if (r3 <= 0) goto L_0x0091
            int r11 = r11 - r3
            p1.e[] r1 = new p1.e[r11]
            r2 = 0
            r3 = 0
        L_0x0079:
            int r11 = r6.M0
            if (r2 >= r11) goto L_0x008f
            p1.e[] r11 = r6.L0
            r11 = r11[r2]
            int r4 = r11.V()
            if (r4 == r0) goto L_0x008b
            r1[r3] = r11
            int r3 = r3 + 1
        L_0x008b:
            int r2 = r2 + 1
            r4 = 1
            goto L_0x0079
        L_0x008f:
            r2 = r3
            goto L_0x0092
        L_0x0091:
            r2 = r11
        L_0x0092:
            r6.f13487x1 = r1
            r6.f13488y1 = r2
            int r0 = r6.f13480q1
            if (r0 == 0) goto L_0x00cf
            r4 = 1
            if (r0 == r4) goto L_0x00c2
            r3 = 2
            if (r0 == r3) goto L_0x00b5
            r3 = 3
            if (r0 == r3) goto L_0x00a8
            r17 = r5
            r0 = 0
            r11 = 1
            goto L_0x00dc
        L_0x00a8:
            int r3 = r6.f13482s1
            r0 = r18
            r11 = 1
            r4 = r16
            r17 = r5
            r0.o2(r1, r2, r3, r4, r5)
            goto L_0x00db
        L_0x00b5:
            r17 = r5
            r11 = 1
            int r3 = r6.f13482s1
            r0 = r18
            r4 = r16
            r0.m2(r1, r2, r3, r4, r5)
            goto L_0x00db
        L_0x00c2:
            r17 = r5
            r11 = 1
            int r3 = r6.f13482s1
            r0 = r18
            r4 = r16
            r0.n2(r1, r2, r3, r4, r5)
            goto L_0x00db
        L_0x00cf:
            r17 = r5
            r11 = 1
            int r3 = r6.f13482s1
            r0 = r18
            r4 = r16
            r0.p2(r1, r2, r3, r4, r5)
        L_0x00db:
            r0 = 0
        L_0x00dc:
            r1 = r17[r0]
            int r1 = r1 + r12
            int r1 = r1 + r13
            r2 = r17[r11]
            int r2 = r2 + r14
            int r2 = r2 + r15
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1073741824(0x40000000, float:2.0)
            if (r7 != r4) goto L_0x00ec
            r1 = r8
            goto L_0x00f7
        L_0x00ec:
            if (r7 != r3) goto L_0x00f3
            int r1 = java.lang.Math.min(r1, r8)
            goto L_0x00f7
        L_0x00f3:
            if (r7 != 0) goto L_0x00f6
            goto L_0x00f7
        L_0x00f6:
            r1 = 0
        L_0x00f7:
            if (r9 != r4) goto L_0x00fb
            r2 = r10
            goto L_0x0106
        L_0x00fb:
            if (r9 != r3) goto L_0x0102
            int r2 = java.lang.Math.min(r2, r10)
            goto L_0x0106
        L_0x0102:
            if (r9 != 0) goto L_0x0105
            goto L_0x0106
        L_0x0105:
            r2 = 0
        L_0x0106:
            r6.H1(r1, r2)
            r6.k1(r1)
            r6.L0(r2)
            int r1 = r6.M0
            if (r1 <= 0) goto L_0x0114
            goto L_0x0115
        L_0x0114:
            r11 = 0
        L_0x0115:
            r6.G1(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.g.C1(int, int, int, int):void");
    }

    public void C2(int i10) {
        this.f13481r1 = i10;
    }

    public void D2(int i10) {
        this.f13482s1 = i10;
    }

    public void E2(int i10) {
        this.f13479p1 = i10;
    }

    public void F2(float f10) {
        this.f13471h1 = f10;
    }

    public void G2(int i10) {
        this.f13477n1 = i10;
    }

    public void H2(int i10) {
        this.f13465b1 = i10;
    }

    public void I2(int i10) {
        this.f13480q1 = i10;
    }

    public void g(d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        super.g(dVar, z10);
        if (K() == null || !((f) K()).Q1()) {
            z11 = false;
        } else {
            z11 = true;
        }
        int i10 = this.f13480q1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f13483t1.size();
                for (int i11 = 0; i11 < size; i11++) {
                    a aVar = this.f13483t1.get(i11);
                    if (i11 == size - 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    aVar.d(z11, i11, z12);
                }
            } else if (i10 == 2) {
                j2(z11);
            } else if (i10 == 3) {
                int size2 = this.f13483t1.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    a aVar2 = this.f13483t1.get(i12);
                    if (i12 == size2 - 1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    aVar2.d(z11, i12, z13);
                }
            }
        } else if (this.f13483t1.size() > 0) {
            this.f13483t1.get(0).d(z11, 0, true);
        }
        G1(false);
    }

    public void q2(float f10) {
        this.f13472i1 = f10;
    }

    public void r2(int i10) {
        this.f13466c1 = i10;
    }

    public void s2(float f10) {
        this.f13473j1 = f10;
    }

    public void t2(int i10) {
        this.f13467d1 = i10;
    }

    public void u2(int i10) {
        this.f13478o1 = i10;
    }

    public void v2(float f10) {
        this.f13470g1 = f10;
    }

    public void w2(int i10) {
        this.f13476m1 = i10;
    }

    public void x2(int i10) {
        this.f13464a1 = i10;
    }

    public void y2(float f10) {
        this.f13474k1 = f10;
    }

    public void z2(int i10) {
        this.f13468e1 = i10;
    }
}
