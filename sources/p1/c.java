package p1;

import java.util.ArrayList;
import p1.e;

public class c {

    /* renamed from: a  reason: collision with root package name */
    protected e f13362a;

    /* renamed from: b  reason: collision with root package name */
    protected e f13363b;

    /* renamed from: c  reason: collision with root package name */
    protected e f13364c;

    /* renamed from: d  reason: collision with root package name */
    protected e f13365d;

    /* renamed from: e  reason: collision with root package name */
    protected e f13366e;

    /* renamed from: f  reason: collision with root package name */
    protected e f13367f;

    /* renamed from: g  reason: collision with root package name */
    protected e f13368g;

    /* renamed from: h  reason: collision with root package name */
    protected ArrayList<e> f13369h;

    /* renamed from: i  reason: collision with root package name */
    protected int f13370i;

    /* renamed from: j  reason: collision with root package name */
    protected int f13371j;

    /* renamed from: k  reason: collision with root package name */
    protected float f13372k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    int f13373l;

    /* renamed from: m  reason: collision with root package name */
    int f13374m;

    /* renamed from: n  reason: collision with root package name */
    int f13375n;

    /* renamed from: o  reason: collision with root package name */
    boolean f13376o;

    /* renamed from: p  reason: collision with root package name */
    private int f13377p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f13378q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f13379r;

    /* renamed from: s  reason: collision with root package name */
    protected boolean f13380s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f13381t;

    /* renamed from: u  reason: collision with root package name */
    protected boolean f13382u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f13383v;

    public c(e eVar, int i10, boolean z10) {
        this.f13362a = eVar;
        this.f13377p = i10;
        this.f13378q = z10;
    }

    private void b() {
        int i10 = this.f13377p * 2;
        e eVar = this.f13362a;
        boolean z10 = true;
        this.f13376o = true;
        e eVar2 = eVar;
        boolean z11 = false;
        while (!z11) {
            this.f13370i++;
            e[] eVarArr = eVar.F0;
            int i11 = this.f13377p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.E0[i11] = null;
            if (eVar.V() != 8) {
                this.f13373l++;
                e.b u10 = eVar.u(this.f13377p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (u10 != bVar) {
                    this.f13374m += eVar.E(this.f13377p);
                }
                int f10 = this.f13374m + eVar.W[i10].f();
                this.f13374m = f10;
                int i12 = i10 + 1;
                this.f13374m = f10 + eVar.W[i12].f();
                int f11 = this.f13375n + eVar.W[i10].f();
                this.f13375n = f11;
                this.f13375n = f11 + eVar.W[i12].f();
                if (this.f13363b == null) {
                    this.f13363b = eVar;
                }
                this.f13365d = eVar;
                e.b[] bVarArr = eVar.Z;
                int i13 = this.f13377p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f13442y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f13371j++;
                        float f12 = eVar.D0[i13];
                        if (f12 > 0.0f) {
                            this.f13372k += f12;
                        }
                        if (c(eVar, i13)) {
                            if (f12 < 0.0f) {
                                this.f13379r = true;
                            } else {
                                this.f13380s = true;
                            }
                            if (this.f13369h == null) {
                                this.f13369h = new ArrayList<>();
                            }
                            this.f13369h.add(eVar);
                        }
                        if (this.f13367f == null) {
                            this.f13367f = eVar;
                        }
                        e eVar4 = this.f13368g;
                        if (eVar4 != null) {
                            eVar4.E0[this.f13377p] = eVar;
                        }
                        this.f13368g = eVar;
                    }
                    if (this.f13377p == 0) {
                        if (eVar.f13438w != 0) {
                            this.f13376o = false;
                        } else if (!(eVar.f13444z == 0 && eVar.A == 0)) {
                            this.f13376o = false;
                        }
                    } else if (eVar.f13440x != 0) {
                        this.f13376o = false;
                    } else if (!(eVar.C == 0 && eVar.D == 0)) {
                        this.f13376o = false;
                    }
                    if (eVar.f13401d0 != 0.0f) {
                        this.f13376o = false;
                        this.f13382u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.F0[this.f13377p] = eVar;
            }
            d dVar = eVar.W[i10 + 1].f13389f;
            if (dVar != null) {
                e eVar5 = dVar.f13387d;
                d dVar2 = eVar5.W[i10].f13389f;
                if (dVar2 != null && dVar2.f13387d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z11 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f13363b;
        if (eVar6 != null) {
            this.f13374m -= eVar6.W[i10].f();
        }
        e eVar7 = this.f13365d;
        if (eVar7 != null) {
            this.f13374m -= eVar7.W[i10 + 1].f();
        }
        this.f13364c = eVar;
        if (this.f13377p != 0 || !this.f13378q) {
            this.f13366e = this.f13362a;
        } else {
            this.f13366e = eVar;
        }
        if (!this.f13380s || !this.f13379r) {
            z10 = false;
        }
        this.f13381t = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0010, code lost:
        r2 = r2.f13442y[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean c(p1.e r2, int r3) {
        /*
            int r0 = r2.V()
            r1 = 8
            if (r0 == r1) goto L_0x001b
            p1.e$b[] r0 = r2.Z
            r0 = r0[r3]
            p1.e$b r1 = p1.e.b.MATCH_CONSTRAINT
            if (r0 != r1) goto L_0x001b
            int[] r2 = r2.f13442y
            r2 = r2[r3]
            if (r2 == 0) goto L_0x0019
            r3 = 3
            if (r2 != r3) goto L_0x001b
        L_0x0019:
            r2 = 1
            goto L_0x001c
        L_0x001b:
            r2 = 0
        L_0x001c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.c.c(p1.e, int):boolean");
    }

    public void a() {
        if (!this.f13383v) {
            b();
        }
        this.f13383v = true;
    }
}
