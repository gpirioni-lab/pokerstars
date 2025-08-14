package com.pokerstars.casinog.analytics.reporting;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.GsonBuilder;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b2;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpsrv.PYRConnectionStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.sequences.Sequence;
import ld.f0;
import ln.c1;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import retrofit2.v;
import se.k1;
import sk.m;
import sk.u;
import sk.y;
import wo.k;

public final class MfAppHealthClient {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final c f23736g = new c((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static MfAppHealthClient f23737h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final m<c> f23738i = o.a(b.f23747l);
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static boolean f23739j;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public boolean f23740a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m0 f23741b = n0.a(c1.b());
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final HashMap<String, td.b> f23742c = new HashMap<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private k1<Unit> f23743d = new k1<>(5000, new d(this));
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f23744e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final List<String> f23745f = Collections.synchronizedList(new ArrayList());

    public static final class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfAppHealthClient f23746a;

        a(MfAppHealthClient mfAppHealthClient) {
            this.f23746a = mfAppHealthClient;
        }

        public void run() {
            this.f23746a.n();
        }
    }

    static final class b extends t implements Function0<c> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f23747l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final c invoke() {
            return MfAppHealthClient.f23736g.f();
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final c e() {
            return (c) MfAppHealthClient.f23738i.getValue();
        }

        /* access modifiers changed from: private */
        public final c f() {
            return (c) new v.b().g(we.n0.f()).b(k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c(d.f23760a.b()).e().b(c.class);
        }

        public final void c() {
            MfAppHealthClient.f23739j = false;
        }

        @NotNull
        public final MfAppHealthClient d() {
            if (MfAppHealthClient.f23737h == null) {
                MfAppHealthClient.f23737h = new MfAppHealthClient();
            }
            MfAppHealthClient d10 = MfAppHealthClient.f23737h;
            if (d10 == null) {
                return null;
            }
            return d10;
        }

        public final void g(@NotNull Function1<? super MfAppHealthClient, ? extends Object> function1) {
            MfAppHealthClient d10 = d();
            if (d10.p()) {
                function1.invoke(d10);
            }
        }

        public final void h() {
            MfAppHealthClient.f23739j = true;
        }
    }

    static final class d extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ MfAppHealthClient f23748l;

        @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$countersDebounce$1$1", f = "MfAppHealthClient.kt", l = {}, m = "invokeSuspend")
        static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: q  reason: collision with root package name */
            int f23749q;

            /* renamed from: r  reason: collision with root package name */
            private /* synthetic */ Object f23750r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ MfAppHealthClient f23751s;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(MfAppHealthClient mfAppHealthClient, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f23751s = mfAppHealthClient;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f23751s, dVar);
                aVar.f23750r = obj;
                return aVar;
            }

            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object unused = d.f();
                if (this.f23749q == 0) {
                    u.b(obj);
                    m0 m0Var = (m0) this.f23750r;
                    if (!this.f23751s.p()) {
                        n0.e(m0Var, (CancellationException) null, 1, (Object) null);
                        return Unit.f39065a;
                    }
                    HashMap c10 = this.f23751s.f23742c;
                    MfAppHealthClient mfAppHealthClient = this.f23751s;
                    for (Map.Entry value : c10.entrySet()) {
                        mfAppHealthClient.C((td.b) value.getValue());
                    }
                    this.f23751s.f23742c.clear();
                    return Unit.f39065a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(MfAppHealthClient mfAppHealthClient) {
            super(0);
            this.f23748l = mfAppHealthClient;
        }

        public final void invoke() {
            y1 unused = k.d(this.f23748l.f23741b, (CoroutineContext) null, (o0) null, new a(this.f23748l, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$postRequest$1", f = "MfAppHealthClient.kt", l = {}, m = "invokeSuspend")
    static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f23752q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ MfAppHealthClient f23753r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f23754s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(MfAppHealthClient mfAppHealthClient, String str, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f23753r = mfAppHealthClient;
            this.f23754s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f23753r, this.f23754s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f23752q == 0) {
                u.b(obj);
                if (!this.f23753r.f23740a) {
                    return Unit.f39065a;
                }
                this.f23753r.f23745f.add(this.f23754s);
                this.f23753r.t();
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f23755l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str) {
            super(0);
            this.f23755l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f23755l;
            return "Recording message: " + str;
        }
    }

    public static final class g implements retrofit2.d<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfAppHealthClient f23756a;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Throwable f23757l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Throwable th2) {
                super(0);
                this.f23757l = th2;
            }

            @NotNull
            public final String invoke() {
                String message = this.f23757l.getMessage();
                return "Health report NOT recorded. Message: " + message;
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ retrofit2.u<Void> f23758l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(retrofit2.u<Void> uVar) {
                super(0);
                this.f23758l = uVar;
            }

            @NotNull
            public final String invoke() {
                int b10 = this.f23758l.b();
                return "Health report recorded. Code: " + b10;
            }
        }

        g(MfAppHealthClient mfAppHealthClient) {
            this.f23756a = mfAppHealthClient;
        }

        private final void a(boolean z10) {
            if (z10) {
                if (!this.f23756a.f23745f.isEmpty()) {
                    Object unused = w.F(this.f23756a.f23745f);
                }
                this.f23756a.f23744e = false;
                this.f23756a.t();
                return;
            }
            this.f23756a.f23744e = false;
        }

        public void onFailure(@NotNull retrofit2.b<Void> bVar, @NotNull Throwable th2) {
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, com.pokerstars.mf.f.Health, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new a(th2), 4, (Object) null);
            a(false);
        }

        public void onResponse(@NotNull retrofit2.b<Void> bVar, @NotNull retrofit2.u<Void> uVar) {
            boolean z10;
            a3 a3Var = a3.f30956a;
            a3.v(a3Var, a3Var, com.pokerstars.mf.f.Health, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(uVar), 6, (Object) null);
            if (uVar.b() == 200) {
                z10 = true;
            } else {
                z10 = false;
            }
            a(z10);
        }
    }

    public MfAppHealthClient() {
        new Timer().schedule(new a(this), 210000, 210000);
        Notifications.addListener(Notifications.NotificationType.CONNECTION_STATE_CHANGE, new a(this));
    }

    /* access modifiers changed from: private */
    public final void C(td.b bVar) {
        if (p()) {
            Sequence<Map.Entry> o10 = q.o(q.F(p0.A(n0.m(y.a("delta", Long.valueOf(bVar.a())))), p0.A(bVar.b())));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : o10) {
                String str = (String) entry.getKey();
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(str, obj);
                }
                ((List) obj).add(entry.getValue());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m0.e(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                Object J0 = z.J0((List) entry2.getValue());
                if (J0 == null) {
                    J0 = "";
                }
                linkedHashMap2.put(key, J0);
            }
            s(d.f23760a.a(bVar.d(), linkedHashMap2));
        }
    }

