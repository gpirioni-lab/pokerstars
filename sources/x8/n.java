package x8;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.LinkedList;
import java.util.Queue;
import n8.i;
import org.json.JSONException;
import org.json.JSONObject;
import s9.k;

public class n implements d {

    /* renamed from: a  reason: collision with root package name */
    private c f18903a;

    /* renamed from: b  reason: collision with root package name */
    private e f18904b;

    /* renamed from: c  reason: collision with root package name */
    private f f18905c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public h f18906d;

    /* renamed from: e  reason: collision with root package name */
    private k f18907e;

    /* renamed from: f  reason: collision with root package name */
    private k f18908f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public e f18909g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public q f18910h;

    /* renamed from: i  reason: collision with root package name */
    private Runnable f18911i = null;

    /* renamed from: j  reason: collision with root package name */
    private Queue<String> f18912j;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18913a;

        a(String str) {
            this.f18913a = str;
        }

        @Nullable
        private String a(a aVar) {
            if (aVar == null) {
                return null;
            }
            return aVar.a();
        }

        private void b() {
            JSONObject jSONObject;
            String str;
            Object obj = null;
            try {
                jSONObject = new JSONObject(this.f18913a);
            } catch (JSONException e10) {
                u7.c.f17176a.e("SocketHandler", r7.a.ERR_00000045, "Error converting response to json object! should never happened!", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                String optString = jSONObject.optString(SessionDescription.ATTR_TYPE, "AbstractResponse");
                int optInt = jSONObject.optInt("reqId", -1);
                a b10 = n.this.f18906d.b(optString, (long) optInt);
                String a10 = a(b10);
                u7.c cVar = u7.c.f17176a;
                cVar.a("FLOW_RESPONSES_", "extractExpectedParsingType expectedType = " + a10 + " received messageType = " + optString);
                if (b10 != null && !TextUtils.equals(optString, a10)) {
                    b10 = b10.c(optString);
                }
                if (b10 == null) {
                    cVar.a("SocketHandler", "Lost response:" + optString + "(" + optInt + ")");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Got response = ");
                    sb2.append(optString);
                    sb2.append(", no response handler");
                    cVar.i("SocketHandler", sb2.toString());
                    return;
                }
                try {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Got response = ");
                    sb3.append(optString);
                    if (b10.b() != null) {
                        str = " for request " + b10.b().g();
                    } else {
                        str = "";
                    }
                    sb3.append(str);
                    cVar.i("SocketHandler", sb3.toString());
                    obj = b10.h(jSONObject);
                } catch (Exception e11) {
                    u7.c.f17176a.e("SocketHandler", r7.a.ERR_00000046, "Error parsing response!", e11);
                }
                if (obj == null) {
                    b b11 = b10.b();
                    if (b11 != null) {
                        b11.c();
                        return;
                    }
                    return;
                }
                n.this.s(b10, obj);
            }
        }

        public void run() {
            b();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18915a;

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
                x8.p[] r0 = x8.p.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18915a = r0
                x8.p r1 = x8.p.OPEN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18915a     // Catch:{ NoSuchFieldError -> 0x001d }
                x8.p r1 = x8.p.INIT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18915a     // Catch:{ NoSuchFieldError -> 0x0028 }
                x8.p r1 = x8.p.ERROR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18915a     // Catch:{ NoSuchFieldError -> 0x0033 }
                x8.p r1 = x8.p.CLOSED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f18915a     // Catch:{ NoSuchFieldError -> 0x003e }
                x8.p r1 = x8.p.CLOSING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: x8.n.b.<clinit>():void");
        }
    }

    public static class c {
        public k a(String str) {
            return new k("SocketHandler" + str);
        }
    }

    private class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final String f18916a;

        d(String str) {
            this.f18916a = str;
        }

