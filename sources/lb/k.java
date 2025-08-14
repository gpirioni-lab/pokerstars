package lb;

import android.text.TextUtils;
import b7.b;
import b7.d;
import b7.n;
import b7.o;
import com.liveperson.infra.i;
import f7.h;
import gb.f3;
import gb.z3;
import h7.g;
import org.json.JSONException;
import org.json.JSONObject;
import s9.c0;
import sa.j0;
import u7.c;

public class k extends b<o.a, k> {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final j0 f26532d;

    /* renamed from: e  reason: collision with root package name */
    private final String f26533e;

    /* renamed from: f  reason: collision with root package name */
    private final String f26534f;

    /* renamed from: g  reason: collision with root package name */
    private String f26535g = "";

    /* renamed from: h  reason: collision with root package name */
    private h f26536h = h.NORMAL;

    /* renamed from: i  reason: collision with root package name */
    private String f26537i;

    /* renamed from: j  reason: collision with root package name */
    private String f26538j;

    /* renamed from: k  reason: collision with root package name */
    private String f26539k;

    class a extends x8.a<o.a, k> {

        /* renamed from: lb.k$a$a  reason: collision with other inner class name */
        class C0389a extends x8.a<n, k> {
            C0389a() {
            }

            public String a() {
                return "StringResponse";
            }

            /* access modifiers changed from: protected */
            /* renamed from: i */
            public boolean f(n nVar) {
                c cVar = c.f17176a;
                cVar.i("NewConversationRequest", "Received String response (" + nVar.f18334a + ").");
                if (nVar.f18334a < 400) {
                    return false;
                }
                if (k.this.f26532d.P().f()) {
                    r7.a aVar = r7.a.ERR_000000AD;
                    cVar.d("NewConversationRequest", aVar, "Bad response (" + nVar.f18334a + ") for newConversationRequest, Changing all messages of this conversation to error state\nString response: " + cVar.m(nVar));
                    k.this.p();
                    return true;
                } else if (nVar.a().contains("already has open conversation")) {
                    cVar.d("NewConversationRequest", r7.a.ERR_000000AD, "Bad response (" + nVar.f18334a + ") for newConversationRequest. Offline messaging. Leaving all messages of this conversation with pending state\nString response: " + cVar.m(nVar));
                    return true;
                } else {
                    r7.a aVar2 = r7.a.ERR_000000AD;
                    cVar.d("NewConversationRequest", aVar2, "Bad response (" + nVar.f18334a + ") for newConversationRequest, Changing all messages of this conversation to error state\nString response: " + cVar.m(nVar));
                    k.this.p();
                    return true;
                }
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
            return "cm.RequestConversationResponse";
        }

        public x8.a c(String str) {
            x8.a d10 = d(str);
            return d10 != null ? d10 : this;
        }

        /* access modifiers changed from: protected */
        public x8.a d(String str) {
            if (TextUtils.equals(str, "StringResponse")) {
                return new C0389a();
            }
            return super.d(str);
        }

        /* access modifiers changed from: protected */
        public void e() {
            super.e();
            if (k.this.q()) {
                c cVar = c.f17176a;
                r7.a aVar = r7.a.ERR_000000AC;
                cVar.d("NewConversationRequest", aVar, k.this.f() + ": Request lost (socket closed) for newConversationRequest, Changing all messages of this conversation to error state");
                k.this.p();
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: i */
        public boolean f(o.a aVar) {
            String str = aVar.a().f17274a;
            int i10 = aVar.f18334a;
            if (i10 < 200 || i10 >= 300) {
                c cVar = c.f17176a;
                r7.a aVar2 = r7.a.ERR_000000AB;
                cVar.d("NewConversationRequest", aVar2, "Error, create conversation response code: " + aVar.f18334a);
                k.this.r(str, false, Integer.valueOf(aVar.f18334a), aVar.a().toString());
            } else {
                c cVar2 = c.f17176a;
                cVar2.a("NewConversationRequest", "Succeeded, create conversation response code: " + aVar.f18334a);
                k.this.r(str, true, (Integer) null, (String) null);
            }
            return true;
        }

        /* access modifiers changed from: protected */
        /* renamed from: j */
        public o.a h(JSONObject jSONObject) throws JSONException {
            return new o.a(jSONObject);
        }
    }

    public k(j0 j0Var, String str, String str2, String str3, String str4) {
        super(j0Var.f28011b.g(str2));
        this.f26532d = j0Var;
        this.f26533e = str2;
        this.f26534f = str;
        this.f26537i = str3;
        this.f26538j = str4;
    }

    /* access modifiers changed from: private */
    public void p() {
        f3 f3Var = new f3();
        f3Var.f25610f = f();
        f3Var.f25605a = this.f26537i;
        f3Var.f25606b = this.f26533e;
        f3Var.f25607c = this.f26534f;
        this.f26532d.f28013d.O1(f3Var, false).c();
        this.f26532d.f28014e.K1(f3Var, false).c();
        this.f26532d.f28012c.c3(this.f26538j, z3.b.ERROR);
    }

    /* access modifiers changed from: private */
    public boolean q() {
        if (this.f26532d.f28013d.B0(this.f26534f) == null || !this.f26532d.f28013d.B0(this.f26534f).c().equals(this.f26537i)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void r(String str, boolean z10, Integer num, String str2) {
        String str3 = null;
        if (num != null) {
            try {
                str3 = String.valueOf(num);
            } catch (Exception e10) {
                c cVar = c.f17176a;
                cVar.i("NewConversationRequest", "Failed to log new conversation event: " + e10);
                return;
            }
        }
        boolean z11 = z10;
        i.instance.getEventManagerService().k(str).h(this.f26533e, this.f26539k, z11, s7.a.CONVERSATION, str3, str2, this.f26532d.A());
        k7.a i10 = this.f26532d.f28011b.i(this.f26533e);
        if (i10 != null) {
            g.b.f11616c.e(i10.c(), c0.b().f(), z10, str, this.f26539k, str2);
            return;
        }
        c cVar2 = c.f17176a;
        cVar2.i("NewConversationRequest", "getLPAuthenticationParams: getLPAuthenticationParams returns null for brand with id: " + this.f26533e);
    }

    /* access modifiers changed from: protected */
    public String e() {
        com.liveperson.infra.b a10 = this.f26532d.E().a();
        c cVar = c.f17176a;
        cVar.a("NewConversationRequest", "getData: campaignInfo = " + a10);
        d dVar = new d(this.f26535g, this.f26536h, this.f26533e, "", a10);
        String c10 = dVar.c(f());
        this.f26539k = dVar.f17232g;
        k7.a i10 = this.f26532d.f28011b.i(this.f26533e);
        if (i10 != null) {
            g.b.f11616c.c(i10.c(), c0.b().f(), dVar.f17233h, dVar.f17234i, this.f26539k);
        } else {
            cVar.a("NewConversationRequest", "getLPAuthenticationParams: getLPAuthenticationParams returns null for brand with id: " + this.f26533e);
        }
        return c10;
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "NewConversationRequest";
    }

    /* access modifiers changed from: protected */
    public x8.a<o.a, k> h() {
        return new a();
    }
}
