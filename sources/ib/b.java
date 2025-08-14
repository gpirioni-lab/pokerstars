package ib;

import android.text.TextUtils;
import com.liveperson.api.response.model.q;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import gb.a4;
import gb.o3;
import sa.j0;
import z8.f;

public class b implements c {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final j0 f26114a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f26115b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f26116c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f26117d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f26118e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public g<a4, Exception> f26119f;

    class a implements g<String, Exception> {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(a4 a4Var, o3 o3Var) {
            if (o3Var != null && TextUtils.equals(o3Var.a(), b.this.f26116c)) {
                u7.c.f17176a.a("AgentProfileRequest", "onResult: Calling agent details callback");
                b.this.f26114a.u0(a4Var, o3Var.v());
            }
            u7.c cVar = u7.c.f17176a;
            cVar.a("AgentProfileRequest", "got agent details (" + b.this.f26116c + ") related to dialog ID: " + b.this.f26117d);
            if (b.this.f26118e) {
                cVar.a("AgentProfileRequest", "Updating ui with agent details! ");
                b.this.f26114a.f28012c.a3(b.this.f26117d);
            }
        }

        /* renamed from: c */
        public void onError(Exception exc) {
            u7.c.f17176a.e("AgentProfileRequest", r7.a.ERR_000000C6, "JSONException", exc);
            if (b.this.f26119f != null) {
                b.this.f26119f.onError(exc);
            }
        }

        /* renamed from: d */
        public void onSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("AgentProfileRequest", "onSuccess with agent details " + str);
                b.this.h();
                gb.a aVar = new gb.a(str);
                a4 a4Var = new a4(aVar.c(), aVar.d(), q.b.AGENT);
                a4Var.v(aVar.e());
                a4Var.E(b.this.f26115b);
                a4Var.p(aVar.b());
                a4Var.w(b.this.f26116c);
                a4Var.n(aVar.f());
                a4Var.q(aVar.a());
                b.this.f26114a.f28012c.J2(a4Var);
                b.this.f26114a.f28015f.l0(a4Var);
                if (b.this.f26119f != null) {
                    b.this.f26119f.onSuccess(a4Var);
                }
                if (TextUtils.isEmpty(b.this.f26117d)) {
                    cVar.a("AgentProfileRequest", "onResult: updating agent details. without conversation id.");
                } else {
                    b.this.f26114a.f28014e.n1(b.this.f26117d).g(new a(this, a4Var)).c();
                }
            } else if (b.this.f26119f != null) {
                b.this.f26119f.onError(new Exception("Empty response"));
            }
        }
    }

    public b(j0 j0Var, String str, String str2, String str3, boolean z10) {
        this.f26115b = str;
        this.f26116c = str2;
        this.f26117d = str3;
        this.f26118e = z10;
        this.f26114a = j0Var;
    }

    /* access modifiers changed from: private */
    public void h() {
        if (!TextUtils.isEmpty(this.f26117d)) {
            this.f26114a.f28014e.v1(this.f26117d);
        }
    }

    private void i() {
        if (!TextUtils.isEmpty(this.f26117d)) {
            this.f26114a.f28014e.m0(this.f26117d);
        }
    }

    public void execute() {
        String j10 = this.f26114a.f28011b.j(this.f26115b, "acCdnDomain");
        if (!TextUtils.isEmpty(j10)) {
            String format = String.format("https://%s/api/account/%s/configuration/le-users/users/%s", new Object[]{j10, this.f26115b, this.f26116c});
            u7.c cVar = u7.c.f17176a;
            cVar.a("AgentProfileRequest", "Getting agent details url " + format);
            v8.a aVar = new v8.a(format, f.ACCDN_USER_DETAILS_REQ);
            aVar.p(30000);
            aVar.n(new a());
            s8.c.d(aVar);
            i();
        }
    }

    public b j(g<a4, Exception> gVar) {
        this.f26119f = gVar;
        return this;
    }
}
