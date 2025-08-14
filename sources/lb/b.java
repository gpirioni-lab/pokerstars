package lb;

import b7.n;
import b7.r;
import f7.h;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class b extends b7.b<n, b> {

    /* renamed from: d  reason: collision with root package name */
    private String f26495d;

    /* renamed from: e  reason: collision with root package name */
    private h f26496e;

    /* renamed from: f  reason: collision with root package name */
    private int f26497f;

    class a extends x8.a<n, b> {
        a() {
        }

        public String a() {
            return "StringResponse";
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(n nVar) {
            c cVar = c.f17176a;
            cVar.a("ChangeConversationTTRRequest", "Got change ttr response: " + nVar.a());
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public n h(JSONObject jSONObject) throws JSONException {
            return new n(jSONObject);
        }
    }

    public b(String str, String str2, h hVar, int i10) {
        super(str);
        this.f26495d = str2;
        this.f26496e = hVar;
        this.f26497f = i10;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new r(this.f26495d, "TTRField", this.f26496e, this.f26497f).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "ChangeConversationTTRRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<n, b> h() {
        return new a();
    }
}
