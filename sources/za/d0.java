package za;

import androidx.annotation.NonNull;
import f7.f;
import gb.e3;
import gb.f3;
import gb.o3;
import gb.u3;
import gb.z3;
import ib.k;
import ib.l;
import lb.p;
import mb.i;
import o7.e;
import s9.f0;
import s9.m;
import s9.v0;
import sa.j0;
import sa.n0;
import u7.c;
import x8.o;

public abstract class d0 extends k0 {

    /* renamed from: h  reason: collision with root package name */
    private final String f28936h;

    /* renamed from: i  reason: collision with root package name */
    private final String f28937i;

    /* renamed from: j  reason: collision with root package name */
    private final String f28938j;

    /* renamed from: k  reason: collision with root package name */
    private final String f28939k;

    /* renamed from: l  reason: collision with root package name */
    protected String f28940l;

    /* renamed from: m  reason: collision with root package name */
    private String f28941m;

    /* renamed from: n  reason: collision with root package name */
    private String f28942n;

    /* renamed from: o  reason: collision with root package name */
    protected String f28943o;

    /* renamed from: p  reason: collision with root package name */
    protected b f28944p;

    /* renamed from: q  reason: collision with root package name */
    protected long f28945q = -1;

    /* renamed from: r  reason: collision with root package name */
    private boolean f28946r;

