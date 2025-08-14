package q1;

import p1.a;
import p1.e;
import q1.f;

class k extends p {
    public k(e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f13854h.f13813k.add(fVar);
        fVar.f13814l.add(this.f13854h);
    }

    public void a(d dVar) {
        a aVar = (a) this.f13848b;
        int v12 = aVar.v1();
        int i10 = 0;
        int i11 = -1;
        for (f fVar : this.f13854h.f13814l) {
            int i12 = fVar.f13809g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (v12 == 0 || v12 == 2) {
            this.f13854h.d(i11 + aVar.w1());
        } else {
            this.f13854h.d(i10 + aVar.w1());
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        e eVar = this.f13848b;
        if (eVar instanceof a) {
            this.f13854h.f13804b = true;
            a aVar = (a) eVar;
            int v12 = aVar.v1();
            boolean u12 = aVar.u1();
            int i10 = 0;
            if (v12 == 0) {
                this.f13854h.f13807e = f.a.LEFT;
                while (i10 < aVar.M0) {
                    e eVar2 = aVar.L0[i10];
                    if (u12 || eVar2.V() != 8) {
                        f fVar = eVar2.f13402e.f13854h;
                        fVar.f13813k.add(this.f13854h);
                        this.f13854h.f13814l.add(fVar);
                    }
                    i10++;
                }
                q(this.f13848b.f13402e.f13854h);
                q(this.f13848b.f13402e.f13855i);
            } else if (v12 == 1) {
                this.f13854h.f13807e = f.a.RIGHT;
                while (i10 < aVar.M0) {
                    e eVar3 = aVar.L0[i10];
                    if (u12 || eVar3.V() != 8) {
                        f fVar2 = eVar3.f13402e.f13855i;
                        fVar2.f13813k.add(this.f13854h);
                        this.f13854h.f13814l.add(fVar2);
                    }
                    i10++;
                }
                q(this.f13848b.f13402e.f13854h);
                q(this.f13848b.f13402e.f13855i);
            } else if (v12 == 2) {
                this.f13854h.f13807e = f.a.TOP;
                while (i10 < aVar.M0) {
                    e eVar4 = aVar.L0[i10];
                    if (u12 || eVar4.V() != 8) {
                        f fVar3 = eVar4.f13404f.f13854h;
                        fVar3.f13813k.add(this.f13854h);
                        this.f13854h.f13814l.add(fVar3);
                    }
                    i10++;
                }
                q(this.f13848b.f13404f.f13854h);
                q(this.f13848b.f13404f.f13855i);
            } else if (v12 == 3) {
                this.f13854h.f13807e = f.a.BOTTOM;
                while (i10 < aVar.M0) {
                    e eVar5 = aVar.L0[i10];
                    if (u12 || eVar5.V() != 8) {
                        f fVar4 = eVar5.f13404f.f13855i;
                        fVar4.f13813k.add(this.f13854h);
                        this.f13854h.f13814l.add(fVar4);
                    }
                    i10++;
                }
                q(this.f13848b.f13404f.f13854h);
                q(this.f13848b.f13404f.f13855i);
            }
        }
    }

    public void e() {
        e eVar = this.f13848b;
        if (eVar instanceof a) {
            int v12 = ((a) eVar).v1();
            if (v12 == 0 || v12 == 1) {
                this.f13848b.m1(this.f13854h.f13809g);
            } else {
                this.f13848b.n1(this.f13854h.f13809g);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f13849c = null;
        this.f13854h.c();
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return false;
    }
}
