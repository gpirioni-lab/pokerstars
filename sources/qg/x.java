package qg;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tagmanager.DataLayer;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.snowplowanalytics.snowplow.internal.session.ProcessObserver;
import ig.g;
import ig.j;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import lg.h;
import rg.b;

public class x {
    private static final String M = "x";
    private final r A = new r();
    private final TimeUnit B;
    private final long C;
    private final long D;
    @NonNull
    private final j E;
    private final Map<String, jg.b> F = Collections.synchronizedMap(new HashMap());
    private final b.a G = new a();
    private final b.a H = new b();
    private final b.a I = new c();
    private final b.a J = new d();
    private final b.a K = new e();
    AtomicBoolean L = new AtomicBoolean(true);

    /* renamed from: a  reason: collision with root package name */
    private String f39590a = "andr-4.1.2";

    /* renamed from: b  reason: collision with root package name */
    final Context f39591b;

    /* renamed from: c  reason: collision with root package name */
    lg.c f39592c;

    /* renamed from: d  reason: collision with root package name */
    s f39593d;

    /* renamed from: e  reason: collision with root package name */
    pg.b f39594e;

    /* renamed from: f  reason: collision with root package name */
    String f39595f;

    /* renamed from: g  reason: collision with root package name */
    String f39596g;

    /* renamed from: h  reason: collision with root package name */
    boolean f39597h;

    /* renamed from: i  reason: collision with root package name */
    ug.a f39598i;

    /* renamed from: j  reason: collision with root package name */
    ug.c f39599j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f39600k;

    /* renamed from: l  reason: collision with root package name */
    Runnable[] f39601l;

    /* renamed from: m  reason: collision with root package name */
    int f39602m;

    /* renamed from: n  reason: collision with root package name */
    boolean f39603n;

    /* renamed from: o  reason: collision with root package name */
    boolean f39604o;

    /* renamed from: p  reason: collision with root package name */
    boolean f39605p;

    /* renamed from: q  reason: collision with root package name */
    boolean f39606q;

    /* renamed from: r  reason: collision with root package name */
    boolean f39607r;

    /* renamed from: s  reason: collision with root package name */
    boolean f39608s;

    /* renamed from: t  reason: collision with root package name */
    boolean f39609t;

    /* renamed from: u  reason: collision with root package name */
    boolean f39610u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f39611v;

    /* renamed from: w  reason: collision with root package name */
    String f39612w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f39613x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f39614y;

    /* renamed from: z  reason: collision with root package name */
    private ng.a f39615z;

    class a extends b.a {
        a() {
        }

        public void a(@NonNull Map<String, Object> map) {
            Boolean bool;
            pg.b m10 = x.this.m();
            if (m10 != null && x.this.f39607r && (bool = (Boolean) map.get("isForeground")) != null && m10.k() != (!bool.booleanValue())) {
                if (bool.booleanValue()) {
                    x.this.E(new g().i(Integer.valueOf(m10.d() + 1)));
                } else {
                    x.this.E(new ig.d().i(Integer.valueOf(m10.c() + 1)));
                }
                m10.m(!bool.booleanValue());
            }
        }
    }

    class b extends b.a {
        b() {
        }

        public void a(@NonNull Map<String, Object> map) {
            ig.f fVar;
            if (x.this.f39609t && (fVar = (ig.f) map.get(DataLayer.EVENT_KEY)) != null) {
                x.this.E(fVar);
            }
        }
    }

    class c extends b.a {
        c() {
        }

        public void a(@NonNull Map<String, Object> map) {
            ig.f fVar;
            if (x.this.f39608s && (fVar = (ig.f) map.get(DataLayer.EVENT_KEY)) != null) {
                x.this.E(fVar);
            }
        }
    }

    class d extends b.a {
        d() {
        }

        public void a(@NonNull Map<String, Object> map) {
            ig.f fVar;
            if (x.this.f39606q && (fVar = (ig.f) map.get(DataLayer.EVENT_KEY)) != null) {
                x.this.E(fVar);
            }
        }
    }

    class e extends b.a {
        e() {
        }

        public void a(@NonNull Map<String, Object> map) {
            ig.f fVar;
            if (x.this.f39605p && (fVar = (ig.f) map.get(DataLayer.EVENT_KEY)) != null) {
                x.this.E(fVar);
            }
        }
    }