    private final void D(td.b bVar) {
        Sequence<Map.Entry> o10 = q.o(q.F(p0.A(n0.m(y.a("time", Long.valueOf(bVar.c())))), p0.A(bVar.b())));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : o10) {
            String str = (String) entry.getKey();
            Object obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(str, obj);
            }
            ((List) obj).add(entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m0.e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object J0 = z.J0((List) entry2.getValue());
            if (J0 == null) {
                J0 = "";
            }
            linkedHashMap2.put(key, J0);
        }
        s(d.f23760a.a(bVar.d(), linkedHashMap2));
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(MfAppHealthClient mfAppHealthClient, Bundle bundle, Fragment fragment) {
        if (mfAppHealthClient.q()) {
            mfAppHealthClient.t();
        }
    }

    /* access modifiers changed from: private */
    public final void n() {
        if (!this.f23742c.isEmpty()) {
            for (Map.Entry<String, td.b> value : this.f23742c.entrySet()) {
                C((td.b) value.getValue());
            }
            this.f23742c.clear();
        }
        if (!this.f23745f.isEmpty()) {
            t();
        }
    }

    @NotNull
    public static final MfAppHealthClient o() {
        return f23736g.d();
    }

    private final boolean q() {
        PYRConnectionStatus connectionStatus = f0.A0().F0().getConnectionStatus();
        if (connectionStatus == PYRConnectionStatus.PYRCS_ReachableViaWWAN || connectionStatus == PYRConnectionStatus.PYRCS_ReachableViaWiFi) {
            return true;
        }
        return false;
    }

