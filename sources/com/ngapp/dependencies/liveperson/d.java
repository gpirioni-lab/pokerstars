package com.ngapp.dependencies.liveperson;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.i3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.PYRUserFlags;
import com.pokerstars.mpsrv.PYRUserPrivileges;
import com.pokerstars.mpsrv.UserInfo;
import com.urbanairship.util.Attributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import z6.a;

public final class d extends i3<MfLivePersonDelegate> {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final a f21187l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    private static Uri f21188m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static String f21189n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final Set<PYRUserFlags> f21190o = t0.i(PYRUserFlags.PYRFLG_EmailVerified, PYRUserFlags.PYRFLG_RealMoneyOk, PYRUserFlags.PYRFLG_AccountClosed, PYRUserFlags.PYRFLG_AgeVerified, PYRUserFlags.PYRFLG_HasIndividualLimits, PYRUserFlags.PYRFLG_BannedByRegulator, PYRUserFlags.PYRFLG_CashBanned);
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final Set<PYRUserPrivileges> f21191p = t0.i(PYRUserPrivileges.PYRPRV_SelfExcluded, PYRUserPrivileges.PYRPRV_DoNotPayBonus, PYRUserPrivileges.PYRPRV_SuspendRM, PYRUserPrivileges.PYRPRV_AffiliateDoNotPay, PYRUserPrivileges.PYRPRV_CasinoVIP);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static a.C0292a f21192q;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final sc.n f21193c = new sc.n();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private m f21194d = m.NONE;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public l f21195e = new l();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final g f21196f = new g();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f21197g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public long f21198h;

    /* renamed from: i  reason: collision with root package name */
    private final int f21199i = 300000;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final f f21200j = new z(this);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final y f21201k = new y(this);

    public static final class a0 extends j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f21208a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f21209b;

        a0(d dVar, h hVar) {
            this.f21208a = dVar;
            this.f21209b = hVar;
        }

        public void b(retrofit2.u<le.x> uVar) {
            String str;
            le.x a10;
            Context y02 = ld.f0.y0();
            a.C0292a f10 = d.f21187l.f();
            String a11 = f10.a();
            if (a11 != null) {
                d dVar = this.f21208a;
                h hVar = this.f21209b;
                String packageName = y02.getPackageName();
                com.liveperson.infra.p pVar = new com.liveperson.infra.p(f10.b());
                if (uVar == null || (a10 = uVar.a()) == null) {
                    str = null;
                } else {
                    str = a10.a();
                }
                pb.a.f(y02, new com.liveperson.infra.j(a11, packageName, pVar, new i(str, hVar)));
            }
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f21210a;

        /* renamed from: b  reason: collision with root package name */
        private long f21211b;

        public b(String str, long j10) {
            this.f21210a = str;
            this.f21211b = j10;
        }

        public final String a() {
            return this.f21210a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f21210a, bVar.f21210a) && this.f21211b == bVar.f21211b;
        }

