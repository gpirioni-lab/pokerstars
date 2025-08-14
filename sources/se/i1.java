package se;

import android.net.Uri;
import com.google.gson.GsonBuilder;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.UrlResolver;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import le.q;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.u;
import retrofit2.v;
import we.j;
import we.n0;
import we.p1;
import wo.k;

public final class i1 {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f28208m = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static i1 f28209n;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public long f28210a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f28211b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public String f28212c;

    /* renamed from: d  reason: collision with root package name */
    private Function0<Unit> f28213d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public j1 f28214e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f28215f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f28216g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public long f28217h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public TimerTask f28218i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final Timer f28219j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final b f28220k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final UrlResolver.Listener f28221l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final i1 b() {
            if (i1.f28209n == null && k1.ANDROID_IDP_CLIENT.on()) {
                i1.f28209n = new i1();
            }
            return i1.f28209n;
        }

        @NotNull
        public final Map<String, String> a() {
            Map<String, String> z10 = n0.z(j1.f28239a.a());
            z10.put("X-FI-PS-SITE-ID", String.valueOf(Configuration.getSiteId().swigValue()));
            z10.put("X-FI-PS-INSTALL-ID", Configuration.getInstallId());
            z10.put("X-FI-PS-BRAND-ID", String.valueOf(Configuration.getBrand().swigValue()));
            z10.put("X-FI-PS-PLATFORM-ID", String.valueOf(Configuration.getClientPlatform().swigValue()));
            z10.put("X-FI-PS-PRODUCT-ID", String.valueOf(Configuration.getProductId().swigValue()));
            z10.put("X-FI-PS-DEVICE-ID", String.valueOf(Configuration.getClientDevice().swigValue()));
            z10.put("X-FI-PS-OS-ID", String.valueOf(Configuration.getClientOS().swigValue()));
            z10.put("X-FI-PS-MAC-ADDRESS", Configuration.getMacAddress());
            z10.put("X-FI-PS-ROUTER-MAC-ADDRESS", Configuration.getMacAddress());
            z10.put("X-FI-PS-VOLUME-LABEL", Configuration.getDiscVolumeLabel());
            return z10;
        }

