package yo;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bp.e;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.perf.FirebasePerformance;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import pk.b;
import rj.j;
import zo.a;
import zo.c;

public class u {

    /* renamed from: n  reason: collision with root package name */
    private static final String f47115n = "u";

    /* renamed from: a  reason: collision with root package name */
    private final e f47116a;

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, String> f47117b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f47118c;

    /* renamed from: d  reason: collision with root package name */
    private b<c> f47119d;

    /* renamed from: e  reason: collision with root package name */
    private pk.a<Boolean> f47120e;

    /* renamed from: f  reason: collision with root package name */
    private ConcurrentHashMap<String, rj.e<c>> f47121f = new ConcurrentHashMap<>();

    /* renamed from: g  reason: collision with root package name */
    private ap.a f47122g = new ap.b();

    /* renamed from: h  reason: collision with root package name */
    private uj.b f47123h;

    /* renamed from: i  reason: collision with root package name */
    private uj.b f47124i;

    /* renamed from: j  reason: collision with root package name */
    private b<zo.a> f47125j = b.B();

    /* renamed from: k  reason: collision with root package name */
    private List<zo.b> f47126k;

    /* renamed from: l  reason: collision with root package name */
    private c f47127l = new c(new f(this), new g(this));

    /* renamed from: m  reason: collision with root package name */
    private boolean f47128m;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f47129a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                zo.a$a[] r0 = zo.a.C0883a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f47129a = r0
                zo.a$a r1 = zo.a.C0883a.OPENED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f47129a     // Catch:{ NoSuchFieldError -> 0x001d }
                zo.a$a r1 = zo.a.C0883a.CLOSED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f47129a     // Catch:{ NoSuchFieldError -> 0x0028 }
                zo.a$a r1 = zo.a.C0883a.ERROR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: yo.u.a.<clinit>():void");
        }
    }

    public u(e eVar) {
        this.f47116a = eVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void A() throws Exception {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        r().onComplete();
        s().onComplete();
        this.f47125j.onNext(new zo.a(a.C0883a.CLOSED));
        this.f47128m = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() {
        this.f47125j.onNext(new zo.a(a.C0883a.FAILED_SERVER_HEARTBEAT));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean F(String str, c cVar) throws Exception {
        return this.f47122g.a(str, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(String str) throws Exception {
        N(str).k();
    }

    /* access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public void J(@NonNull String str) {
        this.f47116a.send(str).j(r().i(new k()).j().c()).h().k();
    }

    private rj.b K(String str, @Nullable List<zo.b> list) {
        String uuid = UUID.randomUUID().toString();
        if (this.f47117b == null) {
            this.f47117b = new ConcurrentHashMap<>();
        }
        if (this.f47117b.containsKey(str)) {
            return rj.b.c();
        }
        this.f47117b.put(str, uuid);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zo.b(TtmlNode.ATTR_ID, uuid));
        arrayList.add(new zo.b(FirebaseAnalytics.Param.DESTINATION, str));
        arrayList.add(new zo.b("ack", TtmlNode.TEXT_EMPHASIS_AUTO));
        if (list != null) {
            arrayList.addAll(list);
        }
        return I(new c("SUBSCRIBE", arrayList, (String) null));
    }

    private rj.b N(String str) {
        this.f47121f.remove(str);
        this.f47117b.remove(str);
        return I(new c("UNSUBSCRIBE", Collections.singletonList(new zo.b(TtmlNode.ATTR_ID, this.f47117b.get(str))), (String) null)).h();
    }

    private synchronized pk.a<Boolean> r() {
        pk.a<Boolean> aVar = this.f47120e;
        if (aVar == null || aVar.D()) {
            this.f47120e = pk.a.B(Boolean.FALSE);
        }
        return this.f47120e;
    }

    private synchronized b<c> s() {
        b<c> bVar = this.f47119d;
        if (bVar == null || bVar.C()) {
            this.f47119d = b.B();
        }
        return this.f47119d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(zo.a aVar) throws Exception {
        this.f47125j.onNext(aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(List list, zo.a aVar) throws Exception {
        int i10 = a.f47129a[aVar.b().ordinal()];
        if (i10 == 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new zo.b("accept-version", "1.1,1.2"));
            arrayList.add(new zo.b("heart-beat", this.f47127l.g() + "," + this.f47127l.h()));
            if (list != null) {
                arrayList.addAll(list);
            }
            this.f47116a.send(new c(FirebasePerformance.HttpMethod.CONNECT, arrayList, (String) null).a(this.f47118c)).l(new h(this, aVar));
        } else if (i10 == 2) {
            p();
            this.f47128m = false;
        } else if (i10 == 3) {
            this.f47125j.onNext(aVar);
            this.f47128m = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(c cVar) throws Exception {
        r().onNext(Boolean.TRUE);
        this.f47128m = false;
    }

    public rj.e<zo.a> H() {
        return this.f47125j.y(rj.a.BUFFER);
    }

    public rj.b I(@NonNull c cVar) {
        return this.f47116a.send(cVar.a(this.f47118c)).j(r().i(new j()).j().c());
    }

    public rj.e<c> L(String str) {
        return M(str, (List<zo.b>) null);
    }

    public rj.e<c> M(@NonNull String str, List<zo.b> list) {
        if (str == null) {
            return rj.e.d(new IllegalArgumentException("Topic path cannot be null"));
        }
        if (!this.f47121f.containsKey(str)) {
            this.f47121f.put(str, K(str, list).b(s().i(new e(this, str)).y(rj.a.BUFFER).n()).c(new l(this, str)));
        }
        return this.f47121f.get(str);
    }

    public u O(int i10) {
        this.f47127l.m(i10);
        return this;
    }

    public u P(int i10) {
        this.f47127l.n(i10);
        return this;
    }

    public void n() {
        o((List<zo.b>) null);
    }

    public void o(@Nullable List<zo.b> list) {
        this.f47126k = list;
        if (!t()) {
            this.f47123h = this.f47116a.a().t(new o(this, list));
            this.f47128m = true;
            j<R> p10 = this.f47116a.b().p(new p());
            c cVar = this.f47127l;
            Objects.requireNonNull(cVar);
            j<R> i10 = p10.i(new q(cVar));
            b<c> s10 = s();
            Objects.requireNonNull(s10);
            this.f47124i = i10.f(new r(s10)).i(new s()).t(new t(this));
        }
    }

    @SuppressLint({"CheckResult"})
    public void p() {
        q().m(new m(), new n());
    }

    public rj.b q() {
        this.f47127l.o();
        uj.b bVar = this.f47123h;
        if (bVar != null) {
            bVar.dispose();
        }
        uj.b bVar2 = this.f47124i;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        return this.f47116a.disconnect().e(new i(this));
    }

    public boolean t() {
        Boolean C;
        pk.a<Boolean> r10 = r();
        if (r10 == null || (C = r10.C()) == null) {
            return false;
        }
        return C.booleanValue();
    }

    public boolean u() {
        return this.f47128m;
    }
}
