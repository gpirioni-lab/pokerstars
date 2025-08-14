package kb;

import b7.b;
import b7.i;
import cb.f;
import org.json.JSONException;
import org.json.JSONObject;
import s9.e;
import u7.c;

public class a extends b<i.a, a> {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final String f26455d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public f f26456e;

    /* renamed from: kb.a$a  reason: collision with other inner class name */
    public class C0383a extends x8.a<i.a, a> {
        public C0383a() {
        }

        public String a() {
            return i.a.f17252c;
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(i.a aVar) {
            long currentTimeMillis = System.currentTimeMillis() - aVar.f17253b.f17254a;
            c cVar = c.f17176a;
            cVar.a("ClockRequest", "The clock diff is " + currentTimeMillis);
            a.this.f26456e.B(a.this.f26455d, currentTimeMillis);
            e.c(currentTimeMillis);
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public i.a h(JSONObject jSONObject) {
            try {
                return new i.a(jSONObject);
            } catch (JSONException e10) {
                c.f17176a.e("ClockRequest", r7.a.ERR_000000C3, "Error parsing get clock response", e10);
                return null;
            }
        }
    }

    public a(f fVar, String str, String str2) {
        super(str);
        this.f26455d = str2;
        this.f26456e = fVar;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new i().c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "ClockRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<i.a, a> h() {
        return new C0383a();
    }
}