        public void run() {
            if (n.this.f18910h.c() == p.OPEN) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("SocketHandler", "Sending data: " + cVar.m(this.f18916a));
                n.this.f18909g.send(this.f18916a);
                return;
            }
            u7.c cVar2 = u7.c.f17176a;
            cVar2.p("SocketHandler", "Ignoring message(" + n.this.f18910h.c() + ") " + cVar2.m(this.f18916a));
            n.this.m(this.f18916a);
        }
    }

    public static class e {
        public q a() {
            return new q();
        }
    }

    public static class f {
        public s a(d dVar) {
            return new s(dVar);
        }
    }

    public n(h hVar) {
        this.f18906d = hVar;
        this.f18912j = new LinkedList();
    }

    private void B(i iVar) {
        u7.c.f17176a.a("SocketHandler", "openConnection");
        s a10 = this.f18905c.a(this);
        this.f18909g = a10;
        try {
            a10.a(iVar);
        } catch (IllegalArgumentException e10) {
            u7.c.f17176a.b("SocketHandler", "Error: ", e10);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: E */
    public void A() {
        if (this.f18910h.c() == p.CLOSING) {
            u7.c.f17176a.a("SocketHandler", "onStateChanged timeout expired on state CLOSING. force closing socket. ");
            q();
        }
    }

    /* access modifiers changed from: private */
    public void m(String str) {
        this.f18912j.add(str);
        u7.c cVar = u7.c.f17176a;
        cVar.a("SocketHandler", "addPendingMessage to list: " + cVar.m(str));
    }

    /* access modifiers changed from: private */
    public void q() {
        q qVar = this.f18910h;
        if (qVar == null) {
            u7.c.f17176a.a("SocketHandler", "Can't finalizeClosing. Connection is closed.");
            return;
        }
        qVar.e(p.CLOSED);
        this.f18906d.d();
    }

    /* access modifiers changed from: private */
    public void s(a aVar, Object obj) {
        b b10 = aVar.b();
        if (b10 != null) {
            b10.d(obj);
        }
        boolean f10 = aVar.f(obj);
        if (b10 != null && f10) {
            this.f18906d.c(b10.f());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: t */
    public void x(i iVar) {
        q qVar = this.f18910h;
        if (qVar == null) {
            u7.c.f17176a.a("SocketHandler", "Can't handleConnect. Connection is closed.");
            return;
        }
        p c10 = qVar.c();
        u7.c cVar = u7.c.f17176a;
        cVar.a("SocketHandler", "handleConnect with state " + c10 + ". ");
        int i10 = b.f18915a[c10.ordinal()];
        if (i10 == 1) {
            o();
        } else if (i10 == 2 || i10 == 3 || i10 == 4) {
            B(iVar);
        }
    }

    private void v() {
        if (this.f18903a == null) {
            this.f18903a = new c();
        }
        if (this.f18904b == null) {
            this.f18904b = new e();
        }
        if (this.f18905c == null) {
            this.f18905c = new f();
        }
    }

    private void w() {
        this.f18907e = this.f18903a.a("_Requests");
        this.f18908f = this.f18903a.a("_Requests");
        this.f18910h = this.f18904b.a();
        this.f18909g = this.f18905c.a(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f18909g.disconnect();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() {
        q qVar;
        u7.c.f17176a.i("SocketHandler", "dispose SocketHandler");
        if (this.f18909g != null && (qVar = this.f18910h) != null) {
            qVar.b();
            this.f18907e.f();
            this.f18908f.f();
            this.f18907e = null;
            this.f18908f = null;
            this.f18910h = null;
            this.f18909g = null;
        }
    }

    public void C(String str) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("SocketHandler", "Sending message " + str);
        this.f18907e.j(new d(str));
    }

    public void D() {
        int i10;
        u7.c cVar = u7.c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sendPendingMessages # msg: ");
        Queue<String> queue = this.f18912j;
        if (queue != null) {
            i10 = queue.size();
        } else {
            i10 = -1;
        }
        sb2.append(i10);
        cVar.a("SocketHandler", sb2.toString());
        while (true) {
            Queue<String> queue2 = this.f18912j;
            if (queue2 != null && !queue2.isEmpty()) {
                this.f18907e.j(new d(this.f18912j.poll()));
            } else {
                return;
            }
        }
    }

    public void a(p pVar) {
        if (this.f18910h == null) {
            u7.c.f17176a.a("SocketHandler", "Can't change socket state. Connection is closed.");
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("SocketHandler", "onStateChanged newState " + pVar.name());
        this.f18910h.e(pVar);
        int i10 = b.f18915a[pVar.ordinal()];
        if (i10 == 4) {
            Runnable runnable = this.f18911i;
            if (runnable != null) {
                this.f18907e.m(runnable);
                this.f18911i = null;
            }
            this.f18908f.j(new l(this));
        } else if (i10 == 5) {
            k kVar = new k(this);
            this.f18911i = kVar;
            this.f18907e.k(kVar, 5000);
        }
    }

    public void b(String str) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("SocketHandler", "---------------------onMessage---------------------");
        cVar.a("SocketHandler", "text " + str);
        this.f18908f.j(new a(str));
    }

    /* access modifiers changed from: package-private */
    public void n(i iVar) {
        this.f18907e.j(new j(this, iVar));
    }

    /* access modifiers changed from: package-private */
    public void o() {
        u7.c.f17176a.a("SocketHandler", "disconnect");
        this.f18907e.j(new i(this));
    }

    public void onDisconnected(String str, int i10) {
        this.f18910h.a(str, i10);
    }

    public void p() {
        this.f18907e.e();
        this.f18908f.e();
        this.f18907e.j(new m(this));
        this.f18912j.clear();
    }

    /* access modifiers changed from: package-private */
    public q r() {
        return this.f18910h;
    }

    public void u() {
        v();
        w();
    }
}
