package q1;

import q1.f;

class g extends f {

    /* renamed from: m  reason: collision with root package name */
    public int f13815m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f13807e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f13807e = f.a.VERTICAL_DIMENSION;
        }
    }

    public void d(int i10) {
        if (!this.f13812j) {
            this.f13812j = true;
            this.f13809g = i10;
            for (d next : this.f13813k) {
                next.a(next);
            }
        }
    }
}
