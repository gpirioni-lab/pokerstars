package jb;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import bb.d;
import bb.u;
import com.liveperson.api.response.model.e;
import com.liveperson.api.response.model.i;
import com.liveperson.api.response.model.k;
import com.liveperson.api.response.model.o;
import com.liveperson.api.response.model.q;
import com.liveperson.infra.g;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import f7.f;
import gb.e3;
import gb.f3;
import gb.n3;
import gb.o3;
import gb.r2;
import gb.t3;
import gb.z0;
import hb.a;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import lb.p;
import s9.a0;
import s9.s0;
import sa.j0;
import sa.n0;
import sa.p0;

public class k extends x8.a<List<f3>, x8.b> {

    /* renamed from: b  reason: collision with root package name */
    protected final j0 f26279b;

    /* renamed from: c  reason: collision with root package name */
    private n3 f26280c;

    /* renamed from: d  reason: collision with root package name */
    private t3 f26281d;

    /* renamed from: e  reason: collision with root package name */
    private int f26282e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f26283f = 0;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f26284g = 0;

    /* renamed from: h  reason: collision with root package name */
    private boolean f26285h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f26286i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f26287j;

    /* renamed from: k  reason: collision with root package name */
    private String f26288k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public AtomicInteger f26289l = new AtomicInteger();

    /* renamed from: m  reason: collision with root package name */
    private boolean f26290m = true;

    /* renamed from: n  reason: collision with root package name */
    private long f26291n = 0;

    class a implements g<ArrayList<e>, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f26292a;

        a(List list) {
            this.f26292a = list;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(Exception exc, List list) {
            u7.c.f17176a.q("IncaGetConversationsListRequest::ICallback", "Error while trying to receive conversation list from INCA. error: ", exc);
            k.this.x(list, (List<f3>) null);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(ArrayList arrayList, List list) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                u7.c cVar = u7.c.f17176a;
                cVar.a("IncaGetConversationsListRequest::ICallback", eVar.f18009i + " startTs: " + new Date(eVar.f18004d) + " ,  endTs: " + new Date(eVar.f18005e));
                arrayList2.add(new f3(eVar, k.this.f26287j));
            }
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("IncaGetConversationsListRequest::ICallback", "incaConversations: " + arrayList2);
            int unused = k.this.f26284g = list.size() + arrayList2.size();
            k.this.x(list, arrayList2);
        }

        /* renamed from: e */
        public void onError(Exception exc) {
            s0.a(new i(this, exc, this.f26292a));
        }