    public static final void r(@NotNull Function1<? super MfAppHealthClient, ? extends Object> function1) {
        f23736g.g(function1);
    }

    private final void s(String str) {
        y1 unused = k.d(this.f23741b, (CoroutineContext) null, (o0) null, new e(this, str, (kotlin.coroutines.d<? super e>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0040, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void t() {
        /*
            r10 = this;
            monitor-enter(r10)
            boolean r0 = r10.f23744e     // Catch:{ all -> 0x0041 }
            if (r0 != 0) goto L_0x003f
            boolean r0 = r10.q()     // Catch:{ all -> 0x0041 }
            if (r0 != 0) goto L_0x000c
            goto L_0x003f
        L_0x000c:
            java.util.List<java.lang.String> r0 = r10.f23745f     // Catch:{ all -> 0x0041 }
            java.lang.Object r0 = kotlin.collections.z.j0(r0)     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0041 }
            if (r0 == 0) goto L_0x003d
            r1 = 1
            r10.f23744e = r1     // Catch:{ all -> 0x0041 }
            com.pokerstars.mf.a3 r3 = com.pokerstars.mf.a3.f30956a     // Catch:{ all -> 0x0041 }
            com.pokerstars.mf.f r4 = com.pokerstars.mf.f.Health     // Catch:{ all -> 0x0041 }
            com.pokerstars.mf.e r5 = com.pokerstars.mf.e.WARNING     // Catch:{ all -> 0x0041 }
            r6 = 0
            com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$f r7 = new com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$f     // Catch:{ all -> 0x0041 }
            r7.<init>(r0)     // Catch:{ all -> 0x0041 }
            r8 = 4
            r9 = 0
            r2 = r3
            com.pokerstars.mf.a3.v(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0041 }
            com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$c r1 = f23736g     // Catch:{ all -> 0x0041 }
            com.pokerstars.casinog.analytics.reporting.c r1 = r1.e()     // Catch:{ all -> 0x0041 }
            retrofit2.b r0 = r1.a(r0)     // Catch:{ all -> 0x0041 }
            com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$g r1 = new com.pokerstars.casinog.analytics.reporting.MfAppHealthClient$g     // Catch:{ all -> 0x0041 }
            r1.<init>(r10)     // Catch:{ all -> 0x0041 }
            r0.enqueue(r1)     // Catch:{ all -> 0x0041 }
        L_0x003d:
            monitor-exit(r10)
            return
        L_0x003f:
            monitor-exit(r10)
            return
        L_0x0041:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.analytics.reporting.MfAppHealthClient.t():void");
    }

    public void A(@NotNull b bVar, boolean z10) {
        u(bVar, 1, m0.f(y.a(FirebaseAnalytics.Param.SUCCESS, Boolean.valueOf(z10))), (String) null);
    }

    public void B(@NotNull b bVar, long j10, @NotNull td.c cVar) {
        String description = bVar.description();
        long b10 = cVar.b();
        long d10 = cVar.d();
        String c10 = cVar.c();
        b bVar2 = bVar;
        long j11 = j10;
        u(bVar2, j11, cVar.a(), "(" + description + ")_(" + b10 + ")_(" + d10 + ")_(" + c10 + ")");
    }

    public final boolean p() {
        boolean k10 = b2.k("healthCounters", false, false, 4, (Object) null);
        this.f23740a = k10;
        return k10;
    }

    public void u(@NotNull b bVar, long j10, @NotNull Map<String, ? extends Object> map, String str) {
        v(bVar, j10, map, str, (Long) null);
    }

    public void v(@NotNull b bVar, long j10, Map<String, ? extends Object> map, String str, Long l10) {
        Map<String, ? extends Object> map2;
        Map<String, ? extends Object> map3;
        String str2 = str;
        if (p()) {
            this.f23743d.a();
            if (str2 != null) {
                td.b bVar2 = this.f23742c.get(str2);
                if (bVar2 != null) {
                    this.f23742c.put(str2, new td.b(bVar2, j10));
                    return;
                }
                long j11 = j10;
                HashMap<String, td.b> hashMap = this.f23742c;
                if (map == null) {
                    map3 = n0.i();
                } else {
                    map3 = map;
                }
                hashMap.put(str2, new td.b(bVar, j10, 0, map3, 4, (DefaultConstructorMarker) null));
                return;
            }
            long j12 = j10;
            if (map == null) {
                map2 = n0.i();
            } else {
                map2 = map;
            }
            C(new td.b(bVar, j10, 0, map2, 4, (DefaultConstructorMarker) null));
        }
    }

    public void w(@NotNull b bVar, long j10, Map<String, ? extends Object> map, td.d dVar) {
        Map<String, ? extends Object> map2;
        if (p()) {
            if (map == null) {
                map2 = n0.i();
            } else {
                map2 = map;
            }
            Map i10 = n0.i();
            if (dVar != null) {
                Sequence<Map.Entry> o10 = q.o(q.F(p0.A(map2), p0.A(dVar.a())));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : o10) {
                    String str = (String) entry.getKey();
                    Object obj = linkedHashMap.get(str);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(str, obj);
                    }
                    ((List) obj).add(entry.getValue());
                }
                i10 = new LinkedHashMap(m0.e(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    i10.put(entry2.getKey(), z.r0((List) entry2.getValue(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                }
            }
            Sequence<Map.Entry> o11 = q.o(q.F(p0.A(i10), p0.A(map2)));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry3 : o11) {
                String str2 = (String) entry3.getKey();
                Object obj2 = linkedHashMap2.get(str2);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap2.put(str2, obj2);
                }
                ((List) obj2).add(entry3.getValue());
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(m0.e(linkedHashMap2.size()));
            for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                linkedHashMap3.put(entry4.getKey(), z.r0((List) entry4.getValue(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            }
            D(new td.b(bVar, 1, j10, linkedHashMap3));
        }
    }

    public void x(@NotNull b bVar, @NotNull Map<String, Object> map) {
        if (p() && !f23739j) {
            map.put(FirebaseAnalytics.Param.SUCCESS, Boolean.FALSE);
            map.put("delta", 1);
            s(d.f23760a.a(bVar, map));
        }
    }

    public void y(@NotNull b bVar, @NotNull td.c cVar, td.d dVar) {
        Map map;
        if (p()) {
            if (dVar != null) {
                map = n0.m(y.a(FirebaseAnalytics.Param.SUCCESS, Boolean.FALSE), y.a(SessionDescription.ATTR_TYPE, "casino"), y.a("delta", 1), y.a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, dVar.a()));
            } else {
                map = n0.m(y.a(FirebaseAnalytics.Param.SUCCESS, Boolean.TRUE), y.a(SessionDescription.ATTR_TYPE, "casino"), y.a("delta", 1));
            }
            Sequence<Map.Entry> o10 = q.o(q.F(p0.A(map), p0.A(cVar.a())));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : o10) {
                String str = (String) entry.getKey();
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(str, obj);
                }
                ((List) obj).add(entry.getValue());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(m0.e(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                Object J0 = z.J0((List) entry2.getValue());
                if (J0 == null) {
                    J0 = "";
                }
                linkedHashMap2.put(key, J0);
            }
            s(d.f23760a.a(bVar, linkedHashMap2));
        }
    }

    public void z(@NotNull b bVar) {
        u(bVar, 1, n0.i(), (String) null);
    }
}
