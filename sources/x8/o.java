package x8;

import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import n8.i;
import u7.c;
import y8.b;

public class o {

    /* renamed from: e  reason: collision with root package name */
    private static volatile o f18918e;

    /* renamed from: a  reason: collision with root package name */
    private final Object f18919a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final h f18920b = new h();

    /* renamed from: c  reason: collision with root package name */
    private Map<String, n> f18921c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private a f18922d;

    public static class a {
        public n a(h hVar) {
            n nVar = new n(hVar);
            nVar.u();
            return nVar;
        }
    }

    private o() {
    }

    public static o c() {
        if (f18918e == null) {
            synchronized (o.class) {
                if (f18918e == null) {
                    f18918e = new o();
                }
            }
        }
        return f18918e;
    }

    private n d(b bVar) {
        if (bVar == null) {
            c.f17176a.d("SocketManager", r7.a.ERR_0000004A, "can't get SocketHandler with null request");
            return null;
        }
        c cVar = c.f17176a;
        cVar.a("SocketManager", "getSocketHandler req id " + bVar.f());
        a h10 = bVar.h();
        if (h10 != null) {
            cVar.a("SocketManager", "getResponseHandler for request " + bVar.f() + " is not null");
            h10.g(bVar);
            this.f18920b.f(bVar.f(), h10);
        }
        return g(bVar.i());
    }

    private void f(String str) {
        c.f17176a.a("SocketManager", "kill socket");
        synchronized (this.f18919a) {
            n nVar = this.f18921c.get(str);
            if (nVar != null) {
                nVar.o();
                nVar.p();
            }
        }
    }

    private n g(String str) {
        n nVar;
        if (this.f18922d == null) {
            this.f18922d = new a();
        }
        if (TextUtils.isEmpty(str)) {
            c.f17176a.d("SocketManager", r7.a.ERR_00000049, "Can't obtain socket! url is empty");
            return null;
        }
        synchronized (this.f18919a) {
            nVar = this.f18921c.get(str);
            if (nVar == null) {
                nVar = this.f18922d.a(this.f18920b);
                this.f18921c.put(str, nVar);
            }
        }
        return nVar;
    }

    public void a(i iVar) {
        if (TextUtils.isEmpty(iVar.d())) {
            c.f17176a.d("SocketManager", r7.a.ERR_00000047, "Can't connect to empty url");
            return;
        }
        c.f17176a.i("SocketManager", "connecting to socket");
        n g10 = g(iVar.d());
        if (g10 != null) {
            g10.n(iVar);
        }
    }

    public void b(String str) {
        c cVar = c.f17176a;
        cVar.a("SocketManager", "disconnect " + str);
        synchronized (this.f18919a) {
            n nVar = this.f18921c.get(str);
            if (nVar != null) {
                nVar.o();
            }
        }
    }

    public p e(String str) {
        synchronized (this.f18919a) {
            n nVar = this.f18921c.get(str);
            if (nVar == null) {
                p pVar = p.INIT;
                return pVar;
            }
            q r10 = nVar.r();
            if (r10 == null) {
                p pVar2 = p.INIT;
                return pVar2;
            }
            p c10 = r10.c();
            return c10;
        }
    }

    @VisibleForTesting
    public void h(c cVar) {
        this.f18920b.e(cVar);
    }

    public void i(String str, b bVar) {
        n g10 = g(str);
        if (g10 != null) {
            g10.r().d(bVar);
        }
    }

    public void j(b bVar) {
        n d10 = d(bVar);
        if (d10 != null) {
            c cVar = c.f17176a;
            cVar.i("SocketManager", "Sending request " + bVar.g());
            d10.C(bVar.e());
        }
    }

    public void k(b bVar) {
        n d10 = d(bVar);
        if (d10 != null) {
            d10.D();
        }
    }

    public void l() {
        c.f17176a.i("SocketManager", "Shutting down all");
        for (String f10 : this.f18921c.keySet()) {
            f(f10);
        }
        this.f18921c.clear();
        this.f18920b.g();
        f18918e = null;
    }

    public void m(String str, b bVar) {
        n nVar;
        synchronized (this.f18919a) {
            nVar = this.f18921c.get(str);
        }
        if (nVar != null) {
            nVar.r().f(bVar);
        }
    }
}