        /* renamed from: f */
        public void onSuccess(ArrayList<e> arrayList) {
            s0.a(new j(this, arrayList, this.f26292a));
        }
    }

    class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z8.c f26294a;

        b(z8.c cVar) {
            this.f26294a = cVar;
        }

        public void a() {
            z8.c cVar = this.f26294a;
            if (cVar != null) {
                cVar.c();
            }
            k.this.f26289l.decrementAndGet();
            k.this.P();
        }

        public void b(p0 p0Var, Throwable th2) {
            z8.c cVar = this.f26294a;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f26296a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f26297b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f26298c;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|(2:1|2)|3|5|6|7|9|10|11|12|13|15|16|17|18|19|20|22) */
        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|5|6|7|9|10|11|12|13|15|16|17|18|19|20|22) */
        /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0053 */
        static {
            /*
                bb.u$g[] r0 = bb.u.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f26298c = r0
                r1 = 1
                bb.u$g r2 = bb.u.g.UMS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f26298c     // Catch:{ NoSuchFieldError -> 0x001d }
                bb.u$g r3 = bb.u.g.INCA     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                f7.f[] r2 = f7.f.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f26297b = r2
                f7.f r3 = f7.f.CLOSE     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r2 = f26297b     // Catch:{ NoSuchFieldError -> 0x0038 }
                f7.f r3 = f7.f.OPEN     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                f7.c[] r2 = f7.c.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f26296a = r2
                f7.c r3 = f7.c.OPEN     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r1 = f26296a     // Catch:{ NoSuchFieldError -> 0x0053 }
                f7.c r2 = f7.c.LOCKED     // Catch:{ NoSuchFieldError -> 0x0053 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0053 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0053 }
            L_0x0053:
                int[] r0 = f26296a     // Catch:{ NoSuchFieldError -> 0x005e }
                f7.c r1 = f7.c.CLOSE     // Catch:{ NoSuchFieldError -> 0x005e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: jb.k.c.<clinit>():void");
        }
    }

    public k(j0 j0Var) {
        this.f26279b = j0Var;
        A();
    }

    private boolean B(f3 f3Var, o3 o3Var) {
        return TextUtils.isEmpty(f3Var.c()) && !TextUtils.isEmpty(o3Var.a());
    }

    private boolean C(f3 f3Var, o3 o3Var) {
        return !TextUtils.isEmpty(f3Var.c()) && TextUtils.isEmpty(o3Var.a());
    }

    private boolean D(f3 f3Var, o3 o3Var) {
        if (o3Var.a() == null || f3Var.c() == null || o3Var.a().equals(f3Var.c())) {
            return false;
        }
        return true;
    }

    private boolean E(o oVar) {
        return (oVar == null || oVar.f18055c == null || TextUtils.isEmpty(oVar.f18053a)) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(f3 f3Var, e3 e3Var) {
        O(f3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(o3 o3Var) {
        int i10;
        u7.c cVar = u7.c.f17176a;
        cVar.a("ExConversationChangeNotificationResponseHandler", "Current active dialog: " + o3Var);
        if (o3Var != null) {
            int j10 = o3Var.j();
            if (j10 == -1) {
                i10 = 0;
            } else {
                i10 = j10;
            }
            this.f26279b.O().d(this.f26279b, this.f26287j, o3Var.e(), o3Var.g(), i10, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(f3 f3Var, ArrayList arrayList, HashMap hashMap) {
        arrayList.addAll(this.f26279b.f28014e.o1(f3Var.f25605a).d());
        for (o3 o3Var : hashMap.values()) {
            if (!arrayList.contains(o3Var)) {
                arrayList.add(o3Var);
                o3Var.K(f.OPEN);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            K(f3Var, (o3) it.next());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(ArrayList arrayList, HashMap hashMap, String str, f3 f3Var, boolean z10, e3 e3Var) {
        if (e3Var != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                o3 o3Var = (o3) it.next();
                if (o3Var.o() != f.CLOSE) {
                    o3 o3Var2 = (o3) hashMap.get(o3Var.g());
                    if (!(o3Var2 == null || o3Var2 == o3Var)) {
                        o3Var.F(o3Var2.i());
                        o3Var.A(o3Var2.d());
                    }
                    o3Var.y(str);
                    u7.c cVar = u7.c.f17176a;
                    cVar.a("ExConversationChangeNotificationResponseHandler", "Updated closed dialog: " + this.f26279b.f28014e.J1(f3Var, o3Var, z10).d().g());
                    S(o3Var, f3Var.f25622r);
                    y().H(o3Var.e());
                    this.f26281d.e(f3Var.f25606b, o3Var, str, f3Var.f25614j, true, (g<Void, Exception>) null);
                }
            }
            String c10 = f3Var.c();
            this.f26280c.G(f3Var.f25607c, new String[]{c10}, q.b.AGENT, f3Var.f25605a, true, z10);
            return;
        }
        P();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(e3 e3Var) {
        e3 d10;
        if (e3Var != null && (d10 = this.f26279b.f28013d.C0(e3Var.a(), e3Var.c()).d()) != null && d10.i() == f7.c.CLOSE) {
            g7.a aVar = new g7.a(e3Var.c());
            aVar.c(e3Var.b());
            this.f26279b.f28021l.h(aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(o3 o3Var, String str, f3 f3Var, o3 o3Var2) {
        f3 f3Var2 = f3Var;
        o3 o3Var3 = o3Var2;
        if (o3Var3 != null) {
            o3Var.y(str);
            u7.c cVar = u7.c.f17176a;
            cVar.a("ExConversationChangeNotificationResponseHandler", "Updating closed dialog. " + o3Var2.g());
            S(o3Var3, f3Var2.f25622r);
            this.f26281d.e(f3Var2.f25607c, o3Var2, str, o3Var.d(), true, (g<Void, Exception>) null);
            this.f26281d.m(f3Var2.f25607c, new String[]{str}, q.b.AGENT, f3Var2.f25605a, true, false);
            return;
        }
        P();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(o3 o3Var) {
        e3 d10;
        if (o3Var != null && (d10 = this.f26279b.f28013d.C0(o3Var.b(), o3Var.e()).d()) != null && d10.i() == f7.c.CLOSE) {
            g7.a aVar = new g7.a(o3Var.e());
            aVar.c(o3Var.d());
            this.f26279b.f28021l.h(aVar);
        }
    }

    private void N(com.liveperson.api.response.model.f fVar) {
        if (fVar != null) {
            for (i iVar : fVar.f18008h) {
                if (k.a.COBROWSE.equals(iVar.b())) {
                    Bundle bundle = new Bundle();
                    bundle.putString(WebComponentsConstants.StarsWebConstants.MESSAGE, ((com.liveperson.api.response.model.b) iVar).f18000p);
                    a0.b("LPMessagingDialog\\COBROWSE", bundle);
                }
            }
        }
    }

    private void O(f3 f3Var) {
        this.f26279b.f28013d.w0().d();
        o7.e<o3> L1 = this.f26279b.f28014e.L1(f3Var);
        if (L1 != null) {
            o3 d10 = L1.d();
            String g10 = d10.g();
            String e10 = d10.e();
            this.f26279b.f28012c.p3(g10, "TEMP_DIALOG").d();
            this.f26279b.f28014e.z0(this.f26287j, "TEMP_DIALOG").d();
            u7.c.f17176a.a("ExConversationChangeNotificationResponseHandler", "Finished updating messages with server id");
            Iterator<p> it = d10.l().d().iterator();
            while (it.hasNext()) {
                p next = it.next();
                u7.c cVar = u7.c.f17176a;
                cVar.a("ExConversationChangeNotificationResponseHandler", "Finished updating messages with server id, message: " + cVar.m(next));
                next.s(g10).r(e10);
                x8.o.c().j(next);
                this.f26279b.f28012c.f25839n.b(a.b.PUBLISH, (int) next.f(), this.f26287j, g10, next.p());
            }
            d10.l().c();
        }
    }

    /* access modifiers changed from: private */
    public void P() {
        this.f26284g--;
        u7.c.f17176a.a("ExConversationChangeNotificationResponseHandler", "onHandleConversationCompleted, mNumOfUpdatedConversations = " + this.f26284g + ", queryMessageRequestCounter:" + this.f26289l);
        if (this.f26284g <= 0) {
            T();
            if (this.f26289l.get() == 0) {
                Y();
            }
        }
    }

    private void Q(o3 o3Var, u.g gVar) {
        this.f26281d.m(o3Var.q(), new String[]{o3Var.a()}, q.b.AGENT, o3Var.g(), true, true);
        this.f26279b.f28014e.w0(o3Var);
        S(o3Var, gVar);
    }

    /* JADX WARNING: type inference failed for: r13v3, types: [za.a, com.liveperson.infra.c] */
    /* JADX WARNING: type inference failed for: r13v10 */
    /* JADX WARNING: type inference failed for: r3v11, types: [za.k] */
    /* JADX WARNING: type inference failed for: r5v2, types: [ib.j] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void S(gb.o3 r12, bb.u.g r13) {
        /*
            r11 = this;
            com.liveperson.api.response.model.k$a r0 = r12.c()
            com.liveperson.api.response.model.k$a r1 = com.liveperson.api.response.model.k.a.COBROWSE
            java.lang.String r2 = "ExConversationChangeNotificationResponseHandler"
            if (r0 != r1) goto L_0x0012
            u7.c r12 = u7.c.f17176a
            java.lang.String r13 = "Skipping messages query for CoBrowse dialog"
            r12.a(r2, r13)
            return
        L_0x0012:
            u7.c r0 = u7.c.f17176a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "There are some unread messages for conversationId "
            r1.append(r3)
            java.lang.String r3 = r12.e()
            r1.append(r3)
            java.lang.String r3 = ", dialogId: "
            r1.append(r3)
            java.lang.String r3 = r12.g()
            r1.append(r3)
            java.lang.String r3 = " Current last message sequence in db = "
            r1.append(r3)
            int r3 = r12.j()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.a(r2, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Sending request to query unread messages... newer than sequence: "
            r1.append(r3)
            int r3 = r12.j()
            r1.append(r3)
            java.lang.String r3 = " source = "
            r1.append(r3)
            r1.append(r13)
            java.lang.String r1 = r1.toString()
            r0.a(r2, r1)
            int[] r1 = jb.k.c.f26298c
            int r13 = r13.ordinal()
            r13 = r1[r13]
            r1 = 1
            java.lang.String r3 = ", conversationId: "
            r4 = 0
            if (r13 == r1) goto L_0x00b0
            r1 = 2
            if (r13 == r1) goto L_0x0078
            r13 = r4
            goto L_0x00fe
        L_0x0078:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r1 = "queryMessages INCA: query for dialogId: "
            r13.append(r1)
            java.lang.String r1 = r12.g()
            r13.append(r1)
            r13.append(r3)
            java.lang.String r1 = r12.e()
            r13.append(r1)
            java.lang.String r13 = r13.toString()
            r0.a(r2, r13)
            ib.j r13 = new ib.j
            sa.j0 r6 = r11.f26279b
            java.lang.String r7 = r12.b()
            java.lang.String r8 = r12.e()
            java.lang.String r9 = r12.g()
            r10 = 1
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            goto L_0x00fe
        L_0x00b0:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r1 = "queryMessages UMS: query for dialogId: "
            r13.append(r1)
            java.lang.String r1 = r12.g()
            r13.append(r1)
            r13.append(r3)
            java.lang.String r1 = r12.e()
            r13.append(r1)
            java.lang.String r13 = r13.toString()
            r0.a(r2, r13)
            za.k r13 = new za.k
            sa.j0 r4 = r11.f26279b
            java.lang.String r5 = r11.f26287j
            java.lang.String r6 = r12.e()
            java.lang.String r7 = r12.g()
            int r8 = r12.j()
            r9 = 1
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)
            sa.j0 r0 = r11.f26279b
            gb.b0 r0 = r0.f28013d
            java.lang.String r1 = r11.f26287j
            java.lang.String r12 = r12.e()
            r0.j0(r1, r12)
            z8.b r12 = z8.b.f18967a
            z8.f r0 = z8.f.UMS_GET_CONV_MESSAGES
            z8.c r4 = r12.a(r0)
        L_0x00fe:
            java.util.concurrent.atomic.AtomicInteger r12 = r11.f26289l
            r12.incrementAndGet()
            jb.k$b r12 = new jb.k$b
            r12.<init>(r4)
            r13.a(r12)
            r13.execute()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jb.k.S(gb.o3, bb.u$g):void");
    }

    private void T() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("ExConversationChangeNotificationResponseHandler", "Saving last notification update for mSubscriptionId:" + this.f26288k);
        this.f26279b.f28010a.D(this.f26288k, System.currentTimeMillis());
    }

    private void U() {
        u7.c.f17176a.a("ExConversationChangeNotificationResponseHandler", "subscribeToCurrentOpenDialogIfExists");
        n0.b().a().f28014e.m1(this.f26287j).g(new h(this)).c();
    }

    private void V(f3 f3Var, boolean z10) {
        String c10 = f3Var.c();
        ArrayList arrayList = new ArrayList();
        o3 u10 = this.f26279b.f28014e.u();
        if (u10 != null && u10.e().equals(f3Var.f25605a)) {
            this.f26279b.f28014e.t0();
        }
        HashMap<String, o3> B0 = z0.B0(f3Var);
        this.f26279b.f28013d.O1(f3Var, z10).i(new b(this, f3Var, arrayList, B0)).g(new c(this, arrayList, B0, c10, f3Var, z10)).h(new d(this)).c();
    }

    private void W(f3 f3Var, o3 o3Var, boolean z10) {
        if (o3Var.v() || o3Var.c() == k.a.COBROWSE) {
            u7.c.f17176a.d("ExConversationChangeNotificationResponseHandler", r7.a.ERR_000000C1, "Cannot close a closed dialog");
            return;
        }
        this.f26279b.f28014e.J1(f3Var, o3Var, z10).i(new e(this, f3Var, o3Var)).g(new f(this, o3Var, o3Var.a(), f3Var)).h(new g(this)).c();
    }

    private void X(f3 f3Var) {
        f3 f3Var2 = f3Var;
        int i10 = c.f26296a[f3Var2.f25609e.ordinal()];
        o3 o3Var = null;
        boolean z10 = true;
        if (i10 == 1) {
            o3 u10 = this.f26279b.f28014e.u();
            ArrayList<o3> A0 = z0.A0(f3Var);
            if (u10 == null || !f3Var2.f25605a.equals(u10.e())) {
                u7.c cVar = u7.c.f17176a;
                cVar.i("ExConversationChangeNotificationResponseHandler", "New conversation! id = " + f3Var2.f25605a + ", time = " + f3Var2.f25616l);
                w(f3Var);
            } else {
                Iterator<o3> it = A0.iterator();
                while (it.hasNext()) {
                    o3 next = it.next();
                    f o10 = next.o();
                    o3 f10 = this.f26279b.f28014e.f(next.g());
                    if (f10 == null && o10 == f.OPEN) {
                        if (o3Var != null) {
                            u7.c.f17176a.d("ExConversationChangeNotificationResponseHandler", r7.a.ERR_000000BD, "Can't be! There are too many open dialogs in the same conversation");
                        }
                        o3Var = next;
                    }
                    if (!(f10 == null || f10.o() == o10)) {
                        int i11 = c.f26297b[o10.ordinal()];
                        if (i11 == 1) {
                            W(f3Var2, next, !this.f26290m);
                        } else if (i11 != 2) {
                            u7.c cVar2 = u7.c.f17176a;
                            r7.a aVar = r7.a.ERR_000000BF;
                            cVar2.d("ExConversationChangeNotificationResponseHandler", aVar, "This scenario can't occur! conversation data: " + cVar2.m(f3Var2));
                        } else {
                            if (o3Var != null) {
                                u7.c.f17176a.d("ExConversationChangeNotificationResponseHandler", r7.a.ERR_000000BE, "Can't be! There are too many open dialogs in the same conversation");
                            }
                            o3Var = next;
                        }
                    }
                }
                if (o3Var != null) {
                    if (o3Var.c().equals(k.a.COBROWSE)) {
                        o3Var.K(f.CLOSE);
                    }
                    Q(o3Var, f3Var2.f25622r);
                    this.f26279b.f28014e.F1(o3Var);
                }
                u7.c cVar3 = u7.c.f17176a;
                cVar3.a("ExConversationChangeNotificationResponseHandler", "Updating current conversation TTR In DB . conversation id = " + f3Var2.f25605a);
                S(u10, f3Var2.f25622r);
                K(f3Var2, u10);
                this.f26279b.f28013d.R1(f3Var2);
                this.f26279b.f28014e.O1(f3Var2);
                this.f26280c.I(f3Var2.f25620p, this.f26280c.j(f3Var2.f25606b, f3Var2.f25617m, f3Var2.f25618n, f3Var2.f25621q), f3Var2.f25607c);
            }
            o3Var = u10;
        } else if (i10 == 3) {
            o3Var = this.f26279b.f28014e.u();
            u7.c cVar4 = u7.c.f17176a;
            cVar4.a("ExConversationChangeNotificationResponseHandler", "Closing conversation : " + f3Var2.f25605a + ", firstClosedConversation = " + this.f26290m + ", mNumCloseConversations = " + this.f26283f + ", mNumOpenConversations = " + this.f26282e);
            if (this.f26290m) {
                this.f26290m = false;
            } else {
                z10 = false;
            }
            V(f3Var2, z10);
        }
        if (o3Var == null) {
            o3Var = this.f26279b.f28014e.u();
        }
        if (o3Var != null) {
            String g10 = o3Var.g();
            t3 t3Var = this.f26281d;
            String str = f3Var2.f25607c;
            String[] strArr = f3Var2.f25611g.f18044b;
            q.b bVar = q.b.AGENT;
            String str2 = g10;
            t3Var.m(str, strArr, bVar, str2, true, false);
            this.f26281d.m(f3Var2.f25607c, f3Var2.f25611g.f18048f, bVar, str2, true, false);
            this.f26281d.m(f3Var2.f25607c, f3Var2.f25611g.f18045c, bVar, str2, true, false);
            this.f26281d.m(f3Var2.f25607c, f3Var2.f25611g.f18046d, bVar, str2, true, false);
            this.f26281d.m(f3Var2.f25607c, f3Var2.f25611g.f18047e, q.b.CONTROLLER, str2, true, false);
            return;
        }
        String str3 = f3Var2.f25605a;
        n3 n3Var = this.f26280c;
        String str4 = f3Var2.f25607c;
        String[] strArr2 = f3Var2.f25611g.f18044b;
        q.b bVar2 = q.b.AGENT;
        String str5 = str3;
        n3Var.G(str4, strArr2, bVar2, str5, true, false);
        this.f26280c.G(f3Var2.f25607c, f3Var2.f25611g.f18048f, bVar2, str5, true, false);
        this.f26280c.G(f3Var2.f25607c, f3Var2.f25611g.f18045c, bVar2, str5, true, false);
        this.f26280c.G(f3Var2.f25607c, f3Var2.f25611g.f18046d, bVar2, str5, true, false);
        this.f26280c.G(f3Var2.f25607c, f3Var2.f25611g.f18047e, q.b.CONTROLLER, str5, true, false);
    }

    private void Y() {
        boolean z10;
        j0 j0Var = this.f26279b;
        cb.f fVar = j0Var.f28010a;
        synchronized (j0Var.f28013d) {
            boolean Q0 = this.f26279b.f28013d.Q0(this.f26287j);
            gb.e i10 = fVar.i(this.f26287j);
            boolean z11 = true;
            if (i10 != null) {
                if (!Q0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i10.U(z10);
            }
            r2 r2Var = this.f26279b.f28012c;
            if (this.f26284g > 0 || Q0) {
                z11 = false;
            }
            r2Var.f3(z11);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: v */
    public void K(f3 f3Var, o3 o3Var) {
        if (B(f3Var, o3Var) || C(f3Var, o3Var) || D(f3Var, o3Var)) {
            String c10 = f3Var.c();
            if (TextUtils.isEmpty(c10)) {
                u7.c cVar = u7.c.f17176a;
                cVar.i("ExConversationChangeNotificationResponseHandler", "Assigned agent for conversation " + f3Var.f25605a + " was cleared");
                c10 = null;
            } else {
                u7.c cVar2 = u7.c.f17176a;
                cVar2.i("ExConversationChangeNotificationResponseHandler", "new Assigned agent for conversation " + f3Var.f25605a);
            }
            this.f26281d.m(f3Var.f25607c, new String[]{c10}, q.b.AGENT, o3Var.g(), true, true);
        }
    }

    private void w(f3 f3Var) {
        Long x02 = this.f26279b.f28013d.x0();
        if (x02 != null) {
            f3 f3Var2 = new f3();
            f3Var2.f25610f = x02.longValue();
            f3Var2.f25605a = f3Var.f25605a;
            f3Var2.f25607c = f3Var.f25607c;
            f3Var2.f25620p = f3Var.f25620p;
            f3Var2.f25609e = f7.c.OPEN;
            i iVar = f3Var.f25612h[0];
            if (iVar != null) {
                f3Var2.f25616l = iVar.f18027k;
            }
            u7.c cVar = u7.c.f17176a;
            cVar.a("ExConversationChangeNotificationResponseHandler", "new conversation created. " + f3Var2.f25605a);
            o7.e<e3> S1 = this.f26279b.f28013d.S1(f3Var2);
            if (S1 != null) {
                S1.g(new a(this, f3Var2)).c();
            } else {
                O(f3Var2);
            }
            g7.a aVar = new g7.a(f3Var2.f25605a);
            aVar.c((f7.b) null);
            this.f26279b.f28021l.p(aVar);
            return;
        }
        e3 t02 = this.f26279b.f28013d.t0(f3Var);
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("ExConversationChangeNotificationResponseHandler", "We have new Current Dialog! " + t02.c() + ". Sending request to query messages and update assigned agent details");
        if (!TextUtils.isEmpty(f3Var.c())) {
            this.f26280c.G(f3Var.f25607c, new String[]{f3Var.c()}, q.b.AGENT, t02.c(), true, true);
        }
        ArrayList<o3> A0 = z0.A0(f3Var);
        if (!A0.isEmpty()) {
            Iterator<o3> it = A0.iterator();
            while (it.hasNext()) {
                Q(it.next(), f3Var.f25622r);
            }
            o3 J0 = z0.J0(A0);
            if (J0 != null) {
                this.f26279b.f28014e.F1(J0);
            }
        } else {
            r7.a aVar2 = r7.a.ERR_000000C0;
            cVar2.d("ExConversationChangeNotificationResponseHandler", aVar2, "Conversation data has no dialogs!  conversationData: " + cVar2.m(f3Var));
        }
        this.f26280c.I(f3Var.f25620p, this.f26280c.j(f3Var.f25606b, f3Var.f25617m, f3Var.f25618n, f3Var.f25621q), f3Var.f25607c);
        g7.a aVar3 = new g7.a(f3Var.f25605a);
        aVar3.c((f7.b) null);
        this.f26279b.f28021l.p(aVar3);
    }

    /* access modifiers changed from: private */
    public void x(List<f3> list, List<f3> list2) {
        String str = this.f26287j;
        if (str == null || this.f26279b.f28010a.i(str) == null) {
            u7.c cVar = u7.c.f17176a;
            cVar.p("ExConversationChangeNotificationResponseHandler", "fetchHistoryMessages: Cannot get connection for brand " + this.f26287j + ". Exit handle");
        } else if (this.f26285h) {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("ExConversationChangeNotificationResponseHandler", "Start FetchConversationManager - Got " + this.f26284g + " conversations");
            y().v(this.f26287j, list, list2);
            T();
        } else {
            u7.c cVar3 = u7.c.f17176a;
            cVar3.a("ExConversationChangeNotificationResponseHandler", "Start updateConversations - Got " + this.f26284g + " conversations");
            if (this.f26284g == 0) {
                P();
            } else {
                for (f3 X : list) {
                    X(X);
                }
                if (list2 != null) {
                    for (f3 X2 : list2) {
                        X(X2);
                    }
                }
            }
            U();
            if (list.size() == 0) {
                n0.b().a().f28013d.r1(this.f26287j);
            }
        }
    }

    @NonNull
    private u y() {
        return new u(this.f26279b);
    }

    /* access modifiers changed from: protected */
    public void A() {
        this.f26280c = new n3(this.f26279b);
        this.f26281d = new t3(this.f26279b);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00c3, code lost:
        if (r12 != 3) goto L_0x0112;
     */
    /* renamed from: R */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<gb.f3> h(org.json.JSONObject r19) {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r2 = "ExConversationChangeNotificationResponseHandler"
            e7.b r0 = new e7.b     // Catch:{ JSONException -> 0x000c }
            r3 = r19
            r0.<init>(r3)     // Catch:{ JSONException -> 0x000c }
            goto L_0x0015
        L_0x000c:
            r0 = move-exception
            u7.c r3 = u7.c.f17176a
            java.lang.String r4 = "Exception parsing JSON: "
            r3.b(r2, r4, r0)
            r0 = 0
        L_0x0015:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r0 == 0) goto L_0x0147
            e7.b$a r4 = r0.f18400b
            java.lang.String r4 = r4.b()
            r1.f26288k = r4
            sa.j0 r5 = r1.f26279b
            cb.f r5 = r5.f28010a
            boolean r4 = r5.n(r4)
            r1.f26285h = r4
            sa.j0 r4 = r1.f26279b
            cb.f r4 = r4.f28010a
            e7.b$a r5 = r0.f18400b
            java.lang.String r5 = r5.b()
            java.lang.String r4 = r4.g(r5)
            r1.f26287j = r4
            sa.j0 r5 = r1.f26279b
            cb.f r5 = r5.f28010a
            long r4 = r5.j(r4)
            r1.f26291n = r4
            sa.j0 r4 = r1.f26279b
            cb.f r4 = r4.f28010a
            e7.b$a r5 = r0.f18400b
            java.lang.String r5 = r5.b()
            long r6 = java.lang.System.currentTimeMillis()
            r4.D(r5, r6)
            sa.j0 r4 = r1.f26279b
            cb.f r4 = r4.f28010a
            java.lang.String r5 = r1.f26287j
            boolean r4 = r4.m(r5)
            r1.f26286i = r4
            sa.j0 r4 = r1.f26279b
            cb.f r4 = r4.f28010a
            java.lang.String r5 = r1.f26287j
            r6 = 0
            r4.C(r5, r6)
            e7.b$a r0 = r0.f18400b
            com.liveperson.api.response.model.a[] r0 = r0.a()
            int r4 = r0.length
            r5 = 0
        L_0x0077:
            if (r5 >= r4) goto L_0x0144
            r7 = r0[r5]
            com.liveperson.api.response.model.o r8 = r7.f17999b
            com.liveperson.api.response.model.f r8 = r8.f18055c
            r1.N(r8)
            com.liveperson.api.response.model.o r8 = r7.f17999b
            boolean r8 = r1.E(r8)
            if (r8 != 0) goto L_0x008c
            goto L_0x0140
        L_0x008c:
            java.lang.String r8 = r7.f17998a
            java.lang.String r9 = "UPSERT"
            boolean r8 = android.text.TextUtils.equals(r9, r8)
            java.lang.String r10 = "DELETE"
            if (r8 != 0) goto L_0x00a2
            java.lang.String r8 = r7.f17998a
            boolean r8 = android.text.TextUtils.equals(r10, r8)
            if (r8 != 0) goto L_0x00a2
            goto L_0x0140
        L_0x00a2:
            com.liveperson.api.response.model.o r8 = r7.f17999b
            com.liveperson.api.response.model.f r11 = r8.f18055c
            f7.c r11 = r11.a()
            if (r11 != 0) goto L_0x00ae
            goto L_0x0140
        L_0x00ae:
            com.liveperson.api.response.model.f r11 = r8.f18055c
            f7.c r11 = r11.a()
            int[] r12 = jb.k.c.f26296a
            int r13 = r11.ordinal()
            r12 = r12[r13]
            r13 = 1
            if (r12 == r13) goto L_0x010d
            r14 = 2
            if (r12 == r14) goto L_0x00c6
            r14 = 3
            if (r12 == r14) goto L_0x00c8
            goto L_0x0112
        L_0x00c6:
            f7.c r11 = f7.c.CLOSE
        L_0x00c8:
            java.lang.String r12 = r7.f17998a
            boolean r10 = android.text.TextUtils.equals(r10, r12)
            java.lang.String r12 = "hide_closed_conversations"
            if (r10 == 0) goto L_0x00e3
            u7.c r7 = u7.c.f17176a
            java.lang.String r9 = "Parsing CLOSE event with type DELETE - Setting PREF_HIDE_CLOSED_CONVERSATIONS shared preferences key to TRUE"
            r7.a(r2, r9)
            w7.b r7 = w7.b.e()
            java.lang.String r9 = r1.f26287j
            r7.k(r12, r9, r13)
            goto L_0x0107
        L_0x00e3:
            java.lang.String r7 = r7.f17998a
            boolean r7 = android.text.TextUtils.equals(r9, r7)
            if (r7 == 0) goto L_0x0107
            w7.b r7 = w7.b.e()
            java.lang.String r9 = r1.f26287j
            boolean r7 = r7.c(r12, r9)
            if (r7 == 0) goto L_0x0107
            u7.c r7 = u7.c.f17176a
            java.lang.String r9 = "Parsing CLOSE event with type UPSERT - Clearing PREF_HIDE_CLOSED_CONVERSATIONS key from shared preferences"
            r7.a(r2, r9)
            w7.b r7 = w7.b.e()
            java.lang.String r9 = r1.f26287j
            r7.j(r12, r9)
        L_0x0107:
            int r7 = r1.f26283f
            int r7 = r7 + r13
            r1.f26283f = r7
            goto L_0x0112
        L_0x010d:
            int r7 = r1.f26282e
            int r7 = r7 + r13
            r1.f26282e = r7
        L_0x0112:
            gb.f3 r7 = new gb.f3
            java.lang.String r9 = r1.f26287j
            r7.<init>((f7.c) r11, (com.liveperson.api.response.model.o) r8, (java.lang.String) r9)
            r3.add(r7)
            com.liveperson.api.response.model.i[] r9 = r7.f25612h
            int r10 = r9.length
            r15 = 0
        L_0x0120:
            if (r15 >= r10) goto L_0x0140
            r14 = r9[r15]
            com.liveperson.api.response.model.k$a r11 = r14.f18040a
            com.liveperson.api.response.model.k$a r12 = com.liveperson.api.response.model.k.a.COBROWSE
            if (r11 != r12) goto L_0x013b
            ta.c r11 = ta.c.f28356i
            java.lang.String r12 = r1.f26287j
            sa.j0 r13 = r1.f26279b
            java.lang.String r16 = r7.c()
            r17 = r15
            r15 = r8
            r11.d(r12, r13, r14, r15, r16)
            goto L_0x013d
        L_0x013b:
            r17 = r15
        L_0x013d:
            int r15 = r17 + 1
            goto L_0x0120
        L_0x0140:
            int r5 = r5 + 1
            goto L_0x0077
        L_0x0144:
            java.util.Collections.sort(r3)
        L_0x0147:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jb.k.h(org.json.JSONObject):java.util.List");
    }

    public String a() {
        return "cqm.ExConversationChangeNotification";
    }

    /* access modifiers changed from: protected */
    /* renamed from: z */
    public boolean f(List<f3> list) {
        long j10;
        long j11;
        long j12;
        List<f3> list2 = list;
        String str = this.f26287j;
        if (str == null || this.f26279b.f28010a.i(str) == null) {
            u7.c cVar = u7.c.f17176a;
            cVar.p("ExConversationChangeNotificationResponseHandler", "handle: Cannot get connection for brand " + this.f26287j + ". Exit handle");
            return true;
        }
        this.f26284g = list.size();
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("ExConversationChangeNotificationResponseHandler", "umsConversations: " + list.toString());
        e3 J0 = this.f26279b.f28013d.J0(this.f26287j);
        boolean Q0 = this.f26279b.f28013d.Q0(this.f26287j);
        if (J0 == null) {
            j10 = this.f26291n;
        } else {
            j10 = J0.e();
        }
        if (J0 == null || Q0) {
            j11 = 0;
        } else {
            j11 = J0.h();
        }
        long j13 = j11;
        if (list.isEmpty()) {
            j12 = System.currentTimeMillis();
        } else {
            j12 = list2.get(0).f25616l;
        }
        long j14 = j12;
        if ((!this.f26286i || s9.g.h(j10)) && !Q0) {
            x(list2, (List<f3>) null);
        } else {
            for (f3 next : list) {
                u7.c cVar3 = u7.c.f17176a;
                cVar3.a("ums conversation list: ", next.f25605a + " startTs: " + new Date(next.f25616l) + " ,  endTs: " + new Date(next.f25615k));
            }
            new ib.d(this.f26279b, this.f26287j, j13, j14, 0, new a(list2)).execute();
        }
        return true;
    }
}