        public final void c(@NotNull String str, @NotNull String str2) {
            i1 b10 = b();
            if (b10 != null) {
                b10.A(str, str2);
            }
        }
    }

    public static final class b extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i1 f28222a;

        b(i1 i1Var) {
            this.f28222a = i1Var;
        }

        public void onLogout(long j10) {
            this.f28222a.B();
            this.f28222a.f28215f = null;
            this.f28222a.f28216g = null;
            this.f28222a.E();
        }
    }

    public static final class c implements retrofit2.d<q> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f28223a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i1 f28224b;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f28225l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "onResponse() Client is logged out";
            }
        }

        static final class b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ u<q> f28226l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(u<q> uVar) {
                super(0);
                this.f28226l = uVar;
            }

            @NotNull
            public final String invoke() {
                u<q> uVar = this.f28226l;
                return "onResponse() web auth params -> " + uVar;
            }
        }

        /* renamed from: se.i1$c$c  reason: collision with other inner class name */
        static final class C0429c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ q f28227l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0429c(q qVar) {
                super(0);
                this.f28227l = qVar;
            }

            @NotNull
            public final String invoke() {
                Long b10 = this.f28227l.b();
                return "onResponse() timeout: " + b10 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
            }
        }

        public static final class d extends TimerTask {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ i1 f28228a;

            d(i1 i1Var) {
                this.f28228a = i1Var;
            }

            public void run() {
                this.f28228a.D();
            }
        }

        c(boolean z10, i1 i1Var) {
            this.f28223a = z10;
            this.f28224b = i1Var;
        }

        public void onFailure(@NotNull retrofit2.b<q> bVar, @NotNull Throwable th2) {
            i1 i1Var = this.f28224b;
            String message = th2.getMessage();
            i1Var.y("requestToken onFailure: " + message);
        }

        public void onResponse(@NotNull retrofit2.b<q> bVar, @NotNull u<q> uVar) {
            long j10;
            if (this.f28223a || this.f28224b.f28218i != null) {
                a3 a3Var = a3.f30956a;
                com.pokerstars.mf.f fVar = com.pokerstars.mf.f.IDP_CLIENT;
                a3.f(a3Var, this, fVar, a3.q(Boolean.valueOf(uVar.f())), (com.pokerstars.mf.f[]) null, new b(uVar), 4, (Object) null);
                if (uVar.f()) {
                    q a10 = uVar.a();
                    if (a10 != null) {
                        i1 i1Var = this.f28224b;
                        a3.f(a3Var, this, fVar, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0429c(a10), 6, (Object) null);
                        if (!p1.u(a10.a())) {
                            i1Var.y("Access token is invalid");
                        } else {
                            i1Var.f28215f = a10.a();
                        }
                        if (!p1.u(a10.c())) {
                            i1Var.y("Refresh token is invalid");
                        } else {
                            i1Var.f28216g = a10.c();
                        }
                        if (p1.u(a10.a()) && p1.u(a10.c())) {
                            i1Var.z("Access and refresh tokens are received");
                        }
                        long d10 = i1Var.f28217h;
                        Long b10 = a10.b();
                        if (b10 != null) {
                            long longValue = b10.longValue();
                            if (longValue > 0) {
                                if (longValue > i1Var.f28217h) {
                                    j10 = longValue - i1Var.f28217h;
                                } else {
                                    j10 = longValue / ((long) 2);
                                }
                                d10 = j10;
                            }
                        }
                        i1Var.E();
                        i1Var.f28218i = new d(i1Var);
                        TimerTask e10 = i1Var.f28218i;
                        if (e10 != null) {
                            i1Var.f28219j.schedule(e10, d10 * ((long) 1000));
                            return;
                        }
                        return;
                    }
                    return;
                }
                i1 i1Var2 = this.f28224b;
                int b11 = uVar.b();
                String g10 = uVar.g();
                i1Var2.y("Login failed (" + b11 + ") : " + g10);
                return;
            }
            a3.f(a3.f30956a, this, com.pokerstars.mf.f.IDP_CLIENT, a3.q(Boolean.valueOf(uVar.f())), (com.pokerstars.mf.f[]) null, a.f28225l, 4, (Object) null);
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28229l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f28229l = str;
        }

        @NotNull
        public final String invoke() {
            return this.f28229l;
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28230l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.f28230l = str;
        }

        @NotNull
        public final String invoke() {
            return this.f28230l;
        }
    }

    static final class f extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i1 f28231l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f28232m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ String f28233n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(i1 i1Var, String str, String str2) {
            super(0);
            this.f28231l = i1Var;
            this.f28232m = str;
            this.f28233n = str2;
        }

        public final void invoke() {
            this.f28231l.A(this.f28232m, this.f28233n);
        }
    }

    public static final class g implements retrofit2.d<ResponseBody> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i1 f28234a;

        g(i1 i1Var) {
            this.f28234a = i1Var;
        }

        public void onFailure(@NotNull retrofit2.b<ResponseBody> bVar, @NotNull Throwable th2) {
            i1 i1Var = this.f28234a;
            String message = th2.getMessage();
            i1Var.y("logout onFailure: " + message);
        }

        public void onResponse(@NotNull retrofit2.b<ResponseBody> bVar, @NotNull u<ResponseBody> uVar) {
            if (uVar.f()) {
                this.f28234a.z("Logout done");
                return;
            }
            i1 i1Var = this.f28234a;
            int b10 = uVar.b();
            String g10 = uVar.g();
            i1Var.y("Logout failed (" + b10 + ") : " + g10);
        }
    }

    public static final class h extends UrlResolver.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i1 f28235a;

        h(i1 i1Var) {
            this.f28235a = i1Var;
        }

        public void onUrlResolved(long j10, @NotNull String str) {
            boolean z10;
            boolean z11;
            if (this.f28235a.f28210a == j10) {
                this.f28235a.f28210a = -1;
                if (!p1.u(str)) {
                    MfLobbyService.n1().h1("https://api.starsweb.io");
                }
                Uri safeParseUri = UrlUtils.safeParseUri(com.pokerstars.mf.f.IDP_CLIENT.getValue(), str);
                i1 i1Var = this.f28235a;
                String scheme = safeParseUri.getScheme();
                String host = safeParseUri.getHost();
                i1Var.f28211b = scheme + "://" + host;
                j.f(p1.u(this.f28235a.f28211b));
                String path = safeParseUri.getPath();
                if (path != null) {
                    this.f28235a.f28212c = path;
                }
                String i12 = MfLobbyService.n1().i1("oauth2");
                boolean z12 = true;
                if (this.f28235a.f28212c.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (i12.length() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11 && !s.b0(this.f28235a.f28212c, '/', false, 2, (Object) null)) {
                        i1 i1Var2 = this.f28235a;
                        String a10 = i1Var2.f28212c;
                        i1Var2.f28212c = a10 + "/";
                    }
                }
                i1 i1Var3 = this.f28235a;
                String a11 = i1Var3.f28212c;
                i1Var3.f28212c = a11 + i12;
                if (this.f28235a.f28212c.length() <= 0) {
                    z12 = false;
                }
                if (z12 && !s.b0(this.f28235a.f28212c, '/', false, 2, (Object) null)) {
                    i1 i1Var4 = this.f28235a;
                    String a12 = i1Var4.f28212c;
                    i1Var4.f28212c = a12 + "/";
                }
                i1 i1Var5 = this.f28235a;
                String g10 = i1Var5.f28211b;
                String a13 = this.f28235a.f28212c;
                i1Var5.z("REST API url : " + g10 + ", path: " + a13);
                String g11 = this.f28235a.f28211b;
                if (g11 != null) {
                    i1 i1Var6 = this.f28235a;
                    if (i1Var6.f28214e == null) {
                        i1Var6.f28214e = (j1) new v.b().g(n0.f()).b(k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c(g11).e().b(j1.class);
                    }
                }
                this.f28235a.C();
            }
        }

        public void onUrlResolvedError(@NotNull Error error) {
            i1 i1Var = this.f28235a;
            String message = error.getMessage();
            i1Var.y("onUrlResolvedError: " + message);
        }
    }

    public i1() {
        this.f28210a = -1;
        this.f28212c = "oauth2";
        this.f28217h = 60;
        this.f28219j = new Timer();
        this.f28220k = new b(this);
        this.f28221l = new h(this);
        this.f28210a = UrlResolver.resolveUrl("starsweb_api");
        this.f28217h = MfLobbyService.n1().j1(60L).longValue();
    }

    /* access modifiers changed from: private */
    public final void A(String str, String str2) {
        if (!p1.u(this.f28211b)) {
            this.f28213d = new f(this, str, str2);
            return;
        }
        z("Request login");
        String str3 = "grant_type=password&username=" + Uri.encode(str) + "&password=" + Uri.encode(str2);
        j1 j1Var = this.f28214e;
        if (j1Var != null) {
            retrofit2.b<q> b10 = j1Var.b(this.f28212c + "token", f28208m.a(), str3);
            if (b10 != null) {
                b10.enqueue(x(true));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void B() {
        j1 j1Var;
        z("Request logout");
        String str = this.f28216g;
        if (str != null && (j1Var = this.f28214e) != null) {
            retrofit2.b<ResponseBody> a10 = j1Var.a(this.f28212c + "revoke", j1.f28239a.a(), "token=" + Uri.encode(str));
            if (a10 != null) {
                a10.enqueue(new g(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void C() {
        Function0<Unit> function0 = this.f28213d;
        if (function0 != null) {
            function0.invoke();
        }
        this.f28213d = null;
    }

    /* access modifiers changed from: private */
    public final void D() {
        z("Refresh token");
        j1 j1Var = this.f28214e;
        if (j1Var != null) {
            retrofit2.b<q> b10 = j1Var.b(this.f28212c + "token", j1.f28239a.a(), "grant_type=refresh_token&refresh_token=" + this.f28216g);
            if (b10 != null) {
                b10.enqueue(x(false));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void E() {
        TimerTask timerTask = this.f28218i;
        if (timerTask != null) {
            timerTask.cancel();
            this.f28218i = null;
        }
    }

    private final retrofit2.d<q> x(boolean z10) {
        return new c(z10, this);
    }

    /* access modifiers changed from: private */
    public final void y(String str) {
        a3.F(a3.f30956a, this, com.pokerstars.mf.f.IDP_CLIENT, com.pokerstars.mf.e.ERROR, (com.pokerstars.mf.f[]) null, new d(str), 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void z(String str) {
        a3.J(a3.f30956a, this, com.pokerstars.mf.f.IDP_CLIENT, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new e(str), 6, (Object) null);
    }
}
