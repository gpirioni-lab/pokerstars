package lb;

import androidx.annotation.Nullable;
import b7.b;
import b7.l;
import c7.f;
import com.liveperson.api.response.model.c;
import com.liveperson.api.response.model.h;
import gb.n3;
import o7.g;
import org.json.JSONException;
import org.json.JSONObject;
import sa.j0;

public class p extends b<l.b, p> {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final String f26554d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final String f26555e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f26556f;

    /* renamed from: g  reason: collision with root package name */
    private String f26557g;

    /* renamed from: h  reason: collision with root package name */
    protected f f26558h;

    /* renamed from: i  reason: collision with root package name */
    private l.c f26559i = l.c.ContentEvent;

    /* renamed from: j  reason: collision with root package name */
    private c f26560j = c.text_plain;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public j0 f26561k;

    /* renamed from: l  reason: collision with root package name */
    private h f26562l = null;

    class a extends x8.a<l.b, p> {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void k() {
            p.this.f26561k.P().D(p.this.f26561k.z(), p.this.p());
        }

        public String a() {
            return "ms.PublishEventResponse";
        }

        /* access modifiers changed from: protected */
        public void e() {
            super.e();
            u7.c cVar = u7.c.f17176a;
            cVar.i("SendMessageRequest", p.this.f() + ": Request lost (socket closed) for send message request.");
            g.b(new o(this));
            p.this.f26561k.f28012c.f25839n.d((int) p.this.f());
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public boolean f(l.b bVar) {
            int i10 = bVar.a().f17270b;
            u7.c cVar = u7.c.f17176a;
            cVar.i("SendMessageRequest", "Got send message response eventId = " + p.this.f26555e + ", with sequence = " + i10);
            p.this.f26561k.f28012c.v3(p.this.f26555e, (long) i10);
            p.this.f26561k.f28014e.Q1(p.this.f26556f, i10);
            p.this.f26561k.f28012c.f25839n.d((int) p.this.f());
            n3.B(p.this.f26561k, p.this.f26554d);
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: l */
        public l.b h(JSONObject jSONObject) throws JSONException {
            return new l.b(jSONObject);
        }
    }

    public p(j0 j0Var, String str, String str2, String str3, String str4, String str5) {
        super(j0Var.f28011b.g(str3));
        this.f26561k = j0Var;
        this.f26556f = str4;
        this.f26557g = str5;
        this.f26554d = str2;
        this.f26555e = str;
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new l(this.f26556f, this.f26557g, this.f26558h, this.f26559i, this.f26560j, this.f26555e, this.f26562l).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "SendMessageRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<l.b, p> h() {
        return new a();
    }

    public String p() {
        return this.f26555e;
    }

    public p q(c cVar) {
        this.f26560j = cVar;
        return this;
    }

    public p r(String str) {
        this.f26557g = str;
        return this;
    }

    public p s(String str) {
        this.f26556f = str;
        return this;
    }

    public void t(@Nullable h hVar) {
        String str;
        u7.c cVar = u7.c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setInfo: Adding DeliveryStatusUpdateInfo with metadata: ");
        if (hVar == null) {
            str = "null";
        } else {
            str = cVar.m(hVar.a());
        }
        sb2.append(str);
        cVar.a("SendMessageRequest", sb2.toString());
        this.f26562l = hVar;
    }

    public void u(String str) {
        this.f26558h = new c7.h(str);
    }
}
