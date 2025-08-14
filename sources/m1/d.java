package m1;

import java.util.Arrays;
import java.util.HashMap;
import m1.i;
import p1.d;
import p1.e;

public class d {

    /* renamed from: r  reason: collision with root package name */
    public static boolean f12250r = false;

    /* renamed from: s  reason: collision with root package name */
    public static boolean f12251s = true;

    /* renamed from: t  reason: collision with root package name */
    public static boolean f12252t = true;

    /* renamed from: u  reason: collision with root package name */
    public static boolean f12253u = true;

    /* renamed from: v  reason: collision with root package name */
    public static boolean f12254v = false;

    /* renamed from: w  reason: collision with root package name */
    private static int f12255w = 1000;

    /* renamed from: x  reason: collision with root package name */
    public static long f12256x;

    /* renamed from: y  reason: collision with root package name */
    public static long f12257y;

    /* renamed from: a  reason: collision with root package name */
    public boolean f12258a;

    /* renamed from: b  reason: collision with root package name */
    int f12259b;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, i> f12260c;

    /* renamed from: d  reason: collision with root package name */
    private a f12261d;

    /* renamed from: e  reason: collision with root package name */
    private int f12262e;

    /* renamed from: f  reason: collision with root package name */
    private int f12263f;

    /* renamed from: g  reason: collision with root package name */
    b[] f12264g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f12265h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f12266i;

    /* renamed from: j  reason: collision with root package name */
    private boolean[] f12267j;

    /* renamed from: k  reason: collision with root package name */
    int f12268k;

    /* renamed from: l  reason: collision with root package name */
    int f12269l;

    /* renamed from: m  reason: collision with root package name */
    private int f12270m;

    /* renamed from: n  reason: collision with root package name */
    final c f12271n;

    /* renamed from: o  reason: collision with root package name */
    private i[] f12272o;

    /* renamed from: p  reason: collision with root package name */
    private int f12273p;

    /* renamed from: q  reason: collision with root package name */
    private a f12274q;

    interface a {
        i a(d dVar, boolean[] zArr);

        void b(a aVar);

        void c(i iVar);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    class b extends b {
        public b(c cVar) {
            this.f12244e = new j(this, cVar);
        }
    }

    public d() {
        this.f12258a = false;
        this.f12259b = 0;
        this.f12260c = null;
        this.f12262e = 32;
        this.f12263f = 32;
        this.f12264g = null;
        this.f12265h = false;
        this.f12266i = false;
        this.f12267j = new boolean[32];
        this.f12268k = 1;
        this.f12269l = 0;
        this.f12270m = 32;
        this.f12272o = new i[f12255w];
        this.f12273p = 0;
        this.f12264g = new b[32];
        D();
        c cVar = new c();
        this.f12271n = cVar;
        this.f12261d = new h(cVar);
        if (f12254v) {
            this.f12274q = new b(cVar);
        } else {
            this.f12274q = new b(cVar);
        }
    }

