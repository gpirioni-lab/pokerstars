package lb;

import b7.b;
import b7.n;
import b7.r;
import f7.d;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class e extends b<n, e> {

    /* renamed from: d  reason: collision with root package name */
    private String f26509d;

    /* renamed from: e  reason: collision with root package name */
    private int f26510e;

    /* renamed from: f  reason: collision with root package name */
    private int f26511f;

    /* renamed from: g  reason: collision with root package name */
    private d f26512g;

    class a extends x8.a<n, e> {
        a() {
        }

        public String a() {
            return "StringResponse";
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(n nVar) {
            c cVar = c.f17176a;
            cVar.a("CsatRequest", "Got resolve response: " + nVar.a());
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public n h(JSONObject jSONObject) throws JSONException {
            return new n(jSONObject);
        }
    }

    public e(String str, String str2, int i10, int i11) {
        super(str);
        this.f26509d = str2;
        this.f26510e = i10;
        this.f26511f = i11;
        if (i10 > 0 && i11 > 0) {
            this.f26512g = d.FILLED;
        } else if (i10 == -1 && i11 == -1) {
            this.f26512g = d.SKIPPED;
        } else {
            this.f26512g = d.PARTIALLY_FILLED;
        }
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new r(this.f26509d, "CSATRate", this.f26510e, this.f26511f, this.f26512g).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "CsatRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<n, e> h() {
        return new a();
    }
}
