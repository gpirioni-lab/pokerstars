package com.pokerstars.mf;

import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import ln.c1;
import ln.i;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import se.r0;
import sk.u;
import sk.y;
import we.p1;
import we.z;

public final class t1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t1 f31678a = new t1();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f31679b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static j0 f31680c = c1.a();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static long f31681d = -1;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final List<WeakReference<a>> f31682e = new CopyOnWriteArrayList();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static y1 f31683f;

    public interface a {
        void P();
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.mf.MfGamesService$fetchDynamicQueryData$1", f = "MfGamesService.kt", l = {89, 99}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f31684q;

        /* renamed from: r  reason: collision with root package name */
        Object f31685r;

        /* renamed from: s  reason: collision with root package name */
        Object f31686s;

        /* renamed from: t  reason: collision with root package name */
        int f31687t;

        /* renamed from: u  reason: collision with root package name */
        private /* synthetic */ Object f31688u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ List<String> f31689v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ boolean f31690w;

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.mf.MfGamesService$fetchDynamicQueryData$1$jobs$1$1", f = "MfGamesService.kt", l = {82}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f31691q;

            /* renamed from: r  reason: collision with root package name */
            final /* synthetic */ String f31692r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ boolean f31693s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ String f31694t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ ConcurrentHashMap<String, JsonObject> f31695u;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, boolean z10, String str2, ConcurrentHashMap<String, JsonObject> concurrentHashMap, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f31692r = str;
                this.f31693s = z10;
                this.f31694t = str2;
                this.f31695u = concurrentHashMap;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f31692r, this.f31693s, this.f31694t, this.f31695u, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f31691q;
                if (i10 == 0) {
                    u.b(obj);
                    if (!s1.i(this.f31692r) || this.f31693s) {
                        t1 t1Var = t1.f31678a;
                        String str = this.f31694t;
                        String str2 = this.f31692r;
                        this.f31691q = 1;
                        obj = t1Var.m(str, str2, this);
                        if (obj == f10) {
                            return f10;
                        }
                    }
                    return Unit.f39065a;
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                JsonObject jsonObject = (JsonObject) obj;
                if (jsonObject != null) {
                    this.f31695u.put(this.f31692r, jsonObject);
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(List<String> list, boolean z10, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f31689v = list;
            this.f31690w = z10;
        }

        /* access modifiers changed from: private */
        public static final void n() {
            t1.f31678a.o();
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            b bVar = new b(this.f31689v, this.f31690w, dVar);
            bVar.f31688u = obj;
            return bVar;
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x00c5  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x010e  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x0118  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
            /*
                r20 = this;
                r0 = r20
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f31687t
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L_0x003d
                if (r2 == r5) goto L_0x0030
                if (r2 != r4) goto L_0x0028
                java.lang.Object r2 = r0.f31686s
                java.util.Collection r2 = (java.util.Collection) r2
                java.lang.Object r6 = r0.f31685r
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r0.f31684q
                java.util.Collection r7 = (java.util.Collection) r7
                java.lang.Object r8 = r0.f31688u
                java.util.concurrent.ConcurrentHashMap r8 = (java.util.concurrent.ConcurrentHashMap) r8
                sk.u.b(r21)
                r9 = r8
                r8 = r0
                goto L_0x0100
            L_0x0028:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x0030:
                java.lang.Object r2 = r0.f31684q
                java.util.Map r2 = (java.util.Map) r2
                java.lang.Object r6 = r0.f31688u
                java.util.concurrent.ConcurrentHashMap r6 = (java.util.concurrent.ConcurrentHashMap) r6
                sk.u.b(r21)
                goto L_0x00aa
            L_0x003d:
                sk.u.b(r21)
                java.lang.Object r2 = r0.f31688u
                ln.m0 r2 = (ln.m0) r2
                java.util.concurrent.ConcurrentHashMap r12 = new java.util.concurrent.ConcurrentHashMap
                r12.<init>()
                com.pokerstars.mf.t1 r6 = com.pokerstars.mf.t1.f31678a
                java.util.List<java.lang.String> r7 = r0.f31689v
                java.util.Map r13 = r6.i(r7)
                boolean r14 = r0.f31690w
                java.util.ArrayList r15 = new java.util.ArrayList
                int r6 = r13.size()
                r15.<init>(r6)
                java.util.Set r6 = r13.entrySet()
                java.util.Iterator r16 = r6.iterator()
            L_0x0064:
                boolean r6 = r16.hasNext()
                if (r6 == 0) goto L_0x009b
                java.lang.Object r6 = r16.next()
                java.util.Map$Entry r6 = (java.util.Map.Entry) r6
                java.lang.Object r7 = r6.getKey()
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r6 = r6.getValue()
                r9 = r6
                java.lang.String r9 = (java.lang.String) r9
                r17 = 0
                r18 = 0
                com.pokerstars.mf.t1$b$a r19 = new com.pokerstars.mf.t1$b$a
                r11 = 0
                r6 = r19
                r8 = r14
                r10 = r12
                r6.<init>(r7, r8, r9, r10, r11)
                r10 = 3
                r6 = r2
                r7 = r17
                r8 = r18
                r9 = r19
                ln.t0 r6 = ln.k.b(r6, r7, r8, r9, r10, r11)
                r15.add(r6)
                goto L_0x0064
            L_0x009b:
                r0.f31688u = r12
                r0.f31684q = r13
                r0.f31687t = r5
                java.lang.Object r2 = ln.f.a(r15, r0)
                if (r2 != r1) goto L_0x00a8
                return r1
            L_0x00a8:
                r6 = r12
                r2 = r13
            L_0x00aa:
                java.util.ArrayList r7 = new java.util.ArrayList
                int r8 = r2.size()
                r7.<init>(r8)
                java.util.Set r2 = r2.entrySet()
                java.util.Iterator r2 = r2.iterator()
                r8 = r6
                r6 = r2
                r2 = r7
                r7 = r0
            L_0x00bf:
                boolean r9 = r6.hasNext()
                if (r9 == 0) goto L_0x010e
                java.lang.Object r9 = r6.next()
                java.util.Map$Entry r9 = (java.util.Map.Entry) r9
                java.lang.Object r10 = r9.getKey()
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r9 = r9.getValue()
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r11 = r8.get(r10)
                com.google.gson.JsonObject r11 = (com.google.gson.JsonObject) r11
                if (r11 == 0) goto L_0x0103
                com.google.gson.JsonObject r9 = com.pokerstars.mf.w1.G(r9)
                r12 = 0
                java.lang.String r13 = "range.pos"
                int r9 = com.pokerstars.mf.w1.r(r9, r13, r12)
                com.pokerstars.mf.t1 r12 = com.pokerstars.mf.t1.f31678a
                r7.f31688u = r8
                r7.f31684q = r2
                r7.f31685r = r6
                r7.f31686s = r2
                r7.f31687t = r4
                java.lang.Object r9 = r12.s(r10, r11, r9, r7)
                if (r9 != r1) goto L_0x00fd
                return r1
            L_0x00fd:
                r9 = r8
                r8 = r7
                r7 = r2
            L_0x0100:
                kotlin.Unit r10 = kotlin.Unit.f39065a
                goto L_0x0107
            L_0x0103:
                r10 = r3
                r9 = r8
                r8 = r7
                r7 = r2
            L_0x0107:
                r2.add(r10)
                r2 = r7
                r7 = r8
                r8 = r9
                goto L_0x00bf
            L_0x010e:
                java.util.List r2 = (java.util.List) r2
                com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.FREE_SPINS_PROMPT
                boolean r1 = r1.on()
                if (r1 == 0) goto L_0x011b
                com.pokerstars.mf.s1.T()
            L_0x011b:
                com.pokerstars.mf.s1.K()
                r1 = -1
                com.pokerstars.mf.t1.f31681d = r1
                com.pokerstars.mf.t1.r(r5)
                com.pokerstars.mf.t1.f31683f = r3
                android.os.Handler r1 = ld.f0.M
                com.pokerstars.mf.u1 r2 = new com.pokerstars.mf.u1
                r2.<init>()
                r1.post(r2)
                kotlin.Unit r1 = kotlin.Unit.f39065a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.t1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class c implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ kotlin.coroutines.d<JsonObject> f31696a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31697b;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f31698l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Error f31699m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, Error error) {
                super(0);
                this.f31698l = str;
                this.f31699m = error;
            }

            @NotNull
            public final String invoke() {
                String str;
                String str2 = this.f31698l;
                Error error = this.f31699m;
                if (error == null) {
                    str = "";
                } else {
                    str = ", status:" + error;
                }
                return "Mf - getGamesFor (ACK) " + str2 + str;
            }
        }

        c(kotlin.coroutines.d<? super JsonObject> dVar, String str) {
            this.f31696a = dVar;
            this.f31697b = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            a3 a3Var = a3.f30956a;
            a3.f(a3Var, a3Var, f.CCMS, e.SUCCESS, (f[]) null, new a(this.f31697b, error), 4, (Object) null);
            if (error != null || !(obj2 instanceof JsonObject)) {
                this.f31696a.resumeWith(sk.t.b((Object) null));
            } else {
                this.f31696a.resumeWith(sk.t.b(obj2));
            }
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f31700l = new d();

        d() {
            super(0);
        }

        public final void invoke() {
            ke.a.f26474a.a();
        }
    }

    static final class e extends t implements Function1<MfAppHealthClient, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ long f31701l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f31702m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f31703n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ String f31704o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ Error f31705p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(long j10, String str, String str2, String str3, Error error) {
            super(1);
            this.f31701l = j10;
            this.f31702m = str;
            this.f31703n = str2;
            this.f31704o = str3;
            this.f31705p = error;
        }

        public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
            td.d dVar;
            long b10 = this.f31701l - t1.f31681d;
            Uri safeParseUri = UrlUtils.safeParseUri("MfGamesService.recordHealthData()", this.f31702m);
            String path = safeParseUri.getPath();
            String str = "";
            if (path == null) {
                path = str;
            }
            String host = safeParseUri.getHost();
            if (host != null) {
                str = host;
            }
            HashMap k10 = n0.k(y.a(FirebaseAnalytics.Param.METHOD, this.f31703n), y.a("category", this.f31704o), y.a("host", str), y.a(mpsrvConstants.PYRInfoParamPath, path));
            Error error = this.f31705p;
            if (error != null) {
                dVar = new td.d(error.getCode(), error.getInfo().toString());
            } else {
                dVar = null;
            }
            mfAppHealthClient.w(com.pokerstars.casinog.analytics.reporting.b.Rest, b10, k10, dVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((MfAppHealthClient) obj);
            return Unit.f39065a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.mf.MfGamesService$storeGames$2", f = "MfGamesService.kt", l = {}, m = "invokeSuspend")
    static final class f extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f31706q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ String f31707r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ JsonObject f31708s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ int f31709t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str, JsonObject jsonObject, int i10, kotlin.coroutines.d<? super f> dVar) {
            super(2, dVar);
            this.f31707r = str;
            this.f31708s = jsonObject;
            this.f31709t = i10;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f31707r, this.f31708s, this.f31709t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((f) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f31706q == 0) {
                u.b(obj);
                s1.Q(this.f31707r, this.f31708s, this.f31709t);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private t1() {
    }

    /* access modifiers changed from: private */
    public final Map<String, String> i(List<String> list) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonObject L = w1.L(MfLobbyService.n1().K0());
        List<j3> S = MfLobbyService.n1().S();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (T next : S) {
                if (list.contains(((j3) next).a())) {
                    arrayList.add(next);
                }
            }
            S = arrayList;
        }
        for (j3 next2 : S) {
            if (next2 instanceof r3) {
                for (String next3 : ((r3) next2).l()) {
                    String[] strArr = (String[]) new Regex("\\.").i(next3, 0).toArray(new String[0]);
                    Unit unit = null;
                    if (strArr.length > 1) {
                        str = strArr[1];
                    } else {
                        str = null;
                    }
                    if (p1.u(str)) {
                        JsonElement jsonElement = L.get(str);
                        if (jsonElement != null) {
                            linkedHashMap.put(next3, jsonElement.toString());
                            unit = Unit.f39065a;
                        }
                        if (unit == null) {
                            d1.g(new Throwable("MfGamesService - buildQueryMap() - queryConfiguration[queryArg] is null"), "Bad data is coming -> MfGamesService - buildQueryMap() - queryConfiguration[queryArg] is null, queryArg = " + str);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static /* synthetic */ void l(t1 t1Var, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        t1Var.k(list, z10);
    }

    /* access modifiers changed from: private */
    public final Object m(String str, String str2, kotlin.coroutines.d<? super JsonObject> dVar) {
        h hVar = new h(c.d(dVar));
        r0.l0(str, str2, new c(hVar, str2));
        Object a10 = hVar.a();
        if (a10 == d.f()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return a10;
    }

    public static final boolean n() {
        return f31679b;
    }

    /* access modifiers changed from: private */
    public final void o() {
        MfLobbyService.n1().t2(false);
        MfRAMService.R1().M5();
        for (WeakReference next : f31682e) {
            a aVar = (a) next.get();
            if (aVar != null) {
                aVar.P();
            } else {
                f31682e.remove(next);
            }
        }
        z.b(d.f31700l);
    }

    public static final void r(boolean z10) {
        f31679b = z10;
    }

    /* access modifiers changed from: private */
    public final Object s(String str, JsonObject jsonObject, int i10, kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = i.g(f31680c, new f(str, jsonObject, i10, (kotlin.coroutines.d<? super f>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    public final void h(@NotNull a aVar) {
        f31682e.add(new WeakReference(aVar));
    }

    public final void j() {
        l(this, (List) null, false, 3, (Object) null);
        if (v1.b()) {
            MfLobbyServiceExt mfLobbyServiceExt = MfLobbyServiceExt.f30774a;
            if (mfLobbyServiceExt.g().isEmpty()) {
                mfLobbyServiceExt.b();
            }
        }
    }

    public final void k(List<String> list, boolean z10) {
        y1 y1Var = f31683f;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        f31679b = false;
        f31681d = System.currentTimeMillis();
        f31683f = k.d(n0.a(f31680c), (CoroutineContext) null, (o0) null, new b(list, z10, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
    }

    public final void p(@NotNull String str, @NotNull String str2, @NotNull String str3, long j10, Error error) {
        MfAppHealthClient.f23736g.g(new e(j10, str3, str, str2, error));
    }

    public final void q(@NotNull a aVar) {
        for (WeakReference next : f31682e) {
            if (next.get() == aVar) {
                f31682e.remove(next);
                return;
            }
        }
    }
}
