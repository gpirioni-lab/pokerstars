package cb;

import android.content.Context;
import android.content.Intent;
import com.liveperson.infra.o;
import gb.e;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import sa.j0;
import sa.z;
import u7.c;
import w7.b;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, e> f20685a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, String> f20686b;

    /* renamed from: c  reason: collision with root package name */
    protected j0 f20687c;

    /* renamed from: d  reason: collision with root package name */
    private o f20688d = null;

    private static class a implements h9.a {

        /* renamed from: a  reason: collision with root package name */
        private h9.a f20689a;

        /* renamed from: b  reason: collision with root package name */
        int f20690b;

        public a(int i10, h9.a aVar) {
            this.f20689a = aVar;
            this.f20690b = i10;
        }

        public void a() {
            int i10 = this.f20690b - 1;
            this.f20690b = i10;
            if (i10 == 0) {
                this.f20689a.a();
            }
        }
    }

    public f(j0 j0Var) {
        this.f20687c = j0Var;
        this.f20685a = new HashMap();
        this.f20686b = new HashMap();
    }

    private void G() {
        if (this.f20688d != null) {
            c.f17176a.a("ConnectionsController", "Unregistering Connection Receiver");
            this.f20688d.f();
            this.f20688d = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Context context, Intent intent) {
        c cVar = c.f17176a;
        cVar.a("ConnectionsController", "-----Broadcast----- " + intent.getAction());
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if (action.equals("CONNECTION_CONNECTED")) {
            x();
        } else if (action.equals("CONNECTION_DISCONNECTED")) {
            for (String v10 : this.f20685a.keySet()) {
                v(v10);
            }
            s8.c.c();
        }
    }

    private void u(String str) {
        e i10 = i(str);
        if (i10 != null) {
            i10.D();
        }
    }

    private void v(String str) {
        e i10 = i(str);
        if (i10 != null) {
            i10.E();
        }
    }

    private void x() {
        for (String u10 : this.f20685a.keySet()) {
            u(u10);
        }
    }

    public void A(String str) {
        e i10 = i(str);
        if (i10 != null) {
            i10.Q();
        }
    }

    public void B(String str, long j10) {
        e i10 = i(str);
        if (i10 != null) {
            i10.S(j10);
        }
    }

    public void C(String str, boolean z10) {
        e i10 = i(str);
        if (i10 != null) {
            i10.T(z10);
        }
    }

    public void D(String str, long j10) {
        e i10 = i(this.f20686b.get(str));
        if (i10 != null) {
            i10.V(j10);
        }
    }

    public void E(String str, String str2) {
        Iterator<Map.Entry<String, String>> it = this.f20686b.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().equals(str)) {
                it.remove();
            }
        }
        this.f20686b.put(str2, str);
    }

    public void F(h9.a aVar) {
        G();
        Collection<e> values = this.f20685a.values();
        int size = values.size();
        if (size > 0) {
            a aVar2 = new a(size, aVar);
            for (e X : values) {
                X.X(aVar2);
            }
            return;
        }
        aVar.a();
    }

    public void b(String str) {
        if (i(str) == null) {
            c cVar = c.f17176a;
            cVar.i("ConnectionsController", "Adding new AmsConnection: " + str);
            this.f20685a.put(str, new e(this.f20687c, str));
            return;
        }
        i(str).q();
    }

    public void c() {
        this.f20686b.clear();
        this.f20685a.clear();
    }

    public void d(String str) {
        b.e().m("KEY_PREF_LAST_UPDATE_TIME", str, 0);
    }

    public void e(String str) {
        f(str, false);
    }

    public void f(String str, boolean z10) {
        e i10 = i(str);
        if (i10 != null) {
            i10.Y(z10);
        }
    }

    public String g(String str) {
        return this.f20686b.get(str);
    }

    public long h(String str) {
        e i10 = i(str);
        if (i10 == null) {
            return 0;
        }
        return i10.n();
    }

    public e i(String str) {
        return this.f20685a.get(str);
    }

    public long j(String str) {
        e i10 = i(str);
        if (i10 == null) {
            return 0;
        }
        return i10.o();
    }

    public void k() {
        if (this.f20688d == null) {
            c.f17176a.a("ConnectionsController", "Registering Connection Receiver");
            this.f20688d = new o.b().b("CONNECTION_CONNECTED").b("CONNECTION_DISCONNECTED").c(new e(this));
        }
    }

    public boolean l(String str) {
        e i10 = i(str);
        if (i10 == null || !i10.u()) {
            return false;
        }
        return true;
    }

    public boolean m(String str) {
        e i10 = i(str);
        if (i10 == null) {
            return false;
        }
        return i10.v();
    }

    public boolean n(String str) {
        String str2 = this.f20686b.get(str);
        e i10 = i(str2);
        boolean Q0 = this.f20687c.f28013d.Q0(str2);
        if (i10 == null || (!i10.w() && !Q0)) {
            return false;
        }
        return true;
    }

    public boolean o(String str) {
        e i10 = i(str);
        if (i10 == null || !i10.x()) {
            return false;
        }
        return true;
    }

    public boolean p(String str) {
        e i10 = i(str);
        if (i10 == null || !i10.y()) {
            return false;
        }
        return true;
    }

    public boolean q(String str) {
        e i10 = i(str);
        if (i10 == null || !i10.z()) {
            return false;
        }
        return true;
    }

    public void s(String str, long j10) {
        e i10 = i(str);
        if (i10 != null) {
            i10.B(j10);
        }
    }

    public void t(String str) {
        e i10 = i(str);
        if (i10 != null) {
            i10.C();
        }
    }

    public void w(String str, z zVar, Throwable th2) {
        e i10 = i(str);
        if (i10 != null) {
            i10.J(zVar, th2);
        }
    }

    public e.f y(String str) {
        e i10 = i(str);
        if (i10 == null) {
            return null;
        }
        return i10.N();
    }

    public void z(String str) {
        e i10 = i(str);
        if (i10 != null) {
            i10.P();
        }
    }
}
