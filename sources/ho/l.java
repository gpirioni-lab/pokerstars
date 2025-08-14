package ho;

import java.util.ArrayList;
import java.util.List;
import jo.d;
import ko.n;
import ko.u;
import mo.b;
import mo.c;
import mo.f;
import mo.g;
import mo.h;

public class l extends mo.a {

    /* renamed from: a  reason: collision with root package name */
    private final n f41883a = new n();

    /* renamed from: b  reason: collision with root package name */
    private final List<CharSequence> f41884b = new ArrayList();

    public static class a extends b {
        public f a(h hVar, g gVar) {
            if (hVar.d() < d.f42438a || hVar.a() || (hVar.f().e() instanceof u)) {
                return f.c();
            }
            return f.d(new l()).a(hVar.c() + d.f42438a);
        }
    }

    public c b(h hVar) {
        if (hVar.d() >= d.f42438a) {
            return c.a(hVar.c() + d.f42438a);
        }
        if (hVar.a()) {
            return c.b(hVar.e());
        }
        return c.d();
    }

    public ko.a e() {
        return this.f41883a;
    }

    public void f(CharSequence charSequence) {
        this.f41884b.add(charSequence);
    }

    public void g() {
        int size = this.f41884b.size() - 1;
        while (size >= 0 && d.f(this.f41884b.get(size))) {
            size--;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < size + 1; i10++) {
            sb2.append(this.f41884b.get(i10));
            sb2.append(10);
        }
        this.f41883a.o(sb2.toString());
    }
}
