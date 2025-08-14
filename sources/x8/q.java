package x8;

import java.util.ArrayList;
import java.util.List;
import u7.c;
import y8.b;

public class q {

    /* renamed from: a  reason: collision with root package name */
    private List<b> f18923a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private p f18924b = p.INIT;

    /* access modifiers changed from: package-private */
    public void a(String str, int i10) {
        c cVar = c.f17176a;
        cVar.a("SocketStateManager", "onDisconnected, reason " + str + " code " + i10);
        synchronized (this) {
            for (b onDisconnected : new ArrayList(this.f18923a)) {
                onDisconnected.onDisconnected(str, i10);
            }
        }
    }

    public void b() {
        c.f17176a.i("SocketStateManager", "dispose");
        synchronized (this) {
            this.f18923a.clear();
        }
    }

    public p c() {
        p pVar;
        c.f17176a.a("SocketStateManager", "getState");
        synchronized (this) {
            pVar = this.f18924b;
        }
        return pVar;
    }

    public void d(b bVar) {
        c cVar = c.f17176a;
        cVar.i("SocketStateManager", "register SocketStateListener " + bVar.hashCode());
        synchronized (this) {
            if (!this.f18923a.contains(bVar)) {
                this.f18923a.add(bVar);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e(p pVar) {
        synchronized (this) {
            if (this.f18924b == pVar) {
                c.f17176a.a("SocketStateManager", "Request state and current state are equal");
                return;
            }
            c cVar = c.f17176a;
            cVar.a("SocketStateManager", "new socket state " + pVar.name());
            this.f18924b = pVar;
            for (b bVar : new ArrayList(this.f18923a)) {
                c cVar2 = c.f17176a;
                cVar2.a("SocketStateManager", "Calling listener " + bVar.toString() + " new socket state " + pVar.name());
                bVar.a(this.f18924b);
            }
        }
    }

    public void f(b bVar) {
        c cVar = c.f17176a;
        cVar.i("SocketStateManager", "unregister SocketStateListener " + bVar.hashCode());
        synchronized (this) {
            this.f18923a.remove(bVar);
        }
    }
}