    public static class f {
        @Nullable
        String A = null;
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final lg.c f39621a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final String f39622b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        final String f39623c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        final Context f39624d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        s f39625e = null;

        /* renamed from: f  reason: collision with root package name */
        boolean f39626f = true;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        ug.a f39627g = ug.a.Mobile;

        /* renamed from: h  reason: collision with root package name */
        ug.c f39628h = ug.c.OFF;

        /* renamed from: i  reason: collision with root package name */
        boolean f39629i = false;

        /* renamed from: j  reason: collision with root package name */
        long f39630j = 1800;

        /* renamed from: k  reason: collision with root package name */
        long f39631k = 1800;
        @NonNull

        /* renamed from: l  reason: collision with root package name */
        Runnable[] f39632l = new Runnable[0];

        /* renamed from: m  reason: collision with root package name */
        int f39633m = 10;

        /* renamed from: n  reason: collision with root package name */
        TimeUnit f39634n = TimeUnit.SECONDS;

        /* renamed from: o  reason: collision with root package name */
        boolean f39635o = false;

        /* renamed from: p  reason: collision with root package name */
        boolean f39636p = false;

        /* renamed from: q  reason: collision with root package name */
        boolean f39637q = true;

        /* renamed from: r  reason: collision with root package name */
        boolean f39638r = false;

        /* renamed from: s  reason: collision with root package name */
        boolean f39639s = false;

        /* renamed from: t  reason: collision with root package name */
        boolean f39640t = true;

        /* renamed from: u  reason: collision with root package name */
        boolean f39641u = false;

        /* renamed from: v  reason: collision with root package name */
        boolean f39642v = false;

        /* renamed from: w  reason: collision with root package name */
        boolean f39643w = false;

        /* renamed from: x  reason: collision with root package name */
        boolean f39644x = false;

        /* renamed from: y  reason: collision with root package name */
        boolean f39645y = false;
        @Nullable

        /* renamed from: z  reason: collision with root package name */
        ng.a f39646z = null;

        public f(@NonNull lg.c cVar, @NonNull String str, @NonNull String str2, @NonNull Context context) {
            this.f39621a = cVar;
            this.f39622b = str;
            this.f39623c = str2;
            this.f39624d = context;
        }

        @NonNull
        public f a(boolean z10) {
            this.f39644x = z10;
            return this;
        }

        @NonNull
        public f b(@NonNull Boolean bool) {
            this.f39637q = bool.booleanValue();
            return this;
        }

        @NonNull
        public f c(long j10) {
            this.f39631k = j10;
            return this;
        }

        @NonNull
        public f d(@Nullable Boolean bool) {
            this.f39626f = bool.booleanValue();
            return this;
        }

        @NonNull
        public f e(@NonNull Boolean bool) {
            this.f39640t = bool.booleanValue();
            return this;
        }

        @NonNull
        public f f(long j10) {
            this.f39630j = j10;
            return this;
        }

        @NonNull
        public f g(@NonNull vg.a aVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f39646z = new ng.a(aVar, str, str2, str3);
            return this;
        }

        @NonNull
        public f h(boolean z10) {
            this.f39643w = z10;
            return this;
        }

        @NonNull
        public f i(@Nullable ug.c cVar) {
            this.f39628h = cVar;
            return this;
        }

        @NonNull
        public f j(@NonNull Boolean bool) {
            this.f39639s = bool.booleanValue();
            return this;
        }

        @NonNull
        public f k(@Nullable ug.d dVar) {
            i.g(dVar);
            return this;
        }

        @NonNull
        public f l(@NonNull Boolean bool) {
            this.f39636p = bool.booleanValue();
            return this;
        }

        @NonNull
        public f m(@Nullable ug.a aVar) {
            this.f39627g = aVar;
            return this;
        }

        @NonNull
        public synchronized f n(@NonNull Boolean bool) {
            this.f39641u = bool.booleanValue();
            return this;
        }

        @NonNull
        public f o(@NonNull Boolean bool) {
            this.f39642v = bool.booleanValue();
            return this;
        }

        @NonNull
        public f p(boolean z10) {
            this.f39629i = z10;
            return this;
        }

