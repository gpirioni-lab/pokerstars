package za;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liveperson.api.response.model.h;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import f7.f;
import gb.e3;
import gb.o3;
import gb.z3;
import hb.a;
import java.util.Set;
import lb.k;
import lb.p;
import mb.i;
import nb.d;
import o7.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.f0;
import s9.m;
import s9.v0;
import s9.z;
import sa.j0;
import x8.o;

public class k0 implements c {

    /* renamed from: a  reason: collision with root package name */
    protected final j0 f28981a;

    /* renamed from: b  reason: collision with root package name */
    protected String f28982b;

    /* renamed from: c  reason: collision with root package name */
    protected String f28983c;

    /* renamed from: d  reason: collision with root package name */
    protected f0 f28984d;

    /* renamed from: e  reason: collision with root package name */
    protected String f28985e;

    /* renamed from: f  reason: collision with root package name */
    protected String f28986f;

    /* renamed from: g  reason: collision with root package name */
    protected h f28987g;

    class a implements g<String, Throwable> {
        a() {
        }

        /* renamed from: a */
        public void onSuccess(String str) {
            k0.this.v();
        }

        public void onError(Throwable th2) {
            u7.c.f17176a.e("SendMessageCommand", r7.a.ERR_000000A7, "Failed to resolve conversation before creating a new one, continuing with creating anyway", th2);
            k0.this.v();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f28989a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                f7.f[] r0 = f7.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f28989a = r0
                f7.f r1 = f7.f.CLOSE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f28989a     // Catch:{ NoSuchFieldError -> 0x001d }
                f7.f r1 = f7.f.LOCKED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f28989a     // Catch:{ NoSuchFieldError -> 0x0028 }
                f7.f r1 = f7.f.OPEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f28989a     // Catch:{ NoSuchFieldError -> 0x0033 }
                f7.f r1 = f7.f.PENDING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f28989a     // Catch:{ NoSuchFieldError -> 0x003e }
                f7.f r1 = f7.f.QUEUED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: za.k0.b.<clinit>():void");
        }
    }

    public k0(j0 j0Var, String str, String str2, f0 f0Var) {
        this.f28981a = j0Var;
        this.f28982b = str2;
        this.f28983c = str;
        this.f28984d = f0Var;
    }

