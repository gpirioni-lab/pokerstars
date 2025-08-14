package lb;

import androidx.annotation.Nullable;
import b7.b;
import b7.n;
import b7.r;
import com.liveperson.infra.g;
import f7.f;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class d extends b<n, d> {

    /* renamed from: d  reason: collision with root package name */
    private final String f26504d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26505e;

    /* renamed from: f  reason: collision with root package name */
    private final String f26506f;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public g<Integer, Exception> f26507g;

    class a extends x8.a<n, d> {
        a() {
        }

        public String a() {
            return null;
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(n nVar) {
            int i10 = nVar.f18334a;
            if (i10 < 200 || i10 >= 300) {
                c cVar = c.f17176a;
                r7.a aVar = r7.a.ERR_000000C2;
                cVar.d("CloseDialogRequest", aVar, "Error, close dialog response code: " + nVar.f18334a);
                if (d.this.f26507g == null) {
                    return true;
                }
                d.this.f26507g.onError(new Exception(String.valueOf(nVar.f18334a)));
                return true;
            }
            c cVar2 = c.f17176a;
            cVar2.a("CloseDialogRequest", "Succeeded, close dialog response code: " + nVar.f18334a);
            if (d.this.f26507g == null) {
                return true;
            }
            d.this.f26507g.onSuccess(Integer.valueOf(nVar.f18334a));
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public n h(JSONObject jSONObject) throws JSONException {
            return new n(jSONObject);
        }
    }

    public d(String str, String str2, String str3, String str4) {
        super(str);
        this.f26504d = str3;
        this.f26505e = str2;
        this.f26506f = str4;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new r(this.f26505e, this.f26504d, "DialogChange", this.f26506f, f.CLOSE).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "CloseDialogRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<n, d> h() {
        return new a();
    }

    public void m(@Nullable g<Integer, Exception> gVar) {
        this.f26507g = gVar;
    }
}
