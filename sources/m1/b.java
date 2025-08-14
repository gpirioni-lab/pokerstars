package m1;

import java.util.ArrayList;
import m1.d;
import m1.i;

public class b implements d.a {

    /* renamed from: a  reason: collision with root package name */
    i f12240a = null;

    /* renamed from: b  reason: collision with root package name */
    float f12241b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    boolean f12242c = false;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<i> f12243d = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public a f12244e;

    /* renamed from: f  reason: collision with root package name */
    boolean f12245f = false;

    public interface a {
        i a(int i10);

        float b(b bVar, boolean z10);

        void c(i iVar, float f10, boolean z10);

        void clear();

        boolean d(i iVar);

        int e();

        void f(i iVar, float f10);

        float g(i iVar, boolean z10);

        float h(int i10);

        void i(float f10);

        void invert();

        float j(i iVar);
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.f12301m <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int e10 = this.f12244e.e();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < e10; i10++) {
            float h10 = this.f12244e.h(i10);
            if (h10 < 0.0f) {
                i a10 = this.f12244e.a(i10);
                if ((zArr == null || !zArr[a10.f12291c]) && a10 != iVar && (((aVar = a10.f12298j) == i.a.SLACK || aVar == i.a.ERROR) && h10 < f10)) {
                    f10 = h10;
                    iVar2 = a10;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z10) {
        if (iVar != null && iVar.f12295g) {
            this.f12241b += iVar.f12294f * this.f12244e.j(iVar);
            this.f12244e.g(iVar, z10);
            if (z10) {
                iVar.g(this);
            }
            if (d.f12252t && this.f12244e.e() == 0) {
                this.f12245f = true;
                dVar.f12258a = true;
            }
        }
    }

    public void B(d dVar, b bVar, boolean z10) {
        this.f12241b += bVar.f12241b * this.f12244e.b(bVar, z10);
        if (z10) {
            bVar.f12240a.g(this);
        }
        if (d.f12252t && this.f12240a != null && this.f12244e.e() == 0) {
            this.f12245f = true;
            dVar.f12258a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z10) {
        if (iVar != null && iVar.f12302n) {
            float j10 = this.f12244e.j(iVar);
            this.f12241b += iVar.f12304p * j10;
            this.f12244e.g(iVar, z10);
            if (z10) {
                iVar.g(this);
            }
            this.f12244e.c(dVar.f12271n.f12249d[iVar.f12303o], j10, z10);
            if (d.f12252t && this.f12244e.e() == 0) {
                this.f12245f = true;
                dVar.f12258a = true;
            }
        }
    }

    public void D(d dVar) {
        if (dVar.f12264g.length != 0) {
            boolean z10 = false;
            while (!z10) {
                int e10 = this.f12244e.e();
                for (int i10 = 0; i10 < e10; i10++) {
                    i a10 = this.f12244e.a(i10);
                    if (a10.f12292d != -1 || a10.f12295g || a10.f12302n) {
                        this.f12243d.add(a10);
                    }
                }
                int size = this.f12243d.size();
                if (size > 0) {
                    for (int i11 = 0; i11 < size; i11++) {
                        i iVar = this.f12243d.get(i11);
                        if (iVar.f12295g) {
                            A(dVar, iVar, true);
                        } else if (iVar.f12302n) {
                            C(dVar, iVar, true);
                        } else {
                            B(dVar, dVar.f12264g[iVar.f12292d], true);
                        }
                    }
                    this.f12243d.clear();
                } else {
                    z10 = true;
                }
            }
            if (d.f12252t && this.f12240a != null && this.f12244e.e() == 0) {
                this.f12245f = true;
                dVar.f12258a = true;
            }
        }
    }

    public i a(d dVar, boolean[] zArr) {
        return w(zArr, (i) null);
    }

    public void b(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f12240a = null;
            this.f12244e.clear();
            for (int i10 = 0; i10 < bVar.f12244e.e(); i10++) {
                this.f12244e.c(bVar.f12244e.a(i10), bVar.f12244e.h(i10), true);
            }
        }
    }

    public void c(i iVar) {
        int i10 = iVar.f12293e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f12244e.f(iVar, f10);
    }

    public void clear() {
        this.f12244e.clear();
        this.f12240a = null;
        this.f12241b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f12244e.f(dVar.o(i10, "ep"), 1.0f);
        this.f12244e.f(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    /* access modifiers changed from: package-private */
    public b e(i iVar, int i10) {
        this.f12244e.f(iVar, (float) i10);
        return this;
    }

    /* access modifiers changed from: package-private */
    public boolean f(d dVar) {
        boolean z10;
        i g10 = g(dVar);
        if (g10 == null) {
            z10 = true;
        } else {
            x(g10);
            z10 = false;
        }
        if (this.f12244e.e() == 0) {
            this.f12245f = true;
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public i g(d dVar) {
        boolean u10;
        boolean u11;
        int e10 = this.f12244e.e();
        i iVar = null;
        i iVar2 = null;
        boolean z10 = false;
        boolean z11 = false;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < e10; i10++) {
            float h10 = this.f12244e.h(i10);
            i a10 = this.f12244e.a(i10);
            if (a10.f12298j == i.a.UNRESTRICTED) {
                if (iVar == null) {
                    u11 = u(a10, dVar);
                } else if (f10 > h10) {
                    u11 = u(a10, dVar);
                } else if (!z10 && u(a10, dVar)) {
                    f10 = h10;
                    iVar = a10;
                    z10 = true;
                }
                z10 = u11;
                f10 = h10;
                iVar = a10;
            } else if (iVar == null && h10 < 0.0f) {
                if (iVar2 == null) {
                    u10 = u(a10, dVar);
                } else if (f11 > h10) {
                    u10 = u(a10, dVar);
                } else if (!z11 && u(a10, dVar)) {
                    f11 = h10;
                    iVar2 = a10;
                    z11 = true;
                }
                z11 = u10;
                f11 = h10;
                iVar2 = a10;
            }
        }
        if (iVar != null) {
            return iVar;
        }
        return iVar2;
    }

    public i getKey() {
        return this.f12240a;
    }

    /* access modifiers changed from: package-private */
    public b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        if (iVar2 == iVar3) {
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar4, 1.0f);
            this.f12244e.f(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar2, -1.0f);
            this.f12244e.f(iVar3, -1.0f);
            this.f12244e.f(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f12241b = (float) ((-i10) + i11);
            }
        } else if (f10 <= 0.0f) {
            this.f12244e.f(iVar, -1.0f);
            this.f12244e.f(iVar2, 1.0f);
            this.f12241b = (float) i10;
        } else if (f10 >= 1.0f) {
            this.f12244e.f(iVar4, -1.0f);
            this.f12244e.f(iVar3, 1.0f);
            this.f12241b = (float) (-i11);
        } else {
            float f11 = 1.0f - f10;
            this.f12244e.f(iVar, f11 * 1.0f);
            this.f12244e.f(iVar2, f11 * -1.0f);
            this.f12244e.f(iVar3, -1.0f * f10);
            this.f12244e.f(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f12241b = (((float) (-i10)) * f11) + (((float) i11) * f10);
            }
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public b i(i iVar, int i10) {
        this.f12240a = iVar;
        float f10 = (float) i10;
        iVar.f12294f = f10;
        this.f12241b = f10;
        this.f12245f = true;
        return this;
    }

    public boolean isEmpty() {
        return this.f12240a == null && this.f12241b == 0.0f && this.f12244e.e() == 0;
    }

    /* access modifiers changed from: package-private */
    public b j(i iVar, i iVar2, float f10) {
        this.f12244e.f(iVar, -1.0f);
        this.f12244e.f(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f12244e.f(iVar, -1.0f);
        this.f12244e.f(iVar2, 1.0f);
        this.f12244e.f(iVar3, f10);
        this.f12244e.f(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f12241b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar2, -1.0f);
            this.f12244e.f(iVar4, 1.0f);
            this.f12244e.f(iVar3, -1.0f);
        } else if (f10 == 0.0f) {
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar2, -1.0f);
        } else if (f12 == 0.0f) {
            this.f12244e.f(iVar3, 1.0f);
            this.f12244e.f(iVar4, -1.0f);
        } else {
            float f13 = (f10 / f11) / (f12 / f11);
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar2, -1.0f);
            this.f12244e.f(iVar4, f13);
            this.f12244e.f(iVar3, -f13);
        }
        return this;
    }

    public b m(i iVar, int i10) {
        if (i10 < 0) {
            this.f12241b = (float) (i10 * -1);
            this.f12244e.f(iVar, 1.0f);
        } else {
            this.f12241b = (float) i10;
            this.f12244e.f(iVar, -1.0f);
        }
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f12241b = (float) i10;
        }
        if (!z10) {
            this.f12244e.f(iVar, -1.0f);
            this.f12244e.f(iVar2, 1.0f);
        } else {
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar2, -1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f12241b = (float) i10;
        }
        if (!z10) {
            this.f12244e.f(iVar, -1.0f);
            this.f12244e.f(iVar2, 1.0f);
            this.f12244e.f(iVar3, 1.0f);
        } else {
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar2, -1.0f);
            this.f12244e.f(iVar3, -1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f12241b = (float) i10;
        }
        if (!z10) {
            this.f12244e.f(iVar, -1.0f);
            this.f12244e.f(iVar2, 1.0f);
            this.f12244e.f(iVar3, -1.0f);
        } else {
            this.f12244e.f(iVar, 1.0f);
            this.f12244e.f(iVar2, -1.0f);
            this.f12244e.f(iVar3, 1.0f);
        }
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f12244e.f(iVar3, 0.5f);
        this.f12244e.f(iVar4, 0.5f);
        this.f12244e.f(iVar, -0.5f);
        this.f12244e.f(iVar2, -0.5f);
        this.f12241b = -f10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void r() {
        float f10 = this.f12241b;
        if (f10 < 0.0f) {
            this.f12241b = f10 * -1.0f;
            this.f12244e.invert();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean s() {
        i iVar = this.f12240a;
        return iVar != null && (iVar.f12298j == i.a.UNRESTRICTED || this.f12241b >= 0.0f);
    }

    /* access modifiers changed from: package-private */
    public boolean t(i iVar) {
        return this.f12244e.d(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w((boolean[]) null, iVar);
    }

    /* access modifiers changed from: package-private */
    public void x(i iVar) {
        i iVar2 = this.f12240a;
        if (iVar2 != null) {
            this.f12244e.f(iVar2, -1.0f);
            this.f12240a.f12292d = -1;
            this.f12240a = null;
        }
        float g10 = this.f12244e.g(iVar, true) * -1.0f;
        this.f12240a = iVar;
        if (g10 != 1.0f) {
            this.f12241b /= g10;
            this.f12244e.i(g10);
        }
    }

    public void y() {
        this.f12240a = null;
        this.f12244e.clear();
        this.f12241b = 0.0f;
        this.f12245f = false;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00d0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String z() {
        /*
            r10 = this;
            m1.i r0 = r10.f12240a
            java.lang.String r1 = ""
            if (r0 != 0) goto L_0x0018
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "0"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L_0x0029
        L_0x0018:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            m1.i r1 = r10.f12240a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0029:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " = "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            float r1 = r10.f12241b
            r2 = 0
            r3 = 1
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x0056
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            float r0 = r10.f12241b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 1
            goto L_0x0057
        L_0x0056:
            r1 = 0
        L_0x0057:
            m1.b$a r5 = r10.f12244e
            int r5 = r5.e()
        L_0x005d:
            if (r2 >= r5) goto L_0x00ec
            m1.b$a r6 = r10.f12244e
            m1.i r6 = r6.a(r2)
            if (r6 != 0) goto L_0x0069
            goto L_0x00e8
        L_0x0069:
            m1.b$a r7 = r10.f12244e
            float r7 = r7.h(r2)
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 != 0) goto L_0x0075
            goto L_0x00e8
        L_0x0075:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0093
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x00ba
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "- "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L_0x00b8
        L_0x0093:
            if (r8 <= 0) goto L_0x00a7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " + "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            goto L_0x00ba
        L_0x00a7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " - "
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L_0x00b8:
            float r7 = r7 * r9
        L_0x00ba:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x00d0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            goto L_0x00e7
        L_0x00d0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L_0x00e7:
            r1 = 1
        L_0x00e8:
            int r2 = r2 + 1
            goto L_0x005d
        L_0x00ec:
            if (r1 != 0) goto L_0x00ff
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "0.0"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L_0x00ff:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.b.z():java.lang.String");
    }

    public b(c cVar) {
        this.f12244e = new a(this, cVar);
    }
}