    private k k() {
        return l("TEMP_CONVERSATION", "TEMP_DIALOG", (Long) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(z3 z3Var, Long l10) {
        u7.c cVar = u7.c.f17176a;
        cVar.i("SendMessageCommand", "Send message, time: " + z3Var.i());
        if (z3Var.s() != z3.b.OFFLINE) {
            u();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(o3 o3Var) {
        String str;
        if (o3Var == null) {
            str = "OFFLINE_DIALOG";
        } else {
            String g10 = o3Var.g();
            if (o3Var.j() == -1) {
                u7.c.f17176a.a("SendMessageCommand", "Adding metadata for offline message.");
                n(this.f28982b);
                o3Var.G(o3Var.j() + 1);
            }
            str = g10;
        }
        e(str, this.f28984d, z3.b.OFFLINE);
    }

    /* access modifiers changed from: private */
    public void v() {
        s(m());
        f("TEMP_DIALOG", this.f28984d, z3.b.PENDING);
        u7.c cVar = u7.c.f17176a;
        cVar.a("SendMessageCommand", "sendOnNewConversation: " + cVar.m(this.f28984d));
    }

    /* access modifiers changed from: protected */
    public void e(String str, f0 f0Var, z3.b bVar) {
        this.f28986f = v0.a();
        u7.c cVar = u7.c.f17176a;
        cVar.i("SendMessageCommand", "addMessageToDB without sending: mEventId = " + this.f28986f + " dialog ID = " + str);
        z3 j10 = j(str, f0Var, bVar);
        h hVar = this.f28987g;
        if (!(hVar == null || hVar.a() == null)) {
            j10.o(this.f28987g.a().toString());
        }
        this.f28981a.f28012c.a1(j10, true).c();
        if (this.f28984d.d()) {
            this.f28981a.f28012c.a1(new z3(j10.g(), f0Var.b(), 1 + j10.i(), j10.b(), this.f28986f + "-mm", z3.c.SYSTEM_MASKED, z3.b.RECEIVED, -3, com.liveperson.api.response.model.c.text_plain.getText(), m.NONE), true).c();
        }
    }

    public void execute() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("SendMessageCommand", "execute");
        o3 u10 = this.f28981a.f28014e.u();
        e3 F0 = this.f28981a.f28013d.F0(this.f28983c);
        this.f28985e = this.f28981a.f28015f.T(this.f28983c);
        i P = this.f28981a.P();
        d F1 = this.f28981a.f28012c.F1();
        if (P.e() && h() && !P.c()) {
            e<o3> v10 = P.v();
            v10.g(new h0(this));
            v10.c();
        } else if (F0 == null || F0.i() == f7.c.CLOSE || F0.i() == f7.c.LOCKED) {
            if (!P.e() || !F1.B(this.f28982b)) {
                n(this.f28982b);
                v();
                return;
            }
            e("OFFLINE_DIALOG", this.f28984d, z3.b.OFFLINE);
        } else if (u10 == null) {
            cVar.p("SendMessageCommand", "'Zombie Conversation' state occurred (One conversation is open without open dialogs) while the consumer is trying to send a message! Closing this conversation and open a new one....");
            j0 j0Var = this.f28981a;
            w wVar = new w(j0Var.f28013d, this.f28983c, j0Var.f28011b.g(this.f28982b));
            wVar.e(new a());
            wVar.execute();
        } else {
            cVar.a("SendMessageCommand", "Send message - activeDialog = " + u10.g() + ", " + u10.o());
            int i10 = b.f28989a[u10.o().ordinal()];
            if (i10 == 1) {
                v();
            } else if (i10 != 3 && i10 != 4 && i10 != 5) {
            } else {
                if (!P.e() || !F1.B(this.f28982b)) {
                    f(u10.g(), this.f28984d, z3.b.PENDING);
                } else {
                    e("OFFLINE_DIALOG", this.f28984d, z3.b.OFFLINE);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void f(String str, f0 f0Var, z3.b bVar) {
        this.f28986f = v0.a();
        u7.c cVar = u7.c.f17176a;
        cVar.i("SendMessageCommand", "addMessageToDBAndSend: mEventId = " + this.f28986f + " dialog ID = " + str);
        z3 j10 = j(str, f0Var, bVar);
        h hVar = this.f28987g;
        if (!(hVar == null || hVar.a() == null)) {
            j10.o(this.f28987g.a().toString());
        }
        this.f28981a.f28012c.a1(j10, true).i(new i0(this, j10)).g(new j0(this, j10)).c();
        if (this.f28984d.d()) {
            String b10 = j10.b();
            this.f28981a.f28012c.a1(new z3(j10.g(), f0Var.b(), j10.i() + 1, b10, this.f28986f + "-mm", z3.c.SYSTEM_MASKED, z3.b.RECEIVED, -3, com.liveperson.api.response.model.c.text_plain.getText(), m.NONE), true).c();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: g */
    public void p(z3 z3Var) {
        z3.b s10 = z3Var.s();
        i P = this.f28981a.P();
        if (P != null && P.e()) {
            if (s10.equals(z3.b.PENDING) || s10.equals(z3.b.QUEUED)) {
                d F1 = this.f28981a.f28012c.F1();
                Set<String> G = F1.G(this.f28982b);
                G.add(z3Var.c());
                F1.D(this.f28982b, G);
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean h() {
        return true;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public p i(j0 j0Var, String str, String str2, String str3, String str4, String str5) {
        p pVar = new p(j0Var, str, str2, str3, str4, str5);
        pVar.u(this.f28984d.c());
        pVar.t(this.f28987g);
        return pVar;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public z3 j(String str, f0 f0Var, z3.b bVar) {
        z3.c cVar;
        if (f0Var.d()) {
            if (z.b(f0Var.a())) {
                cVar = z3.c.CONSUMER_URL_MASKED;
            } else {
                cVar = z3.c.CONSUMER_MASKED;
            }
        } else if (z.b(f0Var.a())) {
            cVar = z3.c.CONSUMER_URL;
        } else {
            cVar = z3.c.CONSUMER;
        }
        return new z3(this.f28985e, f0Var.a(), System.currentTimeMillis(), str, this.f28986f, cVar, bVar, m.NONE);
    }

    /* access modifiers changed from: protected */
    public k l(String str, String str2, Long l10) {
        k kVar = new k(this.f28981a, this.f28983c, this.f28982b, str, str2);
        if (l10 != null) {
            kVar.k(l10.longValue());
        }
        this.f28981a.f28013d.y0(Long.valueOf(kVar.f()));
        return kVar;
    }

    /* access modifiers changed from: protected */
    public k m() {
        k k10 = k();
        this.f28981a.f28013d.u0(this.f28983c, this.f28982b, k10.f());
        this.f28981a.f28014e.x0(this.f28983c, this.f28982b, k10.f());
        return k10;
    }

    /* access modifiers changed from: protected */
    public void n(String str) {
        try {
            String S = this.f28981a.S(str);
            if (S != null && !S.isEmpty()) {
                u7.c.f17176a.a("SendMessageCommand", "formMetadataOnNewConversation");
                JSONObject jSONObject = new JSONObject(S);
                h hVar = this.f28987g;
                if (hVar == null || hVar.a() == null) {
                    this.f28987g = new h(new JSONArray().put(jSONObject));
                } else {
                    this.f28987g.a().put(jSONObject);
                }
                this.f28981a.W0((String) null, str);
            }
        } catch (JSONException e10) {
            u7.c.f17176a.e("SendMessageCommand", r7.a.ERR_0000016B, "Failed to form metadata of welcome message", e10);
        }
    }

    public String o() {
        return this.f28986f;
    }

    public void s(k kVar) {
        o.c().j(kVar);
    }

    /* access modifiers changed from: protected */
    public void t(String str, p pVar) {
        o.c().j(pVar);
        this.f28981a.f28012c.f25839n.b(a.b.PUBLISH, (int) pVar.f(), this.f28982b, str, this.f28986f);
    }

    /* access modifiers changed from: protected */
    public void u() {
        o3 u10 = this.f28981a.f28014e.u();
        if (u10 != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("SendMessageCommand", "sendMessageIfDialogIsOpen: " + u10.o());
            if (u10.o() == f.OPEN) {
                t(u10.g(), i(this.f28981a, this.f28986f, this.f28983c, this.f28982b, u10.g(), u10.e()));
            } else if (u10.o() == f.PENDING || u10.o() == f.QUEUED) {
                u10.l().b(i(this.f28981a, this.f28986f, this.f28983c, this.f28982b, u10.g(), u10.e()));
            } else {
                r7.a aVar = r7.a.ERR_000000A8;
                cVar.d("SendMessageCommand", aVar, "sendMessageIfDialogIsOpen: unhandled dialog state:" + u10.o());
            }
        } else {
            u7.c.f17176a.d("SendMessageCommand", r7.a.ERR_000000A9, "sendMessageIfDialogIsOpen: Failed to find an active dialog!");
        }
    }

    public k0(j0 j0Var, String str, String str2, f0 f0Var, @Nullable h hVar) {
        this(j0Var, str, str2, f0Var);
        this.f28987g = hVar;
    }
}
