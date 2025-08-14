package ho;

import java.util.List;
import ko.p;
import ko.u;
import mo.a;
import mo.c;
import mo.h;

public class r extends a {

    /* renamed from: a  reason: collision with root package name */
    private final u f41930a = new u();

    /* renamed from: b  reason: collision with root package name */
    private o f41931b = new o();

    public c b(h hVar) {
        if (!hVar.a()) {
            return c.b(hVar.getIndex());
        }
        return c.d();
    }

    public void c(lo.a aVar) {
        CharSequence d10 = this.f41931b.d();
        if (d10.length() > 0) {
            aVar.a(d10.toString(), this.f41930a);
        }
    }

    public boolean d() {
        return true;
    }

    public ko.a e() {
        return this.f41930a;
    }

    public void f(CharSequence charSequence) {
        this.f41931b.f(charSequence);
    }

    public void g() {
        if (this.f41931b.d().length() == 0) {
            this.f41930a.l();
        }
    }

    public CharSequence i() {
        return this.f41931b.d();
    }

    public List<p> j() {
        return this.f41931b.c();
    }
}
