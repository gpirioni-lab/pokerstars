package lb;

import android.text.TextUtils;
import b7.b;
import b7.p;
import cb.f;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class q extends b<p.a, q> {

    /* renamed from: d  reason: collision with root package name */
    private String f26564d;

    /* renamed from: e  reason: collision with root package name */
    private long f26565e = -1;

    /* renamed from: f  reason: collision with root package name */
    private long f26566f;

    /* renamed from: g  reason: collision with root package name */
    private String[] f26567g = {""};
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public String f26568h;

    /* renamed from: i  reason: collision with root package name */
    private int f26569i = 0;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public f f26570j;

    class a extends x8.a<p.a, q> {
        a() {
        }

        public String a() {
            return "cqm.SubscribeExConversationsResponse";
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(p.a aVar) {
            String str = ((p.a.C0249a) aVar.a()).f17283a;
            if (TextUtils.isEmpty(str)) {
                c.f17176a.p("SubscribeExConversationsRequest", "No subscription Id! can't get updates!");
                return true;
            }
            q.this.f26570j.E(q.this.f26568h, str);
            q.this.f26570j.C(q.this.f26568h, true);
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public p.a h(JSONObject jSONObject) throws JSONException {
            return new p.a(jSONObject);
        }
    }

    public q(f fVar, long j10, String str, String str2, String str3) {
        super(str2);
        this.f26570j = fVar;
        this.f26566f = j10;
        this.f26568h = str;
        this.f26564d = str3;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new p(this.f26564d, this.f26565e, this.f26566f, this.f26567g, this.f26568h, this.f26569i, new String[]{f7.c.OPEN.name(), f7.c.CLOSE.name(), f7.c.LOCKED.name()}).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "SubscribeExConversationsRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<p.a, q> h() {
        return new a();
    }
}
