package gb;

import android.os.Bundle;
import android.text.TextUtils;
import com.liveperson.infra.i;
import db.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import k7.a;
import n7.e;
import s9.a0;
import s9.m;
import w7.b;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private b f25491a = b.e();

    /* renamed from: b  reason: collision with root package name */
    private g f25492b;

    /* renamed from: c  reason: collision with root package name */
    private String f25493c;

    /* renamed from: d  reason: collision with root package name */
    private a f25494d;

    /* renamed from: e  reason: collision with root package name */
    private String f25495e;

    /* renamed from: f  reason: collision with root package name */
    private w7.a f25496f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f25497g;

    public c(String str) {
        this.f25493c = str;
        this.f25496f = i.instance.getConsumerManager();
        String i10 = this.f25491a.i("account_connector_id_enc", this.f25493c, (String) null);
        if (!TextUtils.isEmpty(i10)) {
            this.f25495e = e.a(m.VERSION_1, i10);
        }
        this.f25492b = new db.b(this.f25493c);
        if (this.f25496f.f() != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsAccount", "restoring mOriginalConsumerId = " + cVar.m(this.f25496f.f().e()) + ", mConnectorId = " + cVar.m(this.f25495e));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("restoring data: mToken = ");
            sb2.append(cVar.m(this.f25496f.f().d()));
            cVar.a("AmsAccount", sb2.toString());
        }
    }

    public String a() {
        return this.f25491a.i("KEY_AUTH_CONNECTOR_ID", this.f25493c, (String) null);
    }

    public List<String> b() {
        a c10;
        a aVar = this.f25494d;
        if (aVar != null) {
            return aVar.d();
        }
        if (this.f25496f.f() == null || (c10 = this.f25496f.f().c()) == null) {
            return new ArrayList();
        }
        return c10.d();
    }

    public g c() {
        return this.f25492b;
    }

    public String d() {
        return this.f25495e;
    }

    public a e() {
        return this.f25494d;
    }

    public String f(String str) {
        if (!this.f25492b.b()) {
            return null;
        }
        return this.f25492b.i(str);
    }

    public String g() {
        return this.f25496f.f() != null ? this.f25496f.f().d() : "";
    }

    public boolean h() {
        return this.f25496f.n();
    }

    public boolean i() {
        a aVar = this.f25494d;
        return aVar != null && aVar.j();
    }

    public boolean j() {
        return this.f25492b.a();
    }

    public boolean k() {
        return !this.f25492b.b();
    }

    public boolean l() {
        if (e().c() == k7.b.UN_AUTH) {
            return true;
        }
        return false;
    }

    public boolean m() {
        return this.f25497g;
    }

    public void n() {
        w7.a aVar = this.f25496f;
        if (aVar != null) {
            aVar.p();
        } else {
            u7.c.f17176a.p("AmsAccount", "resetConsumerAuthState: Consumer manager is not initialized");
        }
    }

    public void o() {
        Bundle bundle = new Bundle();
        bundle.putString("BROADCAST_KEY_BRAND_ID", this.f25493c);
        a0.b("BROADCAST_KEY_AUTH_COMPLETED_ACTION", bundle);
    }

    public boolean p(HashMap<String, String> hashMap) {
        return this.f25492b.j(hashMap);
    }

    public void q(String str) {
        this.f25495e = str;
        this.f25491a.n("account_connector_id_enc", this.f25493c, e.b(m.VERSION_1, str));
    }

    public void r(a aVar) {
        this.f25494d = aVar;
        s(aVar.i());
    }

    public void s(boolean z10) {
        k7.b h10;
        if (!z10 || (h10 = this.f25496f.h(this.f25493c)) == null || !h10.equals(k7.b.UN_AUTH)) {
            this.f25497g = false;
        } else {
            this.f25497g = true;
        }
    }
}
