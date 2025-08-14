package i9;

import j9.a;
import j9.c;
import j9.d;

public abstract class b implements c<j9.b> {

    /* renamed from: a  reason: collision with root package name */
    private final String f18532a;

    /* renamed from: b  reason: collision with root package name */
    private j9.b f18533b;

    /* renamed from: c  reason: collision with root package name */
    private d f18534c;

    protected b(String str) {
        this.f18532a = str;
    }

    public j9.b a() {
        return this.f18533b;
    }

    public void b(a aVar) {
        this.f18534c.b(aVar);
    }

    public void c(a aVar) {
        u7.c cVar = u7.c.f17176a;
        String str = this.f18532a;
        cVar.a(str, a().toString() + " <-<- " + aVar.toString());
        aVar.a(a());
    }

    public void d(Runnable runnable) {
        this.f18534c.a(runnable);
    }

    public void e(j9.b bVar) {
        this.f18533b.a();
        u7.c cVar = u7.c.f17176a;
        String str = this.f18532a;
        cVar.a(str, this.f18533b + " -> " + bVar);
        this.f18533b = bVar;
        bVar.b();
    }

    public void f(j9.b bVar, a aVar) {
        e(bVar);
        c(aVar);
    }

    public String g() {
        return this.f18532a;
    }

    public void h(j9.b bVar) {
        this.f18533b = bVar;
    }

    public boolean i() {
        return this.f18534c.isInitialized();
    }

    public Runnable j(a aVar, long j10) {
        return this.f18534c.c(aVar, j10);
    }

    public void k(d dVar) {
        this.f18534c = dVar;
    }

    public void l() {
        this.f18534c.shutdown();
    }
}
