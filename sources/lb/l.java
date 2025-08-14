package lb;

import b7.b;
import b7.n;
import b7.r;
import com.liveperson.infra.g;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class l extends b<n, l> {

    /* renamed from: d  reason: collision with root package name */
    private String f26542d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public g<String, Throwable> f26543e;

    class a extends x8.a<n, l> {
        a() {
        }

        public String a() {
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(n nVar) {
            if (nVar.f18334a > 201) {
                c cVar = c.f17176a;
                cVar.p("ResolveConversationRequest", "Received bad response (" + nVar.f18334a + ").");
                if (l.this.f26543e != null) {
                    g l10 = l.this.f26543e;
                    l10.onError(new Exception("Failed to resolve conversation, response: " + nVar));
                }
            } else if (l.this.f26543e != null) {
                l.this.f26543e.onSuccess(nVar.a());
            }
            c cVar2 = c.f17176a;
            cVar2.a("ResolveConversationRequest", "Got resolve conversation response: " + nVar);
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public n h(JSONObject jSONObject) throws JSONException {
            return new n(jSONObject);
        }
    }

    public l(String str, String str2) {
        super(str);
        this.f26542d = str2;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new r(this.f26542d, r.d(), f7.c.CLOSE).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "ResolveConversationRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<n, l> h() {
        return new a();
    }

    public void m(g<String, Throwable> gVar) {
        this.f26543e = gVar;
    }
}
