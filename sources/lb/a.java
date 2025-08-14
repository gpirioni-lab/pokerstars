package lb;

import android.text.TextUtils;
import b7.b;
import b7.c;
import b7.n;
import org.json.JSONException;
import org.json.JSONObject;
import sa.j0;

public abstract class a extends b<c.a, a> {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public d7.c f26492d;

    /* renamed from: lb.a$a  reason: collision with other inner class name */
    class C0387a extends x8.a<c.a, a> {

        /* renamed from: lb.a$a$a  reason: collision with other inner class name */
        class C0388a extends x8.a<n, k> {
            C0388a() {
            }

            public String a() {
                return "StringResponse";
            }

            /* access modifiers changed from: protected */
            /* renamed from: i */
            public boolean f(n nVar) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("BaseGetUrlRequest", "Received String response (" + nVar.f18334a + ").");
                d7.c l10 = a.this.f26492d;
                l10.a("response code: " + nVar.f18334a + " error: " + nVar.a());
                return true;
            }

            /* access modifiers changed from: protected */
            /* renamed from: j */
            public n h(JSONObject jSONObject) throws JSONException {
                return new n(jSONObject);
            }
        }

        C0387a() {
        }

        public String a() {
            return ".ams.ms.BaseGenerateURL$Response";
        }

        public x8.a c(String str) {
            x8.a d10 = d(str);
            return d10 != null ? d10 : this;
        }

        /* access modifiers changed from: protected */
        public x8.a d(String str) {
            if (TextUtils.equals(str, "StringResponse")) {
                return new C0388a();
            }
            return super.d(str);
        }

        /* access modifiers changed from: protected */
        public void e() {
            super.e();
            String str = a.this.f() + ": Request lost (socket closed) for get url.";
            a.this.f26492d.a(str);
            u7.c.f17176a.i("BaseGetUrlRequest", str);
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(c.a aVar) {
            if (aVar.a().f18336a == null) {
                a.this.f26492d.a("No relative path returned!!");
                return true;
            }
            a.this.f26492d.b(aVar.a());
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public c.a h(JSONObject jSONObject) throws JSONException {
            return new c.a(jSONObject);
        }
    }

    public a(j0 j0Var, String str, d7.c cVar) {
        super(j0Var.f28011b.g(str));
        this.f26492d = cVar;
    }

    /* access modifiers changed from: protected */
    public x8.a<c.a, a> h() {
        return new C0387a();
    }
}