    /* renamed from: s  reason: collision with root package name */
    private k f28947s;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f28948a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                f7.f[] r0 = f7.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f28948a = r0
                f7.f r1 = f7.f.CLOSE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f28948a     // Catch:{ NoSuchFieldError -> 0x001d }
                f7.f r1 = f7.f.OPEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f28948a     // Catch:{ NoSuchFieldError -> 0x0028 }
                f7.f r1 = f7.f.PENDING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f28948a     // Catch:{ NoSuchFieldError -> 0x0033 }
                f7.f r1 = f7.f.QUEUED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: za.d0.a.<clinit>():void");
        }
    }

    public interface b {
        void a();

        void b(long j10, long j11, boolean z10);
    }

    public d0(j0 j0Var, String str, String str2, String str3, String str4, String str5, String str6, f0 f0Var) {
        super(j0Var, str, str2, f0Var);
        this.f28936h = str3;
        this.f28938j = str4;
        this.f28939k = str5;
        this.f28984d = f0Var;
        this.f28940l = f0Var.c();
        this.f28937i = str6;
    }

    private void B(long j10) {
        this.f28981a.f28013d.v0(this.f28983c, this.f28982b, j10);
    }

    private void C() {
        long b10 = x8.b.b();
        B(b10);
        D(b10);
    }

    private void D(long j10) {
        this.f28981a.f28014e.y0(this.f28983c, this.f28982b, j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(o3 o3Var) {
        String str;
        if (o3Var == null) {
            str = "OFFLINE_DIALOG";
        } else {
            String g10 = o3Var.g();
            if (o3Var.j() == -1) {
                c.f17176a.a("SendFileCommand", "Adding metadata for offline message.");
                n(this.f28982b);
                o3Var.G(o3Var.j() + 1);
            }
            str = g10;
        }
        f(str, this.f28984d, z3.b.OFFLINE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(z3.b bVar, Long l10) {
        if (l10.longValue() == -1) {
            c.f17176a.a("SendFileCommand", "onResult: message was updated on DB (and not inserted). No need to add the file to DB");
            return;
        }
        c cVar = c.f17176a;
        cVar.a("SendFileCommand", "addMessageToDBAndSend,  MessagingChatMessage was added. row id: " + l10 + ". Adding fileMessage to db.");
        long longValue = n0.b().a().f28016g.T(l10.longValue(), new u3(this.f28938j, this.f28937i, this.f28939k, (String) null, l10.longValue())).d().longValue();
        this.f28945q = l10.longValue();
        cVar.a("SendFileCommand", "addMessageToDBAndSend, fileMessage was added to db. Thumbnail path: " + this.f28938j + ", local file path: " + this.f28939k);
        this.f28981a.f28012c.e3(l10.longValue(), longValue).d();
        b bVar2 = this.f28944p;
        if (bVar2 != null) {
            bVar2.b(this.f28945q, longValue, bVar.equals(z3.b.OFFLINE));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Void voidR) {
        c.f17176a.i("SendFileCommand", "Finished updating file message ( dialog ID and new time ) ");
        b bVar = this.f28944p;
        if (bVar != null) {
            bVar.a();
        }
    }

    private void J() {
        c.f17176a.i("SendFileCommand", "Changing message state to Error.");
        this.f28981a.f28012c.m3(this.f28945q, z3.b.ERROR);
    }

    private void K() {
        c.f17176a.i("SendFileCommand", "Changing message state to pending.. waiting to be send...");
        this.f28981a.f28012c.m3(this.f28945q, z3.b.PENDING);
    }

    private void L(String str, String str2, long j10) {
        c cVar = c.f17176a;
        cVar.i("SendFileCommand", "Sending request to create new conversation. conversation id = " + str);
        lb.k l10 = l(str, str2, Long.valueOf(j10));
        this.f28981a.f28013d.Q1(this.f28983c, str, f7.c.PENDING);
        this.f28981a.f28014e.N1(str2, f.PENDING);
        o.c().j(l10);
    }

    private String Q() {
        o3 u10 = this.f28981a.f28014e.u();
        this.f28985e = this.f28981a.f28015f.T(this.f28983c);
        if (u10 == null) {
            c.f17176a.i("SendFileCommand", "updateMessageWithCurrentDialog: creating new temp dialog and conversation, there is no open one.");
            C();
            return "TEMP_DIALOG";
        } else if (a.f28948a[u10.o().ordinal()] != 1) {
            String g10 = u10.g();
            c cVar = c.f17176a;
            cVar.i("SendFileCommand", "updateMessageWithCurrentDialog: getting current dialog ID: " + g10 + ", state: " + u10.o());
            return g10;
        } else {
            c.f17176a.i("SendFileCommand", "updateMessageWithCurrentDialog: creating new temp dialog and conversation, they are closed.");
            s(m());
            return "TEMP_DIALOG";
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(z3 z3Var) {
        p(z3Var);
    }

    public void A() {
        try {
            c cVar = c.f17176a;
            cVar.a("SendFileCommand", "addMessageToDB");
            String Q = Q();
            cVar.a("SendFileCommand", "addMessageToDB File! - dialogId = " + Q);
            i P = this.f28981a.P();
            if (!P.e() || !h() || P.c()) {
                f(Q, this.f28984d, z3.b.QUEUED);
                return;
            }
            e<o3> v10 = this.f28981a.P().v();
            v10.g(new b0(this));
            v10.c();
        } catch (Exception e10) {
            c.f17176a.e("SendFileCommand", r7.a.ERR_000000AA, "Exception while adding message to database or sending it.", e10);
        }
    }

    public void E() {
        c cVar = c.f17176a;
        cVar.p("SendFileCommand", "failMessage: upload file failed");
        if (this.f28945q != -1) {
            cVar.a("SendFileCommand", "failMessage: setting message (rowId: " + this.f28945q + ") to error");
            this.f28981a.f28012c.m3(this.f28945q, z3.b.ERROR);
        }
        e3 B0 = this.f28981a.f28013d.B0(this.f28983c);
        if (B0 != null && B0.i() == f7.c.QUEUED) {
            cVar.a("SendFileCommand", "failMessage: conversation " + B0.c() + " is queued. Close it");
            f3 f3Var = new f3();
            f3Var.f25605a = "TEMP_CONVERSATION";
            f3Var.f25606b = this.f28982b;
            f3Var.f25607c = this.f28983c;
            this.f28981a.f28013d.O1(f3Var, false).c();
        }
        o3 u10 = this.f28981a.f28014e.u();
        if (u10 != null && u10.o() == f.QUEUED) {
            f3 f3Var2 = new f3();
            f3Var2.f25605a = "TEMP_CONVERSATION";
            f3Var2.f25606b = this.f28982b;
            f3Var2.f25607c = this.f28983c;
            this.f28981a.f28014e.J1(f3Var2, u10, false).c();
        }
    }

    /* access modifiers changed from: protected */
    public abstract z3.c F(f0 f0Var);

    public void M(b bVar) {
        this.f28944p = bVar;
    }

    public void N(String str, String str2, String str3) {
        this.f28941m = str;
        this.f28942n = str2;
        this.f28943o = "data:" + this.f28936h + ";base64," + str3;
    }

    public void O(boolean z10, k kVar) {
        this.f28946r = z10;
        this.f28947s = kVar;
    }

    public void P() {
        c cVar = c.f17176a;
        cVar.i("SendFileCommand", "update Message dialog ID");
        String Q = Q();
        cVar.i("SendFileCommand", "update Message dialog ID - updating file message: " + this.f28945q + " with new dialog id = " + Q);
        this.f28981a.f28012c.k3(this.f28945q, Q).g(new c0(this)).c();
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x00a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void execute() {
        /*
            r6 = this;
            u7.c r0 = u7.c.f17176a
            java.lang.String r1 = "SendFileCommand"
            java.lang.String r2 = "Sending file message. creating new conversation if there is no open one."
            r0.i(r1, r2)
            sa.j0 r2 = r6.f28981a
            gb.c3 r2 = r2.f28015f
            java.lang.String r3 = r6.f28983c
            java.lang.String r2 = r2.T(r3)
            r6.f28985e = r2
            sa.j0 r2 = r6.f28981a
            gb.z0 r2 = r2.f28014e
            gb.o3 r2 = r2.u()
            sa.j0 r3 = r6.f28981a
            gb.c3 r3 = r3.f28015f
            java.lang.String r4 = r6.f28983c
            java.lang.String r3 = r3.T(r4)
            r6.f28985e = r3
            r3 = 1
            if (r2 != 0) goto L_0x0044
            r7.a r2 = r7.a.ERR_000000AF
            java.lang.String r3 = "SHOULD NEVER HAPPEN!!"
            r0.d(r1, r2, r3)
            s9.f0 r0 = r6.f28984d
            gb.z3$b r1 = gb.z3.b.QUEUED
            java.lang.String r2 = "TEMP_DIALOG"
            r6.f(r2, r0, r1)
            lb.k r0 = r6.m()
            r6.s(r0)
            goto L_0x009d
        L_0x0044:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "checking current dialog, state - "
            r4.append(r5)
            f7.f r5 = r2.o()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.i(r1, r4)
            int[] r4 = za.d0.a.f28948a
            f7.f r5 = r2.o()
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r3) goto L_0x0095
            r5 = 2
            if (r4 == r5) goto L_0x008c
            r5 = 3
            if (r4 == r5) goto L_0x008c
            r5 = 4
            if (r4 == r5) goto L_0x0074
            goto L_0x009d
        L_0x0074:
            java.lang.String r4 = "Dialog is queued and waiting to be created..."
            r0.i(r1, r4)
            r6.K()
            java.lang.String r0 = r2.e()
            java.lang.String r1 = r2.g()
            long r4 = r2.m()
            r6.L(r0, r1, r4)
            goto L_0x009e
        L_0x008c:
            java.lang.String r2 = "Dialog is open/pending. Sending message"
            r0.i(r1, r2)
            r6.K()
            goto L_0x009d
        L_0x0095:
            java.lang.String r2 = "Dialog is closed. Fail the file message"
            r0.i(r1, r2)
            r6.J()
        L_0x009d:
            r3 = 0
        L_0x009e:
            if (r3 == 0) goto L_0x00a5
            java.lang.String r0 = r6.f28982b
            r6.n(r0)
        L_0x00a5:
            r6.u()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: za.d0.execute():void");
    }

    /* access modifiers changed from: protected */
    public void f(String str, f0 f0Var, z3.b bVar) {
        this.f28986f = v0.a();
        c cVar = c.f17176a;
        cVar.a("SendFileCommand", "addMessageToDBAndSend, createNewChatMessage, ContentType: " + this.f28936h);
        z3 j10 = j(str, f0Var, bVar);
        j10.j(this.f28936h);
        this.f28981a.f28012c.a1(j10, true).i(new z(this, j10)).g(new a0(this, bVar)).c();
        if (this.f28984d.d()) {
            String b10 = j10.b();
            this.f28981a.f28012c.a1(new z3(j10.g(), f0Var.b(), j10.i() + 1, b10, this.f28986f + "-mm", z3.c.SYSTEM_MASKED, z3.b.RECEIVED, -3, com.liveperson.api.response.model.c.text_plain.getText(), m.NONE), true).c();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public p i(j0 j0Var, String str, String str2, String str3, String str4, String str5) {
        lb.m mVar = new lb.m(j0Var, str, str2, str3, str4, str5);
        mVar.v(this.f28940l, this.f28941m, this.f28942n, this.f28943o);
        mVar.t(this.f28987g);
        return mVar;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public z3 j(String str, f0 f0Var, z3.b bVar) {
        return new z3(this.f28981a.Q(this.f28983c), f0Var.a(), System.currentTimeMillis(), str, this.f28986f, F(f0Var), bVar, m.NONE);
    }

    /* access modifiers changed from: protected */
    public void t(String str, p pVar) {
        if (this.f28946r) {
            new l(this.f28947s, pVar).execute();
        } else {
            super.t(str, pVar);
        }
    }
}