        @NonNull
        public f q(@Nullable s sVar) {
            this.f39625e = sVar;
            return this;
        }

        @NonNull
        public f r(@NonNull Boolean bool) {
            this.f39638r = bool.booleanValue();
            return this;
        }

        @NonNull
        public f s(@Nullable String str) {
            this.A = str;
            return this;
        }

        @NonNull
        public f t(@NonNull Boolean bool) {
            bool.booleanValue();
            this.f39645y = bool.booleanValue();
            return this;
        }
    }

    public x(@NonNull f fVar) {
        Context context = fVar.f39624d;
        this.f39591b = context;
        lg.c cVar = fVar.f39621a;
        this.f39592c = cVar;
        cVar.g();
        String str = fVar.f39622b;
        this.f39595f = str;
        this.f39592c.p(str);
        this.f39596g = fVar.f39623c;
        this.f39597h = fVar.f39626f;
        this.f39593d = fVar.f39625e;
        this.f39598i = fVar.f39627g;
        this.f39600k = fVar.f39629i;
        this.f39601l = fVar.f39632l;
        this.f39602m = Math.max(fVar.f39633m, 2);
        this.f39603n = fVar.f39635o;
        this.f39604o = fVar.f39636p;
        this.f39605p = fVar.f39637q;
        this.f39606q = fVar.f39638r;
        this.f39607r = fVar.f39639s;
        this.f39609t = fVar.f39642v;
        this.f39608s = fVar.f39643w;
        this.f39610u = fVar.f39644x;
        this.f39615z = fVar.f39646z;
        this.f39599j = fVar.f39628h;
        this.f39612w = fVar.A;
        TimeUnit timeUnit = fVar.f39634n;
        this.B = timeUnit;
        long j10 = fVar.f39630j;
        this.C = j10;
        long j11 = fVar.f39631k;
        this.D = j11;
        this.f39611v = fVar.f39645y;
        this.E = new j(context);
        D(fVar.f39641u);
        B(fVar.f39640t);
        String str2 = this.f39612w;
        if (str2 != null) {
            String replaceAll = str2.replaceAll("[^A-Za-z0-9.-]", "");
            if (!replaceAll.isEmpty()) {
                this.f39590a += StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + replaceAll;
            }
        }
        if (this.f39606q && this.f39599j == ug.c.OFF) {
            this.f39599j = ug.c.ERROR;
        }
        i.i(this.f39599j);
        if (this.f39600k) {
            Runnable[] runnableArr = {null, null, null, null};
            Runnable[] runnableArr2 = this.f39601l;
            this.f39594e = pg.b.e(context, j10, j11, timeUnit, this.f39595f, runnableArr2.length != 4 ? runnableArr : runnableArr2);
        }
        x();
        o();
        p();
        r();
        q();
        A();
        i.j(M, "Tracker created successfully.", new Object[0]);
    }

    private void F(@NonNull b0 b0Var) {
        Long l10;
        String str = b0Var.f39498b;
        if (!(str == null || !str.equals("iglu:com.snowplowanalytics.mobile/application_install/jsonschema/1-0-0") || (l10 = b0Var.f39502f) == null)) {
            b0Var.f39501e = l10.longValue();
            b0Var.f39502f = null;
        }
        this.A.b(b0Var);
    }

