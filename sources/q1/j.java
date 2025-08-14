package q1;

import p1.e;
import p1.h;

class j extends p {
    public j(e eVar) {
        super(eVar);
        eVar.f13402e.f();
        eVar.f13404f.f();
        this.f13852f = ((h) eVar).s1();
    }

    private void q(f fVar) {
        this.f13854h.f13813k.add(fVar);
        fVar.f13814l.add(this.f13854h);
    }

    public void a(d dVar) {
        f fVar = this.f13854h;
        if (fVar.f13805c && !fVar.f13812j) {
            this.f13854h.d((int) ((((float) fVar.f13814l.get(0).f13809g) * ((h) this.f13848b).v1()) + 0.5f));
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        h hVar = (h) this.f13848b;
        int t12 = hVar.t1();
        int u12 = hVar.u1();
        hVar.v1();
        if (hVar.s1() == 1) {
            if (t12 != -1) {
                this.f13854h.f13814l.add(this.f13848b.f13395a0.f13402e.f13854h);
                this.f13848b.f13395a0.f13402e.f13854h.f13813k.add(this.f13854h);
                this.f13854h.f13808f = t12;
            } else if (u12 != -1) {
                this.f13854h.f13814l.add(this.f13848b.f13395a0.f13402e.f13855i);
                this.f13848b.f13395a0.f13402e.f13855i.f13813k.add(this.f13854h);
                this.f13854h.f13808f = -u12;
            } else {
                f fVar = this.f13854h;
                fVar.f13804b = true;
                fVar.f13814l.add(this.f13848b.f13395a0.f13402e.f13855i);
                this.f13848b.f13395a0.f13402e.f13855i.f13813k.add(this.f13854h);
            }
            q(this.f13848b.f13402e.f13854h);
            q(this.f13848b.f13402e.f13855i);
            return;
        }
        if (t12 != -1) {
            this.f13854h.f13814l.add(this.f13848b.f13395a0.f13404f.f13854h);
            this.f13848b.f13395a0.f13404f.f13854h.f13813k.add(this.f13854h);
            this.f13854h.f13808f = t12;
        } else if (u12 != -1) {
            this.f13854h.f13814l.add(this.f13848b.f13395a0.f13404f.f13855i);
            this.f13848b.f13395a0.f13404f.f13855i.f13813k.add(this.f13854h);
            this.f13854h.f13808f = -u12;
        } else {
            f fVar2 = this.f13854h;
            fVar2.f13804b = true;
            fVar2.f13814l.add(this.f13848b.f13395a0.f13404f.f13855i);
            this.f13848b.f13395a0.f13404f.f13855i.f13813k.add(this.f13854h);
        }
        q(this.f13848b.f13404f.f13854h);
        q(this.f13848b.f13404f.f13855i);
    }

    public void e() {
        if (((h) this.f13848b).s1() == 1) {
            this.f13848b.m1(this.f13854h.f13809g);
        } else {
            this.f13848b.n1(this.f13854h.f13809g);
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f13854h.c();
    }

    /* access modifiers changed from: package-private */
    public boolean m() {
        return false;
    }
}
