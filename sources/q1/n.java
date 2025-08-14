package q1;

import p1.d;
import p1.e;
import p1.i;
import q1.f;
import q1.p;

public class n extends p {

    /* renamed from: k  reason: collision with root package name */
    public f f13829k;

    /* renamed from: l  reason: collision with root package name */
    g f13830l = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13831a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                q1.p$b[] r0 = q1.p.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f13831a = r0
                q1.p$b r1 = q1.p.b.START     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f13831a     // Catch:{ NoSuchFieldError -> 0x001d }
                q1.p$b r1 = q1.p.b.END     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f13831a     // Catch:{ NoSuchFieldError -> 0x0028 }
                q1.p$b r1 = q1.p.b.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: q1.n.a.<clinit>():void");
        }
    }

    public n(e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f13829k = fVar;
        this.f13854h.f13807e = f.a.TOP;
        this.f13855i.f13807e = f.a.BOTTOM;
        fVar.f13807e = f.a.BASELINE;
        this.f13852f = 1;
    }

    public void a(d dVar) {
        int i10;
        float f10;
        float f11;
        float f12;
        int i11 = a.f13831a[this.f13856j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            e eVar = this.f13848b;
            n(dVar, eVar.P, eVar.R, 1);
            return;
        }
        g gVar = this.f13851e;
        if (gVar.f13805c && !gVar.f13812j && this.f13850d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f13848b;
            int i12 = eVar2.f13440x;
            if (i12 == 2) {
                e K = eVar2.K();
                if (K != null) {
                    g gVar2 = K.f13404f.f13851e;
                    if (gVar2.f13812j) {
                        float f13 = this.f13848b.E;
                        this.f13851e.d((int) ((((float) gVar2.f13809g) * f13) + 0.5f));
                    }
                }
            } else if (i12 == 3 && eVar2.f13402e.f13851e.f13812j) {
                int w10 = eVar2.w();
                if (w10 == -1) {
                    e eVar3 = this.f13848b;
                    f12 = (float) eVar3.f13402e.f13851e.f13809g;
                    f11 = eVar3.v();
                } else if (w10 == 0) {
                    e eVar4 = this.f13848b;
                    f10 = ((float) eVar4.f13402e.f13851e.f13809g) * eVar4.v();
                    i10 = (int) (f10 + 0.5f);
                    this.f13851e.d(i10);
                } else if (w10 != 1) {
                    i10 = 0;
                    this.f13851e.d(i10);
                } else {
                    e eVar5 = this.f13848b;
                    f12 = (float) eVar5.f13402e.f13851e.f13809g;
                    f11 = eVar5.v();
                }
                f10 = f12 / f11;
                i10 = (int) (f10 + 0.5f);
                this.f13851e.d(i10);
            }
        }
        f fVar = this.f13854h;
        if (fVar.f13805c) {
            f fVar2 = this.f13855i;
            if (fVar2.f13805c) {
                if (!fVar.f13812j || !fVar2.f13812j || !this.f13851e.f13812j) {
                    if (!this.f13851e.f13812j && this.f13850d == e.b.MATCH_CONSTRAINT) {
                        e eVar6 = this.f13848b;
                        if (eVar6.f13438w == 0 && !eVar6.k0()) {
                            int i13 = this.f13854h.f13814l.get(0).f13809g;
                            f fVar3 = this.f13854h;
                            int i14 = i13 + fVar3.f13808f;
                            int i15 = this.f13855i.f13814l.get(0).f13809g + this.f13855i.f13808f;
                            fVar3.d(i14);
                            this.f13855i.d(i15);
                            this.f13851e.d(i15 - i14);
                            return;
                        }
                    }
                    if (!this.f13851e.f13812j && this.f13850d == e.b.MATCH_CONSTRAINT && this.f13847a == 1 && this.f13854h.f13814l.size() > 0 && this.f13855i.f13814l.size() > 0) {
                        int i16 = (this.f13855i.f13814l.get(0).f13809g + this.f13855i.f13808f) - (this.f13854h.f13814l.get(0).f13809g + this.f13854h.f13808f);
                        g gVar3 = this.f13851e;
                        int i17 = gVar3.f13815m;
                        if (i16 < i17) {
                            gVar3.d(i16);
                        } else {
                            gVar3.d(i17);
                        }
                    }
                    if (this.f13851e.f13812j && this.f13854h.f13814l.size() > 0 && this.f13855i.f13814l.size() > 0) {
                        f fVar4 = this.f13854h.f13814l.get(0);
                        f fVar5 = this.f13855i.f13814l.get(0);
                        int i18 = fVar4.f13809g + this.f13854h.f13808f;
                        int i19 = fVar5.f13809g + this.f13855i.f13808f;
                        float R = this.f13848b.R();
                        if (fVar4 == fVar5) {
                            i18 = fVar4.f13809g;
                            i19 = fVar5.f13809g;
                            R = 0.5f;
                        }
                        this.f13854h.d((int) (((float) i18) + 0.5f + (((float) ((i19 - i18) - this.f13851e.f13809g)) * R)));
                        this.f13855i.d(this.f13854h.f13809g + this.f13851e.f13809g);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        e K;
        e K2;
        e eVar = this.f13848b;
        if (eVar.f13394a) {
            this.f13851e.d(eVar.x());
        }
        if (!this.f13851e.f13812j) {
            this.f13850d = this.f13848b.T();
            if (this.f13848b.Z()) {
                this.f13830l = new a(this);
            }
            e.b bVar = this.f13850d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (K2 = this.f13848b.K()) != null && K2.T() == e.b.FIXED) {
                    int x10 = (K2.x() - this.f13848b.P.f()) - this.f13848b.R.f();
                    b(this.f13854h, K2.f13404f.f13854h, this.f13848b.P.f());
                    b(this.f13855i, K2.f13404f.f13855i, -this.f13848b.R.f());
                    this.f13851e.d(x10);
                    return;
                } else if (this.f13850d == e.b.FIXED) {
                    this.f13851e.d(this.f13848b.x());
                }
            }
        } else if (this.f13850d == e.b.MATCH_PARENT && (K = this.f13848b.K()) != null && K.T() == e.b.FIXED) {
            b(this.f13854h, K.f13404f.f13854h, this.f13848b.P.f());
            b(this.f13855i, K.f13404f.f13855i, -this.f13848b.R.f());
            return;
        }
        g gVar = this.f13851e;
        boolean z10 = gVar.f13812j;
        if (z10) {
            e eVar2 = this.f13848b;
            if (eVar2.f13394a) {
                d[] dVarArr = eVar2.W;
                d dVar = dVarArr[2];
                d dVar2 = dVar.f13389f;
                if (dVar2 != null && dVarArr[3].f13389f != null) {
                    if (eVar2.k0()) {
                        this.f13854h.f13808f = this.f13848b.W[2].f();
                        this.f13855i.f13808f = -this.f13848b.W[3].f();
                    } else {
                        f h10 = h(this.f13848b.W[2]);
                        if (h10 != null) {
                            b(this.f13854h, h10, this.f13848b.W[2].f());
                        }
                        f h11 = h(this.f13848b.W[3]);
                        if (h11 != null) {
                            b(this.f13855i, h11, -this.f13848b.W[3].f());
                        }
                        this.f13854h.f13804b = true;
                        this.f13855i.f13804b = true;
                    }
                    if (this.f13848b.Z()) {
                        b(this.f13829k, this.f13854h, this.f13848b.p());
                        return;
                    }
                    return;
                } else if (dVar2 != null) {
                    f h12 = h(dVar);
                    if (h12 != null) {
                        b(this.f13854h, h12, this.f13848b.W[2].f());
                        b(this.f13855i, this.f13854h, this.f13851e.f13809g);
                        if (this.f13848b.Z()) {
                            b(this.f13829k, this.f13854h, this.f13848b.p());
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    d dVar3 = dVarArr[3];
                    if (dVar3.f13389f != null) {
                        f h13 = h(dVar3);
                        if (h13 != null) {
                            b(this.f13855i, h13, -this.f13848b.W[3].f());
                            b(this.f13854h, this.f13855i, -this.f13851e.f13809g);
                        }
                        if (this.f13848b.Z()) {
                            b(this.f13829k, this.f13854h, this.f13848b.p());
                            return;
                        }
                        return;
                    }
                    d dVar4 = dVarArr[4];
                    if (dVar4.f13389f != null) {
                        f h14 = h(dVar4);
                        if (h14 != null) {
                            b(this.f13829k, h14, 0);
                            b(this.f13854h, this.f13829k, -this.f13848b.p());
                            b(this.f13855i, this.f13854h, this.f13851e.f13809g);
                            return;
                        }
                        return;
                    } else if (!(eVar2 instanceof i) && eVar2.K() != null && this.f13848b.o(d.b.CENTER).f13389f == null) {
                        b(this.f13854h, this.f13848b.K().f13404f.f13854h, this.f13848b.Y());
                        b(this.f13855i, this.f13854h, this.f13851e.f13809g);
                        if (this.f13848b.Z()) {
                            b(this.f13829k, this.f13854h, this.f13848b.p());
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        if (z10 || this.f13850d != e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            e eVar3 = this.f13848b;
            int i10 = eVar3.f13440x;
            if (i10 == 2) {
                e K3 = eVar3.K();
                if (K3 != null) {
                    g gVar2 = K3.f13404f.f13851e;
                    this.f13851e.f13814l.add(gVar2);
                    gVar2.f13813k.add(this.f13851e);
                    g gVar3 = this.f13851e;
                    gVar3.f13804b = true;
                    gVar3.f13813k.add(this.f13854h);
                    this.f13851e.f13813k.add(this.f13855i);
                }
            } else if (i10 == 3 && !eVar3.k0()) {
                e eVar4 = this.f13848b;
                if (eVar4.f13438w != 3) {
                    g gVar4 = eVar4.f13402e.f13851e;
                    this.f13851e.f13814l.add(gVar4);
                    gVar4.f13813k.add(this.f13851e);
                    g gVar5 = this.f13851e;
                    gVar5.f13804b = true;
                    gVar5.f13813k.add(this.f13854h);
                    this.f13851e.f13813k.add(this.f13855i);
                }
            }
        }
        e eVar5 = this.f13848b;
        d[] dVarArr2 = eVar5.W;
        d dVar5 = dVarArr2[2];
        d dVar6 = dVar5.f13389f;
        if (dVar6 != null && dVarArr2[3].f13389f != null) {
            if (eVar5.k0()) {
                this.f13854h.f13808f = this.f13848b.W[2].f();
                this.f13855i.f13808f = -this.f13848b.W[3].f();
            } else {
                f h15 = h(this.f13848b.W[2]);
                f h16 = h(this.f13848b.W[3]);
                if (h15 != null) {
                    h15.b(this);
                }
                if (h16 != null) {
                    h16.b(this);
                }
                this.f13856j = p.b.CENTER;
            }
            if (this.f13848b.Z()) {
                c(this.f13829k, this.f13854h, 1, this.f13830l);
            }
        } else if (dVar6 != null) {
            f h17 = h(dVar5);
            if (h17 != null) {
                b(this.f13854h, h17, this.f13848b.W[2].f());
                c(this.f13855i, this.f13854h, 1, this.f13851e);
                if (this.f13848b.Z()) {
                    c(this.f13829k, this.f13854h, 1, this.f13830l);
                }
                e.b bVar2 = this.f13850d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f13848b.v() > 0.0f) {
                    l lVar = this.f13848b.f13402e;
                    if (lVar.f13850d == bVar3) {
                        lVar.f13851e.f13813k.add(this.f13851e);
                        this.f13851e.f13814l.add(this.f13848b.f13402e.f13851e);
                        this.f13851e.f13803a = this;
                    }
                }
            }
        } else {
            d dVar7 = dVarArr2[3];
            if (dVar7.f13389f != null) {
                f h18 = h(dVar7);
                if (h18 != null) {
                    b(this.f13855i, h18, -this.f13848b.W[3].f());
                    c(this.f13854h, this.f13855i, -1, this.f13851e);
                    if (this.f13848b.Z()) {
                        c(this.f13829k, this.f13854h, 1, this.f13830l);
                    }
                }
            } else {
                d dVar8 = dVarArr2[4];
                if (dVar8.f13389f != null) {
                    f h19 = h(dVar8);
                    if (h19 != null) {
                        b(this.f13829k, h19, 0);
                        c(this.f13854h, this.f13829k, -1, this.f13830l);
                        c(this.f13855i, this.f13854h, 1, this.f13851e);
                    }
                } else if (!(eVar5 instanceof i) && eVar5.K() != null) {
                    b(this.f13854h, this.f13848b.K().f13404f.f13854h, this.f13848b.Y());
                    c(this.f13855i, this.f13854h, 1, this.f13851e);
                    if (this.f13848b.Z()) {
                        c(this.f13829k, this.f13854h, 1, this.f13830l);
                    }
                    e.b bVar4 = this.f13850d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f13848b.v() > 0.0f) {
                        l lVar2 = this.f13848b.f13402e;
                        if (lVar2.f13850d == bVar5) {
                            lVar2.f13851e.f13813k.add(this.f13851e);
                            this.f13851e.f13814l.add(this.f13848b.f13402e.f13851e);
                            this.f13851e.f13803a = this;
                        }
                    }
                }
            }
        }
        if (this.f13851e.f13814l.size() == 0) {
            this.f13851e.f13805c = true;
        }
    }

    public void e() {
        f fVar = this.f13854h;
        if (fVar.f13812j) {
            this.f13848b.n1(fVar.f13809g);
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f13849c = null;
        this.f13854h.c();
        this.f13855i.c();
        this.f13829k.c();
        this.f13851e.c();
        this.f13853g = false;
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        if (this.f13850d != e.b.MATCH_CONSTRAINT || this.f13848b.f13440x == 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void q() {
        this.f13853g = false;
        this.f13854h.c();
        this.f13854h.f13812j = false;
        this.f13855i.c();
        this.f13855i.f13812j = false;
        this.f13829k.c();
        this.f13829k.f13812j = false;
        this.f13851e.f13812j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f13848b.t();
    }
}