    private void G() {
        rg.b.c(this.J);
        rg.b.c(this.H);
        rg.b.c(this.G);
        rg.b.c(this.I);
        rg.b.c(this.K);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void H(@androidx.annotation.NonNull tg.a r4, @androidx.annotation.NonNull qg.b0 r5, java.util.List<tg.b> r6) {
        /*
            r3 = this;
            java.lang.String r0 = r5.f39498b
            java.lang.String r1 = "iglu:com.snowplowanalytics.mobile/deep_link_received/jsonschema/1-0-0"
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "url"
            r2 = 0
            if (r0 == 0) goto L_0x0023
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.f39497a
            if (r0 == 0) goto L_0x0023
            java.lang.Object r6 = r0.get(r1)
            r2 = r6
            java.lang.String r2 = (java.lang.String) r2
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.f39497a
            java.lang.String r6 = "referrer"
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            goto L_0x004f
        L_0x0023:
            java.lang.String r5 = r5.f39498b
            java.lang.String r0 = "iglu:com.snowplowanalytics.mobile/screen_view/jsonschema/1-0-0"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x004e
            if (r6 == 0) goto L_0x004e
            java.util.Iterator r5 = r6.iterator()
        L_0x0033:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x004e
            java.lang.Object r6 = r5.next()
            tg.b r6 = (tg.b) r6
            boolean r0 = r6 instanceof hg.a
            if (r0 == 0) goto L_0x0033
            hg.a r6 = (hg.a) r6
            java.lang.String r2 = r6.f()
            java.lang.String r5 = r6.e()
            goto L_0x004f
        L_0x004e:
            r5 = r2
        L_0x004f:
            if (r2 == 0) goto L_0x0054
            r4.d(r1, r2)
        L_0x0054:
            if (r5 == 0) goto L_0x005b
            java.lang.String r6 = "refr"
            r4.d(r6, r5)
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qg.x.H(tg.a, qg.b0, java.util.List):void");
    }

    private void I(@NonNull b0 b0Var) {
        if (!b0Var.f39506j && this.f39600k) {
            String uuid = b0Var.f39500d.toString();
            long j10 = b0Var.f39501e;
            pg.b bVar = this.f39594e;
            if (bVar == null) {
                i.h(M, "Session not ready or method getHasLoadedFromFile returned false with eventId: %s", uuid);
                return;
            }
            tg.b f10 = bVar.f(uuid, j10, this.f39611v);
            if (f10 != null) {
                b0Var.f39503g.add(f10);
            }
        }
    }

    private void J(@NonNull tg.a aVar, @NonNull List<tg.b> list) {
        if (!list.isEmpty()) {
            LinkedList linkedList = new LinkedList();
            for (tg.b next : list) {
                if (next != null) {
                    linkedList.add(next.a());
                }
            }
            aVar.c(new tg.b("iglu:com.snowplowanalytics.snowplow/contexts/jsonschema/1-0-1", (Object) linkedList).a(), Boolean.valueOf(this.f39597h), "cx", "co");
        }
    }

    private void b(@NonNull List<tg.b> list, @NonNull b0 b0Var) {
        if (this.f39610u) {
            list.add(rg.d.d(this.f39591b));
        }
        if (this.f39604o) {
            list.add(this.E.a(this.f39611v));
        }
        if (!b0Var.f39506j) {
            if (this.f39603n) {
                list.add(rg.d.f(this.f39591b));
            }
            ng.a aVar = this.f39615z;
            if (aVar != null) {
                list.add(aVar.a());
            }
        }
    }

    private void c(@NonNull tg.a aVar, @NonNull b0 b0Var) {
        aVar.d("eid", b0Var.f39500d.toString());
        aVar.d("dtm", Long.toString(b0Var.f39501e));
        Long l10 = b0Var.f39502f;
        if (l10 != null) {
            aVar.d("ttm", l10.toString());
        }
        aVar.d("aid", this.f39596g);
        aVar.d("tna", this.f39595f);
        aVar.d("tv", this.f39590a);
        if (this.f39593d != null) {
            aVar.b(new HashMap(this.f39593d.a(this.f39611v)));
        }
        aVar.d(TtmlNode.TAG_P, this.f39598i.getValue());
    }

    private void e(@NonNull List<tg.b> list, @NonNull ug.b bVar) {
        synchronized (this.F) {
            for (jg.b a10 : this.F.values()) {
                list.addAll(a10.a(bVar));
            }
        }
    }

    private void f(@NonNull tg.a aVar, @NonNull b0 b0Var) {
        aVar.d("e", b0Var.f39499c);
        aVar.b(b0Var.f39497a);
    }

    private void g(@NonNull tg.a aVar, @NonNull b0 b0Var) {
        aVar.d("e", "ue");
        tg.b bVar = new tg.b(b0Var.f39498b, (Object) b0Var.f39497a);
        HashMap hashMap = new HashMap();
        hashMap.put("schema", "iglu:com.snowplowanalytics.snowplow/unstruct_event/jsonschema/1-0-0");
        hashMap.put("data", bVar.a());
        aVar.c(hashMap, Boolean.valueOf(this.f39597h), "ue_px", "ue_pr");
    }

    private void h(@NonNull List<tg.b> list, @NonNull ug.b bVar) {
        list.addAll(this.A.d(bVar));
    }

    private void o() {
        if (this.f39605p && !(Thread.getDefaultUncaughtExceptionHandler() instanceof e)) {
            Thread.setDefaultUncaughtExceptionHandler(new e());
        }
    }

    private void p() {
        if (this.f39608s) {
            f.f(this.f39591b);
        }
    }

    private void q() {
        if (this.f39607r) {
            ProcessObserver.c(this.f39591b);
            this.A.a(new h(), "Lifecycle");
        }
    }

    private void r() {
        if (this.f39609t) {
            a.a(this.f39591b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(b0 b0Var, ig.f fVar) {
        F(b0Var);
        tg.a w10 = w(b0Var);
        i.j(M, "Adding new payload to event storage: %s", w10);
        this.f39592c.c(w10);
        fVar.b(this);
    }

    @NonNull
    private tg.a w(@NonNull b0 b0Var) {
        tg.c cVar = new tg.c();
        c(cVar, b0Var);
        if (b0Var.f39505i) {
            f(cVar, b0Var);
        } else {
            g(cVar, b0Var);
        }
        List<tg.b> list = b0Var.f39503g;
        b(list, b0Var);
        e(list, b0Var);
        h(list, b0Var);
        J(cVar, list);
        if (!b0Var.f39505i) {
            H(cVar, b0Var, list);
        }
        return cVar;
    }

    private void x() {
        rg.b.a("SnowplowTrackerDiagnostic", this.J);
        rg.b.a("SnowplowScreenView", this.H);
        rg.b.a("SnowplowLifecycleTracking", this.G);
        rg.b.a("SnowplowInstallTracking", this.I);
        rg.b.a("SnowplowCrashReporting", this.K);
    }

    public void A() {
        pg.b bVar = this.f39594e;
        if (bVar != null) {
            bVar.n(false);
            i.a(M, "Session checking has been resumed.", new Object[0]);
        }
    }

    public void B(boolean z10) {
        this.f39613x = z10;
        if (z10) {
            this.A.a(new c(), "DeepLinkContext");
        } else {
            this.A.f("DeepLinkContext");
        }
    }

    public void C(@NonNull Map<String, jg.b> map) {
        Objects.requireNonNull(map);
        synchronized (this.F) {
            this.F.clear();
            this.F.putAll(map);
        }
    }

    public void D(boolean z10) {
        this.f39614y = z10;
        if (z10) {
            this.A.a(new l(), "ScreenContext");
        } else {
            this.A.f("ScreenContext");
        }
    }

    public UUID E(@NonNull ig.f fVar) {
        b0 b0Var;
        if (!this.L.get()) {
            return null;
        }
        fVar.d(this);
        synchronized (this) {
            b0Var = new b0(fVar, this.A.g(fVar));
            I(b0Var);
        }
        h.e(!(fVar instanceof j), M, new w(this, b0Var, fVar));
        return b0Var.f39500d;
    }

    public boolean d(@NonNull jg.b bVar, @NonNull String str) {
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(str);
        synchronized (this.F) {
            if (this.F.containsKey(str)) {
                return false;
            }
            this.F.put(str, bVar);
            return true;
        }
    }

    public void i() {
        G();
        v();
        k().r();
    }

    public boolean j() {
        return this.f39613x;
    }

    @NonNull
    public lg.c k() {
        return this.f39592c;
    }

    public boolean l() {
        return this.f39614y;
    }

    @Nullable
    public pg.b m() {
        return this.f39594e;
    }

    public boolean n() {
        return this.f39600k;
    }

    public boolean s() {
        return this.f39611v;
    }

    public void u() {
        if (this.L.compareAndSet(true, false)) {
            v();
            k().r();
        }
    }

    public void v() {
        pg.b bVar = this.f39594e;
        if (bVar != null) {
            bVar.n(true);
            i.a(M, "Session checking has been paused.", new Object[0]);
        }
    }

    @Nullable
    public jg.b y(@NonNull String str) {
        jg.b remove;
        Objects.requireNonNull(str);
        synchronized (this.F) {
            remove = this.F.remove(str);
        }
        return remove;
    }

    public void z() {
        if (this.L.compareAndSet(false, true)) {
            A();
            k().g();
        }
    }
}
