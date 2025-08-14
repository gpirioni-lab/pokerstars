package b7;

import android.text.TextUtils;
import b7.h;
import lb.k;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class g extends b<h.a, g> {

    /* renamed from: d  reason: collision with root package name */
    private String f17238d;

    /* renamed from: e  reason: collision with root package name */
    private String f17239e;

    /* renamed from: f  reason: collision with root package name */
    private String f17240f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public com.liveperson.infra.g<Object, Throwable> f17241g;

    class a extends x8.a<h.a, g> {

        /* renamed from: b7.g$a$a  reason: collision with other inner class name */
        class C0245a extends x8.a<n, k> {
            C0245a() {
            }

            public String a() {
                return "StringResponse";
            }

            /* access modifiers changed from: protected */
            /* renamed from: i */
            public boolean f(n nVar) {
                c cVar = c.f17176a;
                cVar.a("GenerateUploadTokenRequest", "Received String response (" + nVar.f18334a + ").");
                if (nVar.f18334a <= 201) {
                    return false;
                }
                cVar.p("GenerateUploadTokenRequest", "Received bad response (" + nVar.f18334a + ").");
                g.this.f17241g.onError(new Exception());
                return true;
            }

            /* access modifiers changed from: protected */
            /* renamed from: j */
            public n h(JSONObject jSONObject) throws JSONException {
                return new n(jSONObject);
            }
        }

        a() {
        }

        public String a() {
            return h.a.f17247c;
        }

        public x8.a c(String str) {
            x8.a d10 = d(str);
            return d10 != null ? d10 : this;
        }

        /* access modifiers changed from: protected */
        public x8.a d(String str) {
            if (TextUtils.equals(str, "StringResponse")) {
                return new C0245a();
            }
            return super.d(str);
        }

        /* access modifiers changed from: protected */
        public void e() {
            super.e();
            c.f17176a.a("GenerateUploadTokenRequest", "Giving up - socket closed");
            g.this.f17241g.onError(new Exception());
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(h.a aVar) {
            c cVar = c.f17176a;
            cVar.a("GenerateUploadTokenRequest", "Got resolve response: " + cVar.m(aVar.a()));
            g.this.f17241g.onSuccess(aVar.a());
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public h.a h(JSONObject jSONObject) throws JSONException {
            c cVar = c.f17176a;
            cVar.a("GenerateUploadTokenRequest", "Got resolve response: " + jSONObject.optString("code"));
            if (jSONObject.optString("code").equalsIgnoreCase("200")) {
                return new h.a(jSONObject);
            }
            return null;
        }
    }

    public g(String str, String str2, String str3, String str4) {
        super(str);
        this.f17238d = str2;
        this.f17239e = str3;
        this.f17240f = str4;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new h(this.f17238d, this.f17239e, this.f17240f).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "GenerateUploadTokenRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<h.a, g> h() {
        return new a();
    }

    public void m(com.liveperson.infra.g<Object, Throwable> gVar) {
        this.f17241g = gVar;
    }
}