    private final int C(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f12268k; i10++) {
            this.f12267j[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 >= this.f12268k * 2) {
                return i11;
            }
            if (aVar.getKey() != null) {
                this.f12267j[aVar.getKey().f12291c] = true;
            }
            i a10 = aVar.a(this, this.f12267j);
            if (a10 != null) {
                boolean[] zArr = this.f12267j;
                int i12 = a10.f12291c;
                if (zArr[i12]) {
                    return i11;
                }
                zArr[i12] = true;
            }
            if (a10 != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f12269l; i14++) {
                    b bVar = this.f12264g[i14];
                    if (bVar.f12240a.f12298j != i.a.UNRESTRICTED && !bVar.f12245f && bVar.t(a10)) {
                        float j10 = bVar.f12244e.j(a10);
                        if (j10 < 0.0f) {
                            float f11 = (-bVar.f12241b) / j10;
                            if (f11 < f10) {
                                i13 = i14;
                                f10 = f11;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    b bVar2 = this.f12264g[i13];
                    bVar2.f12240a.f12292d = -1;
                    bVar2.x(a10);
                    i iVar = bVar2.f12240a;
                    iVar.f12292d = i13;
                    iVar.o(this, bVar2);
                }
            } else {
                z11 = true;
            }
        }
        return i11;
    }

    private void D() {
        int i10 = 0;
        if (f12254v) {
            while (i10 < this.f12269l) {
                b bVar = this.f12264g[i10];
                if (bVar != null) {
                    this.f12271n.f12246a.a(bVar);
                }
                this.f12264g[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f12269l) {
            b bVar2 = this.f12264g[i10];
            if (bVar2 != null) {
                this.f12271n.f12247b.a(bVar2);
            }
            this.f12264g[i10] = null;
            i10++;
        }
    }

    private i a(i.a aVar, String str) {
        i acquire = this.f12271n.f12248c.acquire();
        if (acquire == null) {
            acquire = new i(aVar, str);
            acquire.n(aVar, str);
        } else {
            acquire.l();
            acquire.n(aVar, str);
        }
        int i10 = this.f12273p;
        int i11 = f12255w;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f12255w = i12;
            this.f12272o = (i[]) Arrays.copyOf(this.f12272o, i12);
        }
        i[] iVarArr = this.f12272o;
        int i13 = this.f12273p;
        this.f12273p = i13 + 1;
        iVarArr[i13] = acquire;
        return acquire;
    }

    private final void l(b bVar) {
        int i10;
        if (!f12252t || !bVar.f12245f) {
            b[] bVarArr = this.f12264g;
            int i11 = this.f12269l;
            bVarArr[i11] = bVar;
            i iVar = bVar.f12240a;
            iVar.f12292d = i11;
            this.f12269l = i11 + 1;
            iVar.o(this, bVar);
        } else {
            bVar.f12240a.m(this, bVar.f12241b);
        }
        if (f12252t && this.f12258a) {
            int i12 = 0;
            while (i12 < this.f12269l) {
                if (this.f12264g[i12] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.f12264g[i12];
                if (bVar2 != null && bVar2.f12245f) {
                    bVar2.f12240a.m(this, bVar2.f12241b);
                    if (f12254v) {
                        this.f12271n.f12246a.a(bVar2);
                    } else {
                        this.f12271n.f12247b.a(bVar2);
                    }
                    this.f12264g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f12269l;
                        if (i13 >= i10) {
                            break;
                        }
                        b[] bVarArr2 = this.f12264g;
                        int i15 = i13 - 1;
                        b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        i iVar2 = bVar3.f12240a;
                        if (iVar2.f12292d == i13) {
                            iVar2.f12292d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f12264g[i14] = null;
                    }
                    this.f12269l = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f12258a = false;
        }
    }

    private void n() {
        for (int i10 = 0; i10 < this.f12269l; i10++) {
            b bVar = this.f12264g[i10];
            bVar.f12240a.f12294f = bVar.f12241b;
        }
    }

    public static b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) throws Exception {
        boolean z10;
        int i10 = 0;
        while (true) {
            if (i10 >= this.f12269l) {
                z10 = false;
                break;
            }
            b bVar = this.f12264g[i10];
            if (bVar.f12240a.f12298j != i.a.UNRESTRICTED && bVar.f12241b < 0.0f) {
                z10 = true;
                break;
            }
            i10++;
        }
        if (!z10) {
            return 0;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            float f10 = Float.MAX_VALUE;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            for (int i15 = 0; i15 < this.f12269l; i15++) {
                b bVar2 = this.f12264g[i15];
                if (bVar2.f12240a.f12298j != i.a.UNRESTRICTED && !bVar2.f12245f && bVar2.f12241b < 0.0f) {
                    int i16 = 9;
                    if (f12253u) {
                        int e10 = bVar2.f12244e.e();
                        int i17 = 0;
                        while (i17 < e10) {
                            i a10 = bVar2.f12244e.a(i17);
                            float j10 = bVar2.f12244e.j(a10);
                            if (j10 > 0.0f) {
                                int i18 = 0;
                                while (i18 < i16) {
                                    float f11 = a10.f12296h[i18] / j10;
                                    if ((f11 < f10 && i18 == i14) || i18 > i14) {
                                        i13 = a10.f12291c;
                                        i14 = i18;
                                        i12 = i15;
                                        f10 = f11;
                                    }
                                    i18++;
                                    i16 = 9;
                                }
                            }
                            i17++;
                            i16 = 9;
                        }
                    } else {
                        for (int i19 = 1; i19 < this.f12268k; i19++) {
                            i iVar = this.f12271n.f12249d[i19];
                            float j11 = bVar2.f12244e.j(iVar);
                            if (j11 > 0.0f) {
                                for (int i20 = 0; i20 < 9; i20++) {
                                    float f12 = iVar.f12296h[i20] / j11;
                                    if ((f12 < f10 && i20 == i14) || i20 > i14) {
                                        i13 = i19;
                                        i12 = i15;
                                        i14 = i20;
                                        f10 = f12;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (i12 != -1) {
                b bVar3 = this.f12264g[i12];
                bVar3.f12240a.f12292d = -1;
                bVar3.x(this.f12271n.f12249d[i13]);
                i iVar2 = bVar3.f12240a;
                iVar2.f12292d = i12;
                iVar2.o(this, bVar3);
            } else {
                z11 = true;
            }
            if (i11 > this.f12268k / 2) {
                z11 = true;
            }
        }
        return i11;
    }

    public static e x() {
        return null;
    }

    private void z() {
        int i10 = this.f12262e * 2;
        this.f12262e = i10;
        this.f12264g = (b[]) Arrays.copyOf(this.f12264g, i10);
        c cVar = this.f12271n;
        cVar.f12249d = (i[]) Arrays.copyOf(cVar.f12249d, this.f12262e);
        int i11 = this.f12262e;
        this.f12267j = new boolean[i11];
        this.f12263f = i11;
        this.f12270m = i11;
    }

    public void A() throws Exception {
        if (this.f12261d.isEmpty()) {
            n();
        } else if (this.f12265h || this.f12266i) {
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= this.f12269l) {
                    z10 = true;
                    break;
                } else if (!this.f12264g[i10].f12245f) {
                    break;
                } else {
                    i10++;
                }
            }
            if (!z10) {
                B(this.f12261d);
            } else {
                n();
            }
        } else {
            B(this.f12261d);
        }
    }

    /* access modifiers changed from: package-private */
    public void B(a aVar) throws Exception {
        u(aVar);
        C(aVar, false);
        n();
    }

    public void E() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f12271n;
            i[] iVarArr = cVar.f12249d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.l();
            }
            i10++;
        }
        cVar.f12248c.b(this.f12272o, this.f12273p);
        this.f12273p = 0;
        Arrays.fill(this.f12271n.f12249d, (Object) null);
        HashMap<String, i> hashMap = this.f12260c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f12259b = 0;
        this.f12261d.clear();
        this.f12268k = 1;
        for (int i11 = 0; i11 < this.f12269l; i11++) {
            b bVar = this.f12264g[i11];
            if (bVar != null) {
                bVar.f12242c = false;
            }
        }
        D();
        this.f12269l = 0;
        if (f12254v) {
            this.f12274q = new b(this.f12271n);
        } else {
            this.f12274q = new b(this.f12271n);
        }
    }

    public void b(e eVar, e eVar2, float f10, int i10) {
        e eVar3 = eVar;
        e eVar4 = eVar2;
        d.b bVar = d.b.LEFT;
        i q10 = q(eVar3.o(bVar));
        d.b bVar2 = d.b.TOP;
        i q11 = q(eVar3.o(bVar2));
        d.b bVar3 = d.b.RIGHT;
        i q12 = q(eVar3.o(bVar3));
        d.b bVar4 = d.b.BOTTOM;
        i q13 = q(eVar3.o(bVar4));
        i q14 = q(eVar4.o(bVar));
        i q15 = q(eVar4.o(bVar2));
        i q16 = q(eVar4.o(bVar3));
        i q17 = q(eVar4.o(bVar4));
        b r10 = r();
        double d10 = (double) f10;
        i iVar = q16;
        double d11 = (double) i10;
        r10.q(q11, q13, q15, q17, (float) (Math.sin(d10) * d11));
        d(r10);
        b r11 = r();
        r11.q(q10, q12, q14, iVar, (float) (Math.cos(d10) * d11));
        d(r11);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        int i13 = i12;
        b r10 = r();
        r10.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i13 != 8) {
            r10.d(this, i13);
        }
        d(r10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0082 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0083  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(m1.b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            int r0 = r5.f12269l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f12270m
            if (r0 >= r2) goto L_0x0012
            int r0 = r5.f12268k
            int r0 = r0 + r1
            int r2 = r5.f12263f
            if (r0 < r2) goto L_0x0015
        L_0x0012:
            r5.z()
        L_0x0015:
            r0 = 0
            boolean r2 = r6.f12245f
            if (r2 != 0) goto L_0x0084
            r6.D(r5)
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L_0x0024
            return
        L_0x0024:
            r6.r()
            boolean r2 = r6.f(r5)
            if (r2 == 0) goto L_0x007b
            m1.i r2 = r5.p()
            r6.f12240a = r2
            int r3 = r5.f12269l
            r5.l(r6)
            int r4 = r5.f12269l
            int r3 = r3 + r1
            if (r4 != r3) goto L_0x007b
            m1.d$a r0 = r5.f12274q
            r0.b(r6)
            m1.d$a r0 = r5.f12274q
            r5.C(r0, r1)
            int r0 = r2.f12292d
            r3 = -1
            if (r0 != r3) goto L_0x007c
            m1.i r0 = r6.f12240a
            if (r0 != r2) goto L_0x0059
            m1.i r0 = r6.v(r2)
            if (r0 == 0) goto L_0x0059
            r6.x(r0)
        L_0x0059:
            boolean r0 = r6.f12245f
            if (r0 != 0) goto L_0x0062
            m1.i r0 = r6.f12240a
            r0.o(r5, r6)
        L_0x0062:
            boolean r0 = f12254v
            if (r0 == 0) goto L_0x006e
            m1.c r0 = r5.f12271n
            m1.f<m1.b> r0 = r0.f12246a
            r0.a(r6)
            goto L_0x0075
        L_0x006e:
            m1.c r0 = r5.f12271n
            m1.f<m1.b> r0 = r0.f12247b
            r0.a(r6)
        L_0x0075:
            int r0 = r5.f12269l
            int r0 = r0 - r1
            r5.f12269l = r0
            goto L_0x007c
        L_0x007b:
            r1 = 0
        L_0x007c:
            boolean r0 = r6.s()
            if (r0 != 0) goto L_0x0083
            return
        L_0x0083:
            r0 = r1
        L_0x0084:
            if (r0 != 0) goto L_0x0089
            r5.l(r6)
        L_0x0089:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.d.d(m1.b):void");
    }

    public b e(i iVar, i iVar2, int i10, int i11) {
        if (!f12251s || i11 != 8 || !iVar2.f12295g || iVar.f12292d != -1) {
            b r10 = r();
            r10.n(iVar, iVar2, i10);
            if (i11 != 8) {
                r10.d(this, i11);
            }
            d(r10);
            return r10;
        }
        iVar.m(this, iVar2.f12294f + ((float) i10));
        return null;
    }

    public void f(i iVar, int i10) {
        if (!f12251s || iVar.f12292d != -1) {
            int i11 = iVar.f12292d;
            if (i11 != -1) {
                b bVar = this.f12264g[i11];
                if (bVar.f12245f) {
                    bVar.f12241b = (float) i10;
                } else if (bVar.f12244e.e() == 0) {
                    bVar.f12245f = true;
                    bVar.f12241b = (float) i10;
                } else {
                    b r10 = r();
                    r10.m(iVar, i10);
                    d(r10);
                }
            } else {
                b r11 = r();
                r11.i(iVar, i10);
                d(r11);
            }
        } else {
            float f10 = (float) i10;
            iVar.m(this, f10);
            for (int i12 = 0; i12 < this.f12259b + 1; i12++) {
                i iVar2 = this.f12271n.f12249d[i12];
                if (iVar2 != null && iVar2.f12302n && iVar2.f12303o == iVar.f12291c) {
                    iVar2.m(this, iVar2.f12304p + f10);
                }
            }
        }
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        b r10 = r();
        i t10 = t();
        t10.f12293e = 0;
        r10.o(iVar, iVar2, t10, i10);
        d(r10);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        b r10 = r();
        i t10 = t();
        t10.f12293e = 0;
        r10.o(iVar, iVar2, t10, i10);
        if (i11 != 8) {
            m(r10, (int) (r10.f12244e.j(t10) * -1.0f), i11);
        }
        d(r10);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        b r10 = r();
        i t10 = t();
        t10.f12293e = 0;
        r10.p(iVar, iVar2, t10, i10);
        d(r10);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        b r10 = r();
        i t10 = t();
        t10.f12293e = 0;
        r10.p(iVar, iVar2, t10, i10);
        if (i11 != 8) {
            m(r10, (int) (r10.f12244e.j(t10) * -1.0f), i11);
        }
        d(r10);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        b r10 = r();
        r10.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            r10.d(this, i10);
        }
        d(r10);
    }

    /* access modifiers changed from: package-private */
    public void m(b bVar, int i10, int i11) {
        bVar.e(o(i11, (String) null), i10);
    }

    public i o(int i10, String str) {
        if (this.f12268k + 1 >= this.f12263f) {
            z();
        }
        i a10 = a(i.a.ERROR, str);
        int i11 = this.f12259b + 1;
        this.f12259b = i11;
        this.f12268k++;
        a10.f12291c = i11;
        a10.f12293e = i10;
        this.f12271n.f12249d[i11] = a10;
        this.f12261d.c(a10);
        return a10;
    }

    public i p() {
        if (this.f12268k + 1 >= this.f12263f) {
            z();
        }
        i a10 = a(i.a.SLACK, (String) null);
        int i10 = this.f12259b + 1;
        this.f12259b = i10;
        this.f12268k++;
        a10.f12291c = i10;
        this.f12271n.f12249d[i10] = a10;
        return a10;
    }

    public i q(Object obj) {
        i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f12268k + 1 >= this.f12263f) {
            z();
        }
        if (obj instanceof p1.d) {
            p1.d dVar = (p1.d) obj;
            iVar = dVar.i();
            if (iVar == null) {
                dVar.s(this.f12271n);
                iVar = dVar.i();
            }
            int i10 = iVar.f12291c;
            if (i10 == -1 || i10 > this.f12259b || this.f12271n.f12249d[i10] == null) {
                if (i10 != -1) {
                    iVar.l();
                }
                int i11 = this.f12259b + 1;
                this.f12259b = i11;
                this.f12268k++;
                iVar.f12291c = i11;
                iVar.f12298j = i.a.UNRESTRICTED;
                this.f12271n.f12249d[i11] = iVar;
            }
        }
        return iVar;
    }

    public b r() {
        b bVar;
        if (f12254v) {
            bVar = this.f12271n.f12246a.acquire();
            if (bVar == null) {
                bVar = new b(this.f12271n);
                f12257y++;
            } else {
                bVar.y();
            }
        } else {
            bVar = this.f12271n.f12247b.acquire();
            if (bVar == null) {
                bVar = new b(this.f12271n);
                f12256x++;
            } else {
                bVar.y();
            }
        }
        i.d();
        return bVar;
    }

    public i t() {
        if (this.f12268k + 1 >= this.f12263f) {
            z();
        }
        i a10 = a(i.a.SLACK, (String) null);
        int i10 = this.f12259b + 1;
        this.f12259b = i10;
        this.f12268k++;
        a10.f12291c = i10;
        this.f12271n.f12249d[i10] = a10;
        return a10;
    }

    public void v(e eVar) {
    }

    public c w() {
        return this.f12271n;
    }

    public int y(Object obj) {
        i i10 = ((p1.d) obj).i();
        if (i10 != null) {
            return (int) (i10.f12294f + 0.5f);
        }
        return 0;
    }
}
