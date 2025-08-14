package ho;

import jo.d;
import ko.b;
import mo.f;
import mo.g;
import mo.h;

public class c extends mo.a {

    /* renamed from: a  reason: collision with root package name */
    private final b f41834a = new b();

    public static class a extends mo.b {
        public f a(h hVar, g gVar) {
            int e10 = hVar.e();
            if (!c.k(hVar, e10)) {
                return f.c();
            }
            int c10 = hVar.c() + hVar.d() + 1;
            if (d.i(hVar.b(), e10 + 1)) {
                c10++;
            }
            return f.d(new c()).a(c10);
        }
    }

    /* access modifiers changed from: private */
    public static boolean k(h hVar, int i10) {
        CharSequence b10 = hVar.b();
        if (hVar.d() >= d.f42438a || i10 >= b10.length() || b10.charAt(i10) != '>') {
            return false;
        }
        return true;
    }

    public boolean a() {
        return true;
    }

    public mo.c b(h hVar) {
        int e10 = hVar.e();
        if (!k(hVar, e10)) {
            return mo.c.d();
        }
        int c10 = hVar.c() + hVar.d() + 1;
        if (d.i(hVar.b(), e10 + 1)) {
            c10++;
        }
        return mo.c.a(c10);
    }

    public boolean h(ko.a aVar) {
        return true;
    }

    /* renamed from: j */
    public b e() {
        return this.f41834a;
    }
}