        public int hashCode() {
            String str = this.f21210a;
            return ((str == null ? 0 : str.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.topics.d.a(this.f21211b);
        }

        @NotNull
        public String toString() {
            String str = this.f21210a;
            long j10 = this.f21211b;
            return "ConversationData(webId=" + str + ", timestamp=" + j10 + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ b(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? Configuration.getServerTime() : j10);
        }
    }

    static final class b0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final b0 f21212l = new b0();

        b0() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "MfLivePerson.performLogout()";
        }
    }

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private HashMap<String, String> f21213a;

        public c() {
            this((HashMap) null, 1, (DefaultConstructorMarker) null);
        }

        public c(HashMap<String, String> hashMap) {
            this.f21213a = hashMap;
        }

        public final void a(@NotNull String str, String str2) {
            HashMap<String, String> hashMap = this.f21213a;
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            this.f21213a = hashMap;
            if (str2 == null) {
                str2 = "LP_SHARED_NOT_LOGGED_IN_USER_NAME";
            }
            String put = hashMap.put(str, w1.R(new b(str2, 0, 2, (DefaultConstructorMarker) null)));
        }

        public final b b(String str) {
            HashMap<String, String> hashMap;
            String str2;
            Object obj = null;
            if (!(str == null || (hashMap = this.f21213a) == null || (str2 = hashMap.get(str)) == null)) {
                obj = w1.l(str2, b.class);
            }
            return (b) obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f21213a, ((c) obj).f21213a);
        }

        public int hashCode() {
            HashMap<String, String> hashMap = this.f21213a;
            if (hashMap == null) {
                return 0;
            }
            return hashMap.hashCode();
        }

        @NotNull
        public String toString() {
            HashMap<String, String> hashMap = this.f21213a;
            return "Conversations(conversationIdsMap=" + hashMap + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(HashMap hashMap, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : hashMap);
        }
    }

    static final class c0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c0 f21214l = new c0();

        c0() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "MfLivePerson.performLogout() - call LivePerson.logOut()";
        }
    }

    /* renamed from: com.ngapp.dependencies.liveperson.d$d  reason: collision with other inner class name */
    public enum C0293d {
        INVALID_DEEP_LINK,
        CAN_SHOW,
        NEED_LOGIN,
        SHOW_LATER,
        WRONG_USER
    }

    static final class d0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d0 f21215l = new d0();

        d0() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "MfLivePerson.performLogout() - callback.onLogoutSucceed() - We were not logged in";
        }
    }

    public static final class e {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final C0293d f21216a;

        /* renamed from: b  reason: collision with root package name */
        private final String f21217b;

        public e(@NotNull C0293d dVar, String str) {
            this.f21216a = dVar;
            this.f21217b = str;
        }

        @NotNull
        public final C0293d a() {
            return this.f21216a;
        }

        public final String b() {
            return this.f21217b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f21216a == eVar.f21216a && Intrinsics.a(this.f21217b, eVar.f21217b);
        }

        public int hashCode() {
            int hashCode = this.f21216a.hashCode() * 31;
            String str = this.f21217b;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            C0293d dVar = this.f21216a;
            String str = this.f21217b;
            return "DeepLinkResultData(result=" + dVar + ", webId=" + str + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ e(C0293d dVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(dVar, (i10 & 2) != 0 ? null : str);
        }
    }

    static final class e0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f21218l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m f21219m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e0(d dVar, m mVar) {
            super(0);
            this.f21218l = dVar;
            this.f21219m = mVar;
        }

        @NotNull
        public final String invoke() {
            String name = this.f21218l.w().name();
            String name2 = this.f21219m.name();
            return "MfLivePerson.setState() from: " + name + " to: " + name2;
        }
    }

    public static class f implements sc.o {

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21220l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePerson.livePersonReconnectCallback.callback()";
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f21221l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePerson.livePersonReconnectCallback.error()";
            }
        }

        public void a(retrofit2.b<le.x> bVar, @NotNull Throwable th2) {
            a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, b.f21221l, 4, (Object) null);
        }

        public void b(retrofit2.u<le.x> uVar) {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f21220l, 6, (Object) null);
        }
    }

    public static final class f0 extends i3<MfLivePersonDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m f21222b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f0(d dVar, m mVar) {
            super();
            this.f21222b = mVar;
        }

        /* renamed from: b */
        public void a(@NotNull MfLivePersonDelegate mfLivePersonDelegate) {
            mfLivePersonDelegate.b(this.f21222b);
        }
    }

    public final class g extends Authentication.Listener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final j f21223a = new j();

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21225l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePersonAuthenticationListener.reInitLp()";
            }
        }

        public static final class b extends k {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f21226a;

            b(d dVar) {
                this.f21226a = dVar;
            }

            public void a() {
                super.a();
                d.A(this.f21226a, (h) null, 1, (Object) null);
            }
        }

        public g() {
        }

        private final void a() {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f21225l, 6, (Object) null);
            d dVar = d.this;
            dVar.C(new b(dVar));
        }

        public void onLogin(long j10, @NotNull String str) {
            a();
        }

        public void onLogout(long j10) {
            a();
        }
    }

    static final class g0 extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final g0 f21227l = new g0();

        g0() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "MfLivePerson.registerPushNotifications()";
        }
    }

    public static class h {

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21228l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePersonBaseTokenCallback.callback()";
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f21229l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePersonBaseTokenCallback.error()";
            }
        }

        public void a(String str, gc.a aVar) {
            e p10;
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f21228l, 6, (Object) null);
            d c10 = b.f21182a.c();
            if (c10 != null && (p10 = c10.J()) != null) {
                a.a(p10);
            }
        }

        public void b() {
            a3.J(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, b.f21229l, 6, (Object) null);
        }

        @NotNull
        public String c() {
            return "mobile";
        }
    }

    public static final class h0 implements com.liveperson.infra.g<Void, Exception> {

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Exception f21230l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Exception exc) {
                super(0);
                this.f21230l = exc;
            }

            @NotNull
            public final String invoke() {
                Exception exc = this.f21230l;
                String message = exc != null ? exc.getMessage() : null;
                return "registerLPPusher() onError() - " + message;
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f21231l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "registerLPPusher() onSuccess()";
            }
        }

        h0() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(exc), 6, (Object) null);
        }

        /* renamed from: b */
        public void onSuccess(Void voidR) {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, b.f21231l, 6, (Object) null);
        }
    }

    public final class i implements l7.c {

        /* renamed from: a  reason: collision with root package name */
        private final String f21232a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final h f21233b;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f21235a;

            /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
            /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
            static {
                /*
                    com.ngapp.dependencies.liveperson.d$m[] r0 = com.ngapp.dependencies.liveperson.d.m.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.NONE     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.ERROR     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.LOGGED_OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_LOG_OUT     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.INITIALIZED_UNAUTH     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r2 = 5
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_AUTH     // Catch:{ NoSuchFieldError -> 0x003d }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                    r2 = 6
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
                L_0x003d:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_UNAUTH     // Catch:{ NoSuchFieldError -> 0x0046 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                    r2 = 7
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
                L_0x0046:
                    com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.INITIALIZED_AUTH     // Catch:{ NoSuchFieldError -> 0x0050 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                    r2 = 8
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
                L_0x0050:
                    f21235a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ngapp.dependencies.liveperson.d.i.a.<clinit>():void");
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ d f21236l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(d dVar) {
                super(0);
                this.f21236l = dVar;
            }

            @NotNull
            public final String invoke() {
                String name = this.f21236l.w().name();
                return "LivePersonCallBack.onInitSucceed() - state: " + name;
            }
        }

        static final class c extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ d f21237l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(d dVar) {
                super(0);
                this.f21237l = dVar;
            }

            @NotNull
            public final String invoke() {
                String name = this.f21237l.w().name();
                return "LivePersonCallBack - Unexpected state " + name;
            }
        }

        /* renamed from: com.ngapp.dependencies.liveperson.d$i$d  reason: collision with other inner class name */
        public static final class C0294d implements fc.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ i f21238a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ d f21239b;

            /* renamed from: com.ngapp.dependencies.liveperson.d$i$d$a */
            static final class a extends kotlin.jvm.internal.t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ fc.c f21240l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ Exception f21241m;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                a(fc.c cVar, Exception exc) {
                    super(0);
                    this.f21240l = cVar;
                    this.f21241m = exc;
                }

                @NotNull
                public final String invoke() {
                    String name = this.f21240l.name();
                    Exception exc = this.f21241m;
                    String message = exc != null ? exc.getMessage() : null;
                    return "EngagementCallback.onError() " + name + " exception " + message;
                }
            }

            /* renamed from: com.ngapp.dependencies.liveperson.d$i$d$b */
            static final class b extends kotlin.jvm.internal.t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ gc.a f21242l;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                b(gc.a aVar) {
                    super(0);
                    this.f21242l = aVar;
                }

                @NotNull
                public final String invoke() {
                    gc.a aVar = this.f21242l;
                    return "EngagementCallback.onSuccess() - " + aVar;
                }
            }

            C0294d(i iVar, d dVar) {
                this.f21238a = iVar;
                this.f21239b = dVar;
            }

            public void b(@NotNull gc.a aVar) {
                a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(aVar), 6, (Object) null);
                this.f21239b.f21195e.d(aVar);
                List<bc.a> d10 = aVar.d();
                if (d10 != null) {
                    for (bc.a d11 : d10) {
                        String d12 = d11.d();
                        if (d12 != null) {
                            d.f21187l.g(d12);
                        }
                    }
                }
                this.f21238a.d().a(this.f21238a.c(), aVar);
            }

            /* renamed from: c */
            public void a(@NotNull fc.c cVar, Exception exc) {
                a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new a(cVar, exc), 4, (Object) null);
                this.f21238a.d().b();
            }
        }

        public i(String str, @NotNull h hVar) {
            this.f21232a = str;
            this.f21233b = hVar;
        }

        public void a() {
            a3 a3Var = a3.f30956a;
            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.LIVE_PERSON;
            a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(d.this), 6, (Object) null);
            boolean z10 = true;
            switch (a.f21235a[d.this.w().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    d.D(d.this, (k) null, 1, (Object) null);
                    break;
                case 5:
                    if (!Authentication.isLoggedIn()) {
                        d.D(d.this, (k) null, 1, (Object) null);
                        break;
                    }
                    break;
                case 6:
                    d.f21187l.i(m.INITIALIZED_AUTH);
                    break;
                case 7:
                    d.f21187l.i(m.INITIALIZED_UNAUTH);
                    break;
                case 8:
                    z10 = false;
                    break;
            }
            if (d.this.w() == m.INITIALIZED_AUTH || d.this.w() == m.INITIALIZED_UNAUTH) {
                pb.a.o(d.this.f21201k);
                if (z10 || d.this.f21195e.b() == null) {
                    d.this.v(new C0294d(this, d.this), this.f21233b.c());
                    d.this.G(this.f21232a);
                    return;
                }
                this.f21233b.a(this.f21232a, d.this.f21195e.b());
                return;
            }
            a3.M(a3Var, this, fVar, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new c(d.this), 4, (Object) null);
            this.f21233b.b();
        }

        public void b(Exception exc) {
            d1.g(exc, "Live Person init failed");
            d.f21187l.i(m.ERROR);
            this.f21233b.b();
        }

        public final String c() {
            return this.f21232a;
        }

        @NotNull
        public final h d() {
            return this.f21233b;
        }
    }

    public static class j implements sc.o {

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21243l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePerson.MfLivePersonTokenCallback.callback()";
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f21244l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePerson.MfLivePersonTokenCallback.error()";
            }
        }

        public void a(retrofit2.b<le.x> bVar, @NotNull Throwable th2) {
            a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, b.f21244l, 6, (Object) null);
        }

        public void b(retrofit2.u<le.x> uVar) {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f21243l, 6, (Object) null);
        }
    }

    public static class k implements qb.a {

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21245l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLogoutLivePersonCallback.onLogoutFailed()";
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final b f21246l = new b();

            b() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLogoutLivePersonCallback.onLogoutSucceed()";
            }
        }

        public void a() {
            d.f21187l.i(m.LOGGED_OUT);
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, b.f21246l, 6, (Object) null);
        }

        public void b() {
            a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, a.f21245l, 4, (Object) null);
        }
    }

    private static final class l {

        /* renamed from: a  reason: collision with root package name */
        private j f21247a;

        /* renamed from: b  reason: collision with root package name */
        private gc.a f21248b;

        public final j a() {
            return this.f21247a;
        }

        public final gc.a b() {
            return this.f21248b;
        }

        public final void c(j jVar) {
            this.f21247a = jVar;
        }

        public final void d(gc.a aVar) {
            this.f21248b = aVar;
        }
    }

    public enum m {
        NONE,
        ERROR,
        PENDING_AUTH,
        INITIALIZED_AUTH,
        PENDING_UNAUTH,
        INITIALIZED_UNAUTH,
        PENDING_LOG_OUT,
        LOGGED_OUT
    }

    public /* synthetic */ class n {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f21249a;

        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.ngapp.dependencies.liveperson.d$m[] r0 = com.ngapp.dependencies.liveperson.d.m.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.NONE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.ERROR     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.LOGGED_OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_LOG_OUT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_AUTH     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.PENDING_UNAUTH     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.INITIALIZED_UNAUTH     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                com.ngapp.dependencies.liveperson.d$m r1 = com.ngapp.dependencies.liveperson.d.m.INITIALIZED_AUTH     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                f21249a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ngapp.dependencies.liveperson.d.n.<clinit>():void");
        }
    }

    static final class o extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f21250l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f21251m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(String str, String str2) {
            super(0);
            this.f21250l = str;
            this.f21251m = str2;
        }

        @NotNull
        public final String invoke() {
            String str = this.f21250l;
            String str2 = this.f21251m;
            return "EngagementAttribute - {" + str + ", " + str2 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
    }

    static final class p extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f21252l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f21253m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(String str, String str2) {
            super(0);
            this.f21252l = str;
            this.f21253m = str2;
        }

        @NotNull
        public final String invoke() {
            String str = this.f21252l;
            String str2 = this.f21253m;
            return "EntryPoint - {" + str + ", " + str2 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
    }

    static final class q extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final q f21254l = new q();

        q() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "MfLivePerson.getEngagement()";
        }
    }

    static final class r extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f21255l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ b f21256m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(String str, b bVar) {
            super(0);
            this.f21255l = str;
            this.f21256m = bVar;
        }

        @NotNull
        public final String invoke() {
            String str = this.f21255l;
            b bVar = this.f21256m;
            return "Handle deep link for LP conversation " + str + " - conversationData " + bVar;
        }
    }

    static final class s extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f21257l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s(d dVar) {
            super(0);
            this.f21257l = dVar;
        }

        @NotNull
        public final String invoke() {
            int f10 = this.f21257l.f21197g;
            long g10 = this.f21257l.f21198h;
            return "MfLivePerson.handleError() errorCount " + f10 + " last errorTimestamp " + g10;
        }
    }

    static final class t extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f21258l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        t(d dVar) {
            super(0);
            this.f21258l = dVar;
        }

        @NotNull
        public final String invoke() {
            String name = this.f21258l.w().name();
            return "MfLivePerson.initLivePersonSdk() - " + name;
        }
    }

    static final class u extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final u f21259l = new u();

        u() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "InitLivePersonCallBack - Pending logout";
        }
    }

    static final class v extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final v f21260l = new v();

        v() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "InitLivePersonCallBack - Already pending init";
        }
    }

    static final class w extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final w f21261l = new w();

        w() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "InitLivePersonCallBack - lastAccountNumber is null unexpectedly";
        }
    }

    static final class x extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final x f21262l = new x();

        x() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "InitLivePersonCallBack - lastAccountNumber is null unexpectedly";
        }
    }

    public static final class y extends a.C0269a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f21263a;

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21264l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "onConversationStarted() with no id";
            }
        }

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ sa.z f21265l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f21266m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(sa.z zVar, String str) {
                super(0);
                this.f21265l = zVar;
                this.f21266m = str;
            }

            @NotNull
            public final String invoke() {
                sa.z zVar = this.f21265l;
                String name = zVar != null ? zVar.name() : null;
                String str = this.f21266m;
                return "MfLivePerson.onError(" + name + ", " + str + ")";
            }
        }

        static final class c extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final c f21267l = new c();

            c() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePerson.onTokenExpired()";
            }
        }

        y(d dVar) {
            this.f21263a = dVar;
        }

        public void onTokenExpired() {
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, c.f21267l, 6, (Object) null);
            this.f21263a.I();
        }

        public void p(g7.a aVar) {
            String b10;
            if (aVar == null || (b10 = aVar.b()) == null) {
                a3.J(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f21264l, 6, (Object) null);
                return;
            }
            d.f21187l.g(b10);
        }

        public void t(sa.z zVar, String str) {
            a3.M(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new b(zVar, str), 4, (Object) null);
            this.f21263a.y();
        }
    }

    public static final class z extends f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f21268a;

        static final class a extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f21269l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "MfLivePerson.reconnect()";
            }
        }

        z(d dVar) {
            this.f21268a = dVar;
        }

        public void b(retrofit2.u<le.x> uVar) {
            String str;
            le.x a10;
            super.b(uVar);
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, a.f21269l, 6, (Object) null);
            d dVar = this.f21268a;
            if (uVar == null || (a10 = uVar.a()) == null) {
                str = null;
            } else {
                str = a10.a();
            }
            pb.a.m(dVar.u(str));
        }
    }

    public static /* synthetic */ void A(d dVar, h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = new h();
        }
        dVar.z(hVar);
    }

    private final a0 B(h hVar) {
        return new a0(this, hVar);
    }

    public static /* synthetic */ void D(d dVar, k kVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            kVar = new k();
        }
        dVar.C(kVar);
    }

    /* access modifiers changed from: private */
    public final void E(m mVar) {
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e0(this, mVar), 6, (Object) null);
        this.f21194d = mVar;
        b(new f0(this, mVar));
    }

    /* access modifiers changed from: private */
    public final void G(String str) {
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, g0.f21227l, 6, (Object) null);
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new sc.q(this, str));
    }

    /* access modifiers changed from: private */
    public static final void H(d dVar, String str, Task task) {
        if (task.isSuccessful()) {
            String str2 = (String) task.getResult();
            h0 h0Var = new h0();
            Application applicationInstance = com.ngapp.a.R.a().getApplicationInstance();
            if (applicationInstance != null) {
                pb.a.n(f21187l.f().a(), applicationInstance.getPackageName(), str2, dVar.u(str), h0Var);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void I() {
        this.f21193c.m(this.f21200j);
    }

    /* access modifiers changed from: private */
    public final e J() {
        Uri uri = f21188m;
        if (uri != null) {
            return x(uri);
        }
        return new e(C0293d.INVALID_DEEP_LINK, (String) null, 2, (DefaultConstructorMarker) null);
    }

    private final void K(Uri uri) {
        f21188m = uri;
    }

    private final void s(JSONArray jSONArray, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(str, str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(SessionDescription.ATTR_TYPE, "ctmrinfo");
        jSONObject2.put("info", jSONObject);
        jSONArray.put(jSONObject2);
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new o(str, str2), 6, (Object) null);
    }

    private final void t(JSONArray jSONArray, String str, String str2) {
        jSONArray.put(str + ":" + str2);
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new p(str, str2), 6, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void y() {
        long j10;
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new s(this), 6, (Object) null);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f21198h > ((long) this.f21199i)) {
            this.f21197g = 0;
        }
        if (this.f21197g < 7) {
            Handler handler = ld.f0.M;
            sc.r rVar = new sc.r(this);
            int i10 = this.f21197g;
            if (i10 > 0) {
                j10 = ((long) ((float) Math.pow((double) 2.0f, (double) (i10 - 1)))) * ((long) 1000);
            } else {
                j10 = 0;
            }
            handler.postDelayed(rVar, j10);
        }
        this.f21197g++;
        this.f21198h = currentTimeMillis;
    }

    public final void C(@NotNull k kVar) {
        a3 a3Var = a3.f30956a;
        com.pokerstars.mf.f fVar = com.pokerstars.mf.f.LIVE_PERSON;
        a3.J(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, b0.f21212l, 6, (Object) null);
        if (this.f21194d != m.LOGGED_OUT) {
            a aVar = f21187l;
            aVar.i(m.PENDING_LOG_OUT);
            this.f21195e = new l();
            String a10 = aVar.f().a();
            String b10 = aVar.f().b();
            if (a10 != null && b10 != null) {
                a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, c0.f21214l, 6, (Object) null);
                pb.a.k(ld.f0.y0(), a10, b10, true, com.liveperson.infra.r.ALL, kVar);
                return;
            }
            return;
        }
        a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, d0.f21215l, 6, (Object) null);
        kVar.a();
    }

    @NotNull
    public final k7.a u(String str) {
        k7.b bVar;
        if (str != null) {
            bVar = k7.b.AUTH;
        } else {
            bVar = k7.b.UN_AUTH;
        }
        k7.a aVar = new k7.a(bVar);
        if (str != null) {
            aVar.k(str);
        }
        return aVar;
    }

    public final void v(@NotNull fc.a aVar, @NotNull String str) {
        String str2;
        boolean z10;
        String str3;
        String str4;
        a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, q.f21254l, 6, (Object) null);
        UserInfo F2 = MfRAMService.R1().F2();
        String localeCode = Configuration.getLocaleCode();
        JSONArray jSONArray = new JSONArray();
        t(jSONArray, "src", str);
        t(jSONArray, "lang", localeCode);
        t(jSONArray, "scheme", "pokerstarscasinouk");
        t(jSONArray, "currency", ld.f0.A0().I0());
        t(jSONArray, "lc", tf.q.f39874p0.c().o());
        t(jSONArray, Attributes.COUNTRY, MfRAMService.R1().M1());
        JSONArray jSONArray2 = new JSONArray();
        if (F2 != null) {
            for (PYRUserFlags pYRUserFlags : f21190o) {
                if (F2.hasUserFlag(pYRUserFlags)) {
                    t(jSONArray, "cf", pYRUserFlags.name().substring(7));
                }
            }
            for (PYRUserPrivileges pYRUserPrivileges : f21191p) {
                if (F2.hasUserPrivileges(pYRUserPrivileges)) {
                    t(jSONArray, "cf", pYRUserPrivileges.name().substring(7));
                }
            }
            if (F2.hasUserPrivileges(PYRUserPrivileges.PYRPRV_Vip) || F2.hasUserPrivileges(PYRUserPrivileges.PYRPRV_CasinoVIP) || F2.hasUserPrivileges(PYRUserPrivileges.PYRPRV_SportsVip)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                str3 = "VIP";
            } else {
                str3 = "Standard";
            }
            s(jSONArray2, "cStatus", str3);
            if (F2.hasUserFlag(PYRUserFlags.PYRFLG_CashBanned)) {
                str4 = "Yes";
            } else {
                str4 = "No";
            }
            s(jSONArray2, "cType", str4);
            s(jSONArray2, "userName", F2.getUserId());
        }
        s(jSONArray2, "accountName", tf.q.f39874p0.c().o());
        s(jSONArray2, "companyBranch", Configuration.getIpCountryCode());
        s(jSONArray2, "storeZipCode", localeCode);
        s(jSONArray2, "storeNumber", "pokerstarscasinouk");
        ArrayList arrayList = new ArrayList();
        if (F2 != null) {
            str2 = F2.getUserId();
        } else {
            str2 = null;
        }
        arrayList.add(new bc.c(str2, f21187l.f().c()));
        ec.a.a(ld.f0.y0(), arrayList, new dc.b("Mobile App", jSONArray, jSONArray2), aVar);
    }

    @NotNull
    public final m w() {
        return this.f21194d;
    }

    @NotNull
    public final e x(@NotNull Uri uri) {
        b bVar;
        String a10;
        C0293d dVar;
        C0293d dVar2;
        UserInfo F2;
        String queryParameter = uri.getQueryParameter("conversationId");
        K((Uri) null);
        c c10 = f21187l.c();
        if (c10 != null) {
            bVar = c10.b(queryParameter);
        } else {
            bVar = null;
        }
        a3.J(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new r(queryParameter, bVar), 6, (Object) null);
        if (!(bVar == null || (a10 = bVar.a()) == null)) {
            boolean z10 = true;
            boolean z11 = !a10.equals("LP_SHARED_NOT_LOGGED_IN_USER_NAME");
            if (!z11 || !MfRAMService.J2() || (F2 = MfRAMService.R1().F2()) == null) {
                z10 = false;
            } else if (!Intrinsics.a(a10, F2.getWebId())) {
                return new e(C0293d.WRONG_USER, (String) null, 2, (DefaultConstructorMarker) null);
            }
            switch (n.f21249a[this.f21194d.ordinal()]) {
                case 1:
                case 2:
                    if (!z11) {
                        return new e(C0293d.CAN_SHOW, a10);
                    }
                    if (z10) {
                        dVar = C0293d.CAN_SHOW;
                    } else {
                        dVar = C0293d.NEED_LOGIN;
                    }
                    return new e(dVar, a10);
                case 3:
                case 4:
                case 5:
                case 6:
                    K(uri);
                    return new e(C0293d.SHOW_LATER, (String) null, 2, (DefaultConstructorMarker) null);
                case 7:
                    if (z11) {
                        dVar2 = C0293d.NEED_LOGIN;
                    } else {
                        dVar2 = C0293d.CAN_SHOW;
                    }
                    return new e(dVar2, a10);
                case 8:
                    if (z10) {
                        return new e(C0293d.CAN_SHOW, a10);
                    }
                    break;
            }
        }
        return new e(C0293d.INVALID_DEEP_LINK, (String) null, 2, (DefaultConstructorMarker) null);
    }

    public final void z(@NotNull h hVar) {
        m mVar;
        a3 a3Var = a3.f30956a;
        com.pokerstars.mf.f fVar = com.pokerstars.mf.f.LIVE_PERSON;
        a3.J(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new t(this), 6, (Object) null);
        Unit unit = null;
        switch (n.f21249a[this.f21194d.ordinal()]) {
            case 1:
            case 2:
            case 3:
                a aVar = f21187l;
                if (Authentication.isLoggedIn()) {
                    mVar = m.PENDING_AUTH;
                } else {
                    mVar = m.PENDING_UNAUTH;
                }
                aVar.i(mVar);
                this.f21195e.c(B(hVar));
                j a10 = this.f21195e.a();
                if (a10 == null) {
                    return;
                }
                if (this.f21194d == m.PENDING_AUTH) {
                    this.f21193c.m(a10);
                    return;
                } else {
                    a10.b((retrofit2.u<le.x>) null);
                    return;
                }
            case 4:
                a3.M(a3Var, this, fVar, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, u.f21259l, 4, (Object) null);
                hVar.b();
                return;
            case 5:
            case 6:
                a3.M(a3Var, this, fVar, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, v.f21260l, 4, (Object) null);
                hVar.b();
                return;
            case 7:
                if (f21187l.f().a() != null) {
                    hVar.a((String) null, this.f21195e.b());
                    unit = Unit.f39065a;
                }
                if (unit == null) {
                    a3.F(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, w.f21261l, 6, (Object) null);
                    hVar.b();
                    return;
                }
                return;
            case 8:
                if (f21187l.f().a() != null) {
                    this.f21195e.c(B(hVar));
                    j a11 = this.f21195e.a();
                    if (a11 != null) {
                        this.f21193c.m(a11);
                        unit = Unit.f39065a;
                    }
                    if (unit == null) {
                        a3.F(a3Var, this, fVar, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, x.f21262l, 4, (Object) null);
                        hVar.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    public static final class a {

        static final class b extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f21206l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(0);
                this.f21206l = str;
            }

            @NotNull
            public final String invoke() {
                String str = this.f21206l;
                return "conversationsString - " + str;
            }
        }

        static final class c extends kotlin.jvm.internal.t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f21207l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(String str) {
                super(0);
                this.f21207l = str;
            }

            @NotNull
            public final String invoke() {
                String str = this.f21207l;
                return "saveConversationId() newConversationsString - " + str;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SharedPreferences e() {
            return ld.f0.y0().getSharedPreferences("MfLivePerson", 0);
        }

        /* access modifiers changed from: private */
        public final void g(String str) {
            boolean z10;
            UserInfo F2;
            if (str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                c c10 = c();
                String str2 = null;
                if (c10 == null) {
                    c10 = new c((HashMap) null, 1, (DefaultConstructorMarker) null);
                }
                MfRAMService R1 = MfRAMService.R1();
                if (!(R1 == null || (F2 = R1.F2()) == null)) {
                    str2 = F2.getWebId();
                }
                c10.a(str, str2);
                String R = w1.R(c10);
                a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(R), 6, (Object) null);
                e().edit().putString("conversations", R).apply();
            }
        }

        /* access modifiers changed from: private */
        public final void i(m mVar) {
            d c10 = b.f21182a.c();
            if (c10 != null) {
                c10.E(mVar);
            }
        }

        public final c c() {
            String string = e().getString("conversations", (String) null);
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.LIVE_PERSON, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new b(string), 6, (Object) null);
            if (string != null) {
                return (c) w1.l(string, c.class);
            }
            return null;
        }

        public final String d() {
            return d.f21189n;
        }

        @NotNull
        public final C0292a f() {
            C0292a i10 = d.f21192q;
            if (i10 != null) {
                return i10;
            }
            d.f21192q = new C0292a((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
            JsonObject u10 = w1.u(MfLobbyService.n1().t0(), "live-person");
            C0292a i11 = d.f21192q;
            if (i11 != null) {
                i11.e(u10);
            }
            return d.f21192q;
        }

        public final void h(String str) {
            d.f21189n = str;
        }

        /* renamed from: com.ngapp.dependencies.liveperson.d$a$a  reason: collision with other inner class name */
        public static final class C0292a {

            /* renamed from: a  reason: collision with root package name */
            private String f21202a;

            /* renamed from: b  reason: collision with root package name */
            private String f21203b;

            /* renamed from: c  reason: collision with root package name */
            private String f21204c;
            @NotNull

            /* renamed from: d  reason: collision with root package name */
            private String f21205d;

            public C0292a() {
                this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
            }

            public C0292a(String str, String str2, String str3, @NotNull String str4) {
                this.f21202a = str;
                this.f21203b = str2;
                this.f21204c = str3;
                this.f21205d = str4;
            }

            public final String a() {
                return this.f21203b;
            }

            public final String b() {
                return this.f21202a;
            }

            public final String c() {
                return this.f21204c;
            }

            @NotNull
            public final String d() {
                return this.f21205d;
            }

            public final void e(JsonElement jsonElement) {
                if (jsonElement != null) {
                    this.f21202a = w1.z(jsonElement, RemoteConfigConstants.RequestFieldKey.APP_ID);
                    this.f21203b = w1.z(jsonElement, "accountNumber");
                    this.f21204c = w1.z(jsonElement, "issuerUrl");
                    String z10 = w1.z(jsonElement, "oauthSuffix");
                    if (z10 == null) {
                        z10 = "";
                    }
                    this.f21205d = z10;
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0292a)) {
                    return false;
                }
                C0292a aVar = (C0292a) obj;
                return Intrinsics.a(this.f21202a, aVar.f21202a) && Intrinsics.a(this.f21203b, aVar.f21203b) && Intrinsics.a(this.f21204c, aVar.f21204c) && Intrinsics.a(this.f21205d, aVar.f21205d);
            }

            public int hashCode() {
                String str = this.f21202a;
                int i10 = 0;
                int hashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.f21203b;
                int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.f21204c;
                if (str3 != null) {
                    i10 = str3.hashCode();
                }
                return ((hashCode2 + i10) * 31) + this.f21205d.hashCode();
            }

            @NotNull
            public String toString() {
                String str = this.f21202a;
                String str2 = this.f21203b;
                String str3 = this.f21204c;
                String str4 = this.f21205d;
                return "LivePersonInfo(appId=" + str + ", accountNumber=" + str2 + ", issuerUrl=" + str3 + ", oauthSuffix=" + str4 + ")";
            }

            /* JADX INFO: this call moved to the top of the method (can break code semantics) */
            public /* synthetic */ C0292a(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? "" : str4);
            }
        }
    }
}
