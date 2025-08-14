package bb;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sa.q0;

public abstract class c extends f {

    /* renamed from: c  reason: collision with root package name */
    protected static Map<c, q0> f20438c = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    protected b f20439b;

    public /* bridge */ /* synthetic */ void a(c cVar) {
        super.a(cVar);
    }

    public /* bridge */ /* synthetic */ void b(String str) {
        super.b(str);
    }

    public b c() {
        return this.f20439b;
    }

    public abstract String d();

    public boolean e() {
        return false;
    }

    public void f() {
        f20438c.clear();
    }

    public f g(b bVar) {
        this.f20439b = bVar;
        return this;
    }

    public void h(boolean z10) {
        b bVar = this.f20439b;
        if (bVar != null) {
            bVar.d(z10);
        }
    }
}
