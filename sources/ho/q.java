package ho;

import ko.r;
import ko.u;
import mo.a;
import mo.c;
import mo.h;

public class q extends a {

    /* renamed from: a  reason: collision with root package name */
    private final r f41927a = new r();

    /* renamed from: b  reason: collision with root package name */
    private int f41928b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f41929c;

    public q(int i10) {
        this.f41928b = i10;
    }

    public boolean a() {
        return true;
    }

    public c b(h hVar) {
        boolean z10;
        if (hVar.a()) {
            if (this.f41927a.c() == null) {
                return c.d();
            }
            ko.a e10 = hVar.f().e();
            if ((e10 instanceof u) || (e10 instanceof r)) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f41929c = z10;
            return c.b(hVar.e());
        } else if (hVar.d() >= this.f41928b) {
            return c.a(hVar.c() + this.f41928b);
        } else {
            return c.d();
        }
    }

    public ko.a e() {
        return this.f41927a;
    }

    public boolean h(ko.a aVar) {
        if (!this.f41929c) {
            return true;
        }
        ko.a m10 = this.f41927a.f();
        if (!(m10 instanceof ko.q)) {
            return true;
        }
        ((ko.q) m10).o(false);
        return true;
    }
}
