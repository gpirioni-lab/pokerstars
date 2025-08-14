package i9;

import j9.b;
import j9.c;
import j9.d;
import s9.k;

public class f implements d {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f18535a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final c<b> f18536b;

    /* renamed from: c  reason: collision with root package name */
    private k f18537c;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final j9.a f18538a;

        a(j9.a aVar) {
            this.f18538a = aVar;
        }

        public void run() {
            u7.c cVar = u7.c.f17176a;
            String d10 = f.this.f18535a;
            cVar.a(d10, f.this.f18536b.a().toString() + " <-<- " + this.f18538a.toString());
            this.f18538a.a(f.this.f18536b.a());
        }
    }

    public f(String str, c<b> cVar) {
        this.f18535a = str;
        this.f18536b = cVar;
        this.f18537c = new k(str);
    }

    private boolean f() {
        if (this.f18537c.isAlive()) {
            return false;
        }
        u7.c.f17176a.p(this.f18535a, "State Machine DispatchQueue is dead.");
        return true;
    }

    public void a(Runnable runnable) {
        if (!f()) {
            this.f18537c.m(runnable);
        }
    }

    public void b(j9.a aVar) {
        if (!f()) {
            this.f18537c.j(new a(aVar));
        }
    }

    public Runnable c(j9.a aVar, long j10) {
        if (f()) {
            return null;
        }
        a aVar2 = new a(aVar);
        this.f18537c.k(aVar2, j10);
        return aVar2;
    }

    public boolean isInitialized() {
        return !f();
    }

    public void shutdown() {
        this.f18537c.f();
    }
}
