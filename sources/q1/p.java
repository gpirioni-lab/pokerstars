package q1;

import p1.d;
import p1.e;

public abstract class p implements d {

    /* renamed from: a  reason: collision with root package name */
    public int f13847a;

    /* renamed from: b  reason: collision with root package name */
    e f13848b;

    /* renamed from: c  reason: collision with root package name */
    m f13849c;

    /* renamed from: d  reason: collision with root package name */
    protected e.b f13850d;

    /* renamed from: e  reason: collision with root package name */
    g f13851e = new g(this);

    /* renamed from: f  reason: collision with root package name */
    public int f13852f = 0;

    /* renamed from: g  reason: collision with root package name */
    boolean f13853g = false;

    /* renamed from: h  reason: collision with root package name */
    public f f13854h = new f(this);

    /* renamed from: i  reason: collision with root package name */
    public f f13855i = new f(this);

    /* renamed from: j  reason: collision with root package name */
    protected b f13856j = b.NONE;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13857a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                p1.d$b[] r0 = p1.d.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f13857a = r0
                p1.d$b r1 = p1.d.b.LEFT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f13857a     // Catch:{ NoSuchFieldError -> 0x001d }
                p1.d$b r1 = p1.d.b.RIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f13857a     // Catch:{ NoSuchFieldError -> 0x0028 }
                p1.d$b r1 = p1.d.b.TOP     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f13857a     // Catch:{ NoSuchFieldError -> 0x0033 }
                p1.d$b r1 = p1.d.b.BASELINE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f13857a     // Catch:{ NoSuchFieldError -> 0x003e }
                p1.d$b r1 = p1.d.b.BOTTOM     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: q1.p.a.<clinit>():void");
        }
    }

    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(e eVar) {
        this.f13848b = eVar;
    }

    private void l(int i10, int i11) {
        p pVar;
        float f10;
        int i12;
        int i13 = this.f13847a;
        if (i13 == 0) {
            this.f13851e.d(g(i11, i10));
        } else if (i13 == 1) {
            this.f13851e.d(Math.min(g(this.f13851e.f13815m, i10), i11));
        } else if (i13 == 2) {
            e K = this.f13848b.K();
            if (K != null) {
                if (i10 == 0) {
                    pVar = K.f13402e;
                } else {
                    pVar = K.f13404f;
                }
                g gVar = pVar.f13851e;
                if (gVar.f13812j) {
                    e eVar = this.f13848b;
                    if (i10 == 0) {
                        f10 = eVar.B;
                    } else {
                        f10 = eVar.E;
                    }
                    this.f13851e.d(g((int) ((((float) gVar.f13809g) * f10) + 0.5f), i10));
                }
            }
        } else if (i13 == 3) {
            e eVar2 = this.f13848b;
            p pVar2 = eVar2.f13402e;
            e.b bVar = pVar2.f13850d;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 && pVar2.f13847a == 3) {
                n nVar = eVar2.f13404f;
                if (nVar.f13850d == bVar2 && nVar.f13847a == 3) {
                    return;
                }
            }
            if (i10 == 0) {
                pVar2 = eVar2.f13404f;
            }
            if (pVar2.f13851e.f13812j) {
                float v10 = eVar2.v();
                if (i10 == 1) {
                    i12 = (int) ((((float) pVar2.f13851e.f13809g) / v10) + 0.5f);
                } else {
                    i12 = (int) ((v10 * ((float) pVar2.f13851e.f13809g)) + 0.5f);
                }
                this.f13851e.d(i12);
            }
        }
    }

    public void a(d dVar) {
    }

    /* access modifiers changed from: protected */
    public final void b(f fVar, f fVar2, int i10) {
        fVar.f13814l.add(fVar2);
        fVar.f13808f = i10;
        fVar2.f13813k.add(fVar);
    }

    /* access modifiers changed from: protected */
    public final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f13814l.add(fVar2);
        fVar.f13814l.add(this.f13851e);
        fVar.f13810h = i10;
        fVar.f13811i = gVar;
        fVar2.f13813k.add(fVar);
        gVar.f13813k.add(fVar);
    }

    /* access modifiers changed from: package-private */
    public abstract void d();

    /* access modifiers changed from: package-private */
    public abstract void e();

    /* access modifiers changed from: package-private */
    public abstract void f();

    /* access modifiers changed from: protected */
    public final int g(int i10, int i11) {
        int i12;
        if (i11 == 0) {
            e eVar = this.f13848b;
            int i13 = eVar.A;
            i12 = Math.max(eVar.f13444z, i10);
            if (i13 > 0) {
                i12 = Math.min(i13, i10);
            }
            if (i12 == i10) {
                return i10;
            }
        } else {
            e eVar2 = this.f13848b;
            int i14 = eVar2.D;
            int max = Math.max(eVar2.C, i10);
            if (i14 > 0) {
                max = Math.min(i14, i10);
            }
            if (i12 == i10) {
                return i10;
            }
        }
        return i12;
    }

    /* access modifiers changed from: protected */
    public final f h(d dVar) {
        d dVar2 = dVar.f13389f;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f13387d;
        int i10 = a.f13857a[dVar2.f13388e.ordinal()];
        if (i10 == 1) {
            return eVar.f13402e.f13854h;
        }
        if (i10 == 2) {
            return eVar.f13402e.f13855i;
        }
        if (i10 == 3) {
            return eVar.f13404f.f13854h;
        }
        if (i10 == 4) {
            return eVar.f13404f.f13829k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f13404f.f13855i;
    }

    /* access modifiers changed from: protected */
    public final f i(d dVar, int i10) {
        p pVar;
        d dVar2 = dVar.f13389f;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f13387d;
        if (i10 == 0) {
            pVar = eVar.f13402e;
        } else {
            pVar = eVar.f13404f;
        }
        int i11 = a.f13857a[dVar2.f13388e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f13855i;
        }
        return pVar.f13854h;
    }

    public long j() {
        g gVar = this.f13851e;
        if (gVar.f13812j) {
            return (long) gVar.f13809g;
        }
        return 0;
    }

    public boolean k() {
        return this.f13853g;
    }

    /* access modifiers changed from: package-private */
    public abstract boolean m();

    /* access modifiers changed from: protected */
    public void n(d dVar, d dVar2, d dVar3, int i10) {
        float f10;
        f h10 = h(dVar2);
        f h11 = h(dVar3);
        if (h10.f13812j && h11.f13812j) {
            int f11 = h10.f13809g + dVar2.f();
            int f12 = h11.f13809g - dVar3.f();
            int i11 = f12 - f11;
            if (!this.f13851e.f13812j && this.f13850d == e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f13851e;
            if (gVar.f13812j) {
                if (gVar.f13809g == i11) {
                    this.f13854h.d(f11);
                    this.f13855i.d(f12);
                    return;
                }
                e eVar = this.f13848b;
                if (i10 == 0) {
                    f10 = eVar.y();
                } else {
                    f10 = eVar.R();
                }
                if (h10 == h11) {
                    f11 = h10.f13809g;
                    f12 = h11.f13809g;
                    f10 = 0.5f;
                }
                this.f13854h.d((int) (((float) f11) + 0.5f + (((float) ((f12 - f11) - this.f13851e.f13809g)) * f10)));
                this.f13855i.d(this.f13854h.f13809g + this.f13851e.f13809g);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void o(d dVar) {
    }

    /* access modifiers changed from: protected */
    public void p(d dVar) {
    }
}
