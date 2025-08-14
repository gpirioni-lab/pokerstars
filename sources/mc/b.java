package mc;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.deeplink.DeepLinkResult;
import com.pokerstars.mf.a3;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.mpsrvConstants;
import gf.p;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class b implements gf.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f27075a;

    /* renamed from: b  reason: collision with root package name */
    private final p f27076b;

    /* renamed from: c  reason: collision with root package name */
    private AppsFlyerConversionListener f27077c;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f27078a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.appsflyer.deeplink.DeepLinkResult$Status[] r0 = com.appsflyer.deeplink.DeepLinkResult.Status.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.appsflyer.deeplink.DeepLinkResult$Status r1 = com.appsflyer.deeplink.DeepLinkResult.Status.FOUND     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.appsflyer.deeplink.DeepLinkResult$Status r1 = com.appsflyer.deeplink.DeepLinkResult.Status.NOT_FOUND     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f27078a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: mc.b.a.<clinit>():void");
        }
    }

    /* renamed from: mc.b$b  reason: collision with other inner class name */
    public static final class C0391b implements AppsFlyerConversionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f27079a;

        /* renamed from: mc.b$b$a */
        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ Map<String, String> f27080l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ String f27081m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Map<String, String> map, String str) {
                super(0);
                this.f27080l = map;
                this.f27081m = str;
            }

            @NotNull
            public final String invoke() {
                Map<String, String> map = this.f27080l;
                String str = this.f27081m;
                return "onAppOpenAttribution: deep link conversionData - " + map + " appsFlyerId: " + str;
            }
        }

        /* renamed from: mc.b$b$b  reason: collision with other inner class name */
        static final class C0392b extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f27082l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0392b(String str) {
                super(0);
                this.f27082l = str;
            }

            @NotNull
            public final String invoke() {
                String str = this.f27082l;
                return "Error onAttributionFailure: " + str;
            }
        }

        /* renamed from: mc.b$b$c */
        static final class c extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f27083l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(String str) {
                super(0);
                this.f27083l = str;
            }

            @NotNull
            public final String invoke() {
                String str = this.f27083l;
                return "Error onConversionDataFail: " + str;
            }
        }

        /* renamed from: mc.b$b$d */
        static final class d extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final d f27084l = new d();

            d() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "onConversionDataSuccess";
            }
        }

        C0391b(String str) {
            this.f27079a = str;
        }

        /* access modifiers changed from: private */
        public static final void b(Map map, String str) {
            f0.A0().A = p1.D(map);
            Map<String, String> map2 = f0.A0().A;
            if (map2 != null) {
                if (r.B(mpsrvConstants.PYRC2LTrue, map2.get("is_first_launch"), true)) {
                    String str2 = map2.get("af_dp");
                    if (p1.u(str2)) {
                        f0.A0().F1(UrlUtils.safeParseUri("App.setDeepLink()", str2), (Fragment) null);
                    }
                }
                if (f0.A0().isStarted() && p1.u(str)) {
                    f0 A0 = f0.A0();
                    if (str == null) {
                        str = "";
                    }
                    A0.reportAppsFlyerConversionData(map2, str);
                    f0.A0().A = null;
                }
            }
        }

        public void onAppOpenAttribution(Map<String, String> map) {
            a3.v(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new a(map, this.f27079a), 7, (Object) null);
            if (p1.u(this.f27079a) && map != null) {
                f0.A0().o0(map);
            }
        }

        public void onAttributionFailure(@NotNull String str) {
            a3.R(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new C0392b(str), 7, (Object) null);
        }

        public void onConversionDataFail(@NotNull String str) {
            a3.R(a3.f30956a, this, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(str), 7, (Object) null);
        }

        public void onConversionDataSuccess(Map<String, Object> map) {
            a3.v(a3.f30956a, this, com.pokerstars.mf.f.APPS_FLYER, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, d.f27084l, 6, (Object) null);
            f0.M.post(new c(map, this.f27079a));
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f27085l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.f27085l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f27085l;
            return "Mf - App: UDL DeepLink - " + str;
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f27086l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Deep link value not found";
        }
    }

    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f27087l = new e();

        e() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Deep link not found";
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ DeepLinkResult.Error f27088l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(DeepLinkResult.Error error) {
            super(0);
            this.f27088l = error;
        }

        @NotNull
        public final String invoke() {
            DeepLinkResult.Error error = this.f27088l;
            return "There was an error getting Deep Link data: " + error;
        }
    }

    public b(@NotNull Context context, p pVar) {
        this.f27075a = context;
        this.f27076b = pVar;
        g(context);
    }

    private final AppsFlyerLib f() {
        return AppsFlyerLib.getInstance();
    }

    private final void g(Context context) {
        String str;
        String str2;
        String b10;
        if (this.f27077c == null) {
            AppsFlyerLib f10 = f();
            if (f10 != null) {
                str = f10.getAppsFlyerUID(context);
            } else {
                str = null;
            }
            le.p pVar = le.p.f26979a;
            String str3 = "";
            if (str == null) {
                str2 = str3;
            } else {
                str2 = str;
            }
            pVar.f(str2);
            this.f27077c = new C0391b(str);
            AppsFlyerLib f11 = f();
            if (f11 != null) {
                f11.subscribeForDeepLink(new a(this));
            }
            AppsFlyerLib f12 = f();
            if (f12 != null) {
                p pVar2 = this.f27076b;
                if (!(pVar2 == null || (b10 = pVar2.b()) == null)) {
                    str3 = b10;
                }
                f12.init(str3, this.f27077c, context);
            }
            AppsFlyerLib f13 = f();
            if (f13 != null) {
                f13.start(context);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void h(b bVar, DeepLinkResult deepLinkResult) {
        int i10 = a.f27078a[deepLinkResult.getStatus().ordinal()];
        if (i10 == 1) {
            try {
                String deepLinkValue = deepLinkResult.getDeepLink().getDeepLinkValue();
                if (deepLinkValue == null) {
                    deepLinkValue = deepLinkResult.getDeepLink().values.optString("af_dp");
                }
                a3.v(a3.f30956a, bVar, com.pokerstars.mf.f.DEEP_LINKS, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(deepLinkValue), 6, (Object) null);
                f0.A0().H1(deepLinkValue);
            } catch (Exception unused) {
                a3.v(a3.f30956a, bVar, com.pokerstars.mf.f.DEEP_LINKS, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, d.f27086l, 6, (Object) null);
            }
        } else if (i10 != 2) {
            b bVar2 = bVar;
            a3.k(a3.f30956a, bVar2, com.pokerstars.mf.f.DEEP_LINKS, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new f(deepLinkResult.getError()), 6, (Object) null);
        } else {
            a3.f(a3.f30956a, bVar, com.pokerstars.mf.f.DEEP_LINKS, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, e.f27087l, 6, (Object) null);
        }
    }

    public String a() {
        AppsFlyerLib f10 = f();
        if (f10 != null) {
            return f10.getAppsFlyerUID(this.f27075a);
        }
        return null;
    }

    public void b(@NotNull Map<String, ? extends Object> map) {
        AppsFlyerLib f10 = f();
        if (f10 != null) {
            f10.setAdditionalData(map);
        }
    }

    public void c(String str) {
        AppsFlyerLib f10 = f();
        if (f10 != null) {
            f10.start(this.f27075a, str);
        }
    }

    public void d(@NotNull String str) {
        AppsFlyerLib f10 = f();
        if (f10 != null) {
            f10.updateServerUninstallToken(this.f27075a, str);
        }
    }
}
