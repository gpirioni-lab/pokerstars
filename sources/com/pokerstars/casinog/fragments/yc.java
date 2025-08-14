package com.pokerstars.casinog.fragments;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.MfAuthorizationServiceDelegate;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.MfConfigServiceDelegate;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.b2;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mf.p8;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.v1;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.z;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.BalanceInfo;
import com.pokerstars.mpsrv.BalanceInfoEx;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRClientType;
import com.pokerstars.mpsrv.PYRGeoLocationError;
import com.pokerstars.mpsrv.PYROddsFormat;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.io.IOException;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import ld.f0;
import nf.a;
import tf.q;
import we.g0;
import we.i2;
import we.j;
import we.k2;
import we.l;
import we.p1;

public final class yc extends fe implements a8, nf.e {
    /* access modifiers changed from: private */
    public static final l<String, PYROddsFormat> H0 = new a();
    private ViewTreeObserver.OnGlobalLayoutListener A0;
    /* access modifiers changed from: private */
    public e B0 = null;
    /* access modifiers changed from: private */
    public String C0 = null;
    private p8 D0;
    private MfConfigServiceDelegate E0;
    private boolean F0;
    /* access modifiers changed from: private */
    public boolean G0;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: z0  reason: collision with root package name */
    public final d f24778z0;

    class a extends l<String, PYROddsFormat> {
        a() {
            c("DECIMAL", PYROddsFormat.PYRODF_Decimal);
            c("FRACTION", PYROddsFormat.PYRODF_Fractional);
            c("AMERICAN", PYROddsFormat.PYRODF_American);
        }
    }

    class b extends p8 {
        b() {
        }

        public void c() {
            yc.this.f24778z0.f24786f = "";
        }
    }

    class c extends MfConfigServiceDelegate {
        c() {
        }

        public void g() {
            if (yc.this.G0) {
                yc.this.G0 = false;
                yc.this.f24778z0.m0(0);
                yc.this.f24778z0.f24786f = "";
                yc.this.f24778z0.k0();
            }
        }

        public void h(@NonNull String str, @NonNull String str2) {
            yc.this.f24778z0.f24786f = "";
            yc.this.f24778z0.k0();
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        boolean f24781a;

        /* renamed from: b  reason: collision with root package name */
        boolean f24782b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<yc> f24783c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f24784d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f24785e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public String f24786f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public boolean f24787g;
        @SuppressLint({"unused"})

        /* renamed from: h  reason: collision with root package name */
        private final MfAuthorizationServiceDelegate f24788h;

        /* renamed from: i  reason: collision with root package name */
        private a.C0688a f24789i;

        /* renamed from: j  reason: collision with root package name */
        private String f24790j;
        @SuppressLint({"unused"})

        /* renamed from: k  reason: collision with root package name */
        private final MfCashierServiceDelegate f24791k;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public t6 f24792l;

        class a {
            a() {
            }

            @JavascriptInterface
            public void postMessage(String[] strArr) {
                String[] strArr2;
                if (strArr != null) {
                    try {
                        if (strArr.length > 0) {
                            if (strArr.length > 1) {
                                strArr2 = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
                            } else {
                                strArr2 = null;
                            }
                            d.this.Z(strArr[0], strArr2);
                        }
                    } catch (Throwable th2) {
                        WebViewUtils.reportWebViewException(th2, "SportsLobbyFragment.postMessage()");
                    }
                }
            }
        }

        class b extends MfAuthorizationServiceDelegate {
            b() {
            }

            public void c() {
                if (d.this.f24787g == MfRAMService.R1().O6(PYRClientType.PYRC_Sportsbook)) {
                    d.this.e0();
                }
            }
        }

        class c extends MfCashierServiceDelegate {
            c() {
            }

            public void d(@NonNull BalanceInfo balanceInfo) {
                if (d.this.f24785e) {
                    d.this.f24785e = false;
                    d.this.f0();
                }
            }
        }

        /* renamed from: com.pokerstars.casinog.fragments.yc$d$d  reason: collision with other inner class name */
        class C0349d extends t6 {
            C0349d() {
            }

            public void A() {
                d.this.X();
            }

            public void H(@NonNull String str) {
                d.this.f24785e = true;
            }

            public void J() {
                d.this.f24785e = false;
                d.this.h0("loggedOut");
                d.this.f24781a = false;
            }

            public void L(boolean z10) {
                d.this.A(z10);
            }

            public void P() {
                String str = (String) yc.H0.b(MfRAMService.R1().c2());
                if (str != null && p1.u(str)) {
                    d.this.j0("changeOddsFormat", str);
                }
            }

            public void z() {
                d.this.k0();
            }
        }

        private d() {
            this.f24781a = false;
            this.f24782b = false;
            this.f24783c = new WeakReference<>((Object) null);
            this.f24784d = new a();
            this.f24786f = "";
            this.f24788h = new b();
            this.f24789i = null;
            this.f24790j = null;
            this.f24791k = new c();
            this.f24792l = new C0349d();
        }

        private void D() {
            if (this.f24789i != null && F() != null && F().getUrl() != null && !I()) {
                try {
                    new URL(F().getUrl());
                    if (!URLUtil.isAboutUrl(F().getUrl())) {
                        l0(this.f24789i.b(), this.f24789i.a());
                        this.f24789i = null;
                    }
                } catch (MalformedURLException unused) {
                }
            }
        }

        @Nullable
        private WebView F() {
            yc E = E();
            if (E != null) {
                return E.Z;
            }
            return null;
        }

        /* access modifiers changed from: private */
        public void H(String str) {
            WebView F = F();
            if (F != null) {
                F.evaluateJavascript(str, (ValueCallback) null);
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String K(String str, String str2) {
            return "Mf - Adding document event listener for '" + str + "' via script @ " + str2;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String L(String str, String str2) {
            return "Mf - Adding window event listener for '" + str + "' via script @ " + str2;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String M() {
            return "Mf - sportsbook broker connect JS bridge";
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String N() {
            return "Mf - sportsbook broker disconnect JS bridge";
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void O(MfRAMService mfRAMService, String str) {
            if (p1.u(str)) {
                String J = J(str);
                if (p1.u(J) && !"null".equals(J)) {
                    mfRAMService.p6(W(J));
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void P(String str) {
            String J = J(str);
            if (p1.u(J) && !"null".equals(J)) {
                MfRAMService.R1().k6(Boolean.parseBoolean(J));
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String Q(String str, String[] strArr) {
            return "Mf - jsCallback for '" + str + "' with params: " + Arrays.toString(strArr);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void U(Object obj, Object obj2, Error error) {
            if (error == null) {
                String str = (String) obj2;
                if (str == null) {
                    str = "";
                }
                JsonObject G = w1.G(str);
                if (w1.C(G)) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("LANG", p1.C(w1.z(G, "language")));
                    hashMap.put("BRAND", p1.C(w1.z(G, "brand")));
                    hashMap.put("LCNS", p1.E(w1.z(G, "licenseId"), w.f31752g.toUpperCase(Locale.ROOT)));
                    hashMap.put("SBSG", p1.C(w1.z(G, "signature")));
                    hashMap.put("SBTK", p1.C(w1.z(G, "token")));
                    hashMap.put("WBID", p1.C(w1.z(G, "u")));
                    hashMap.put("SITE", p1.C(w1.z(G, "site")));
                    StringBuilder sb2 = new StringBuilder();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        sb2.append(String.format("document.cookie=\"%s=%s\";", new Object[]{entry.getKey(), entry.getValue()}));
                    }
                    H(sb2.toString());
                    BalanceInfoEx o10 = z.f31853c.o();
                    long realMoneyBalance = o10.getRealMoneyBalance();
                    String charSequence = f1.f(o10, true).toString();
                    j0("loggedIn", String.format(Locale.US, "{balance:%d,balanceStr:%s}", new Object[]{Long.valueOf(realMoneyBalance), charSequence}));
                    this.f24781a = true;
                    f0.M.postDelayed(new kd(this), 200);
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void V(Object obj, Object obj2, Error error) {
            if (error == null) {
                String B = p1.B(obj2);
                if (p1.u(B) && !B.equals(this.f24786f)) {
                    this.f24786f = B;
                    e0();
                }
            }
        }

        /* access modifiers changed from: private */
        public void X() {
            MfWebView mfWebView;
            yc E = E();
            if (E != null) {
                mfWebView = E.Z;
            } else {
                mfWebView = null;
            }
            MfRAMService R1 = MfRAMService.R1();
            if (mfWebView != null) {
                mfWebView.evaluateJavascript("window.App.globals.priceFormat", new bd(this, R1));
                mfWebView.evaluateJavascript("window.App.globals.autoAcceptLowerBetSlipPriceChanges", new cd(this));
            }
        }

        /* access modifiers changed from: private */
        public void Z(@NonNull String str, @Nullable String[] strArr) {
            String str2;
            a3.f30956a.u(this, new ed(str, strArr));
            yc E = E();
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1502330170:
                    if (str.equals("logInRequest")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1240903911:
                    if (str.equals("openWCRequest")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -341917842:
                    if (str.equals("openIceRequest")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -337886896:
                    if (str.equals("closeAzMenu")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 364371207:
                    if (str.equals("triggerShare")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 569225965:
                    if (str.equals("closeYourBets")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 1355610160:
                    if (str.equals("betWinner")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1853541102:
                    if (str.equals("geoComplyResponse")) {
                        c10 = 7;
                        break;
                    }
                    break;
            }
            String str3 = "";
            switch (c10) {
                case 0:
                    if (MfRAMService.R1().B3()) {
                        f0();
                        return;
                    }
                    f0.M.post(new fd(E()));
                    return;
                case 1:
                    f0.M.post(new gd());
                    return;
                case 2:
                    f0.M.post(new hd(E()));
                    return;
                case 3:
                case 5:
                    if (E != null && E.B0 != null) {
                        E.B0.E();
                        return;
                    }
                    return;
                case 4:
                    if (strArr != null && strArr.length > 0) {
                        str3 = strArr[0];
                    }
                    String z10 = w1.z(w1.G(str3), "link");
                    if (E != null) {
                        k2.e(E.getActivity(), z10);
                        return;
                    }
                    return;
                case 6:
                    if (E != null) {
                        Context context = E.getContext();
                        s activity = E.getActivity();
                        gf.l m10 = ff.a.c().m();
                        if (context != null && activity != null && m10 != null) {
                            m10.b(context, activity);
                            return;
                        }
                        return;
                    }
                    return;
                case 7:
                    if (k1.GEO_SERVER_SPORTS_BRIDGE.on()) {
                        if (strArr == null || strArr.length <= 0) {
                            str2 = str3;
                        } else {
                            str2 = strArr[0];
                        }
                        JsonObject G = w1.G(str2);
                        i5.k1(w1.K(G.get("code"), PYRGeoLocationError.PYRGLE_None.swigValue()), w1.O(G.get("msg"), str3));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        private void a0() {
            String str;
            if (this.f24790j != null && F() != null && F().getUrl() != null && this.f24782b && this.f24781a && !I()) {
                if (p1.u(this.f24790j)) {
                    str = this.f24790j;
                } else {
                    str = "OpenBets";
                }
                this.f24790j = str;
                h0(String.format(Locale.US, "betslip:showFloating%s", new Object[]{str}));
                this.f24790j = null;
            }
        }

        private void d0() {
            y("logInRequest");
            y("openWCRequest");
            y("openIceRequest");
            y("geoComplyResponse");
            y("closeAzMenu");
            y("closeYourBets");
            y("triggerShare");
            z("betWinner");
        }

        /* access modifiers changed from: private */
        public void e0() {
            this.f24782b = false;
            yc E = E();
            if (E != null) {
                boolean O6 = MfRAMService.R1().O6(PYRClientType.PYRC_Sportsbook);
                if (O6) {
                    E.t1(this.f24786f);
                } else {
                    String q32 = MfLobbyService.n1().q3();
                    if (!p1.u(q32) || E.getContext() == null) {
                        E.t1(WebComponentsConstants.ABOUT_BLANK);
                    } else {
                        Uri.Builder buildUpon = UrlUtils.safeParseUri("SportsLobbyFragment.reloadUrl()", q32).buildUpon();
                        Point t10 = g0.t(E.getContext());
                        fe.a1(buildUpon, t10.x, t10.y);
                        E.t1(buildUpon.build().toString());
                    }
                }
                this.f24787g = !O6;
            }
        }

        /* access modifiers changed from: private */
        public void k0() {
            yc E;
            String str;
            if (!p1.u(this.f24786f) && (E = E()) != null) {
                if ("sn.sports-mini".equalsIgnoreCase(E.getScreenName())) {
                    str = "bet-of-the-day";
                } else {
                    str = "sportsbook-home";
                }
                g9.n().x(str, PYRWebTokenType.PYRT_None, new id(this));
            }
        }

        /* access modifiers changed from: private */
        public void m0(int i10) {
            yc E = E();
            if (E != null) {
                E.y1(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void A(boolean z10) {
            i0("changeAcceptLowerOdds", Boolean.valueOf(z10));
        }

        /* access modifiers changed from: package-private */
        public void B(yc ycVar) {
            g0(ycVar);
            WebView F = F();
            a3.f30956a.u(this, new zc());
            if (F != null) {
                F.addJavascriptInterface(this.f24784d, "MfBridgeV1");
                if (!MfRAMService.R1().B3()) {
                    CookieManager.getInstance().removeSessionCookies((ValueCallback) null);
                }
            }
            k0();
        }

        /* access modifiers changed from: package-private */
        public void C() {
            WebView F = F();
            a3.f30956a.u(this, new dd());
            if (F != null) {
                F.removeJavascriptInterface("MfBridgeV1");
            }
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public yc E() {
            return this.f24783c.get();
        }

        /* access modifiers changed from: package-private */
        public void G() {
            F();
            d0();
            f0();
            h0("ramReady");
            this.f24782b = true;
            c0();
            b0();
        }

        /* access modifiers changed from: package-private */
        public boolean I() {
            yc E = E();
            if (E == null || !E.f24033f0) {
                return false;
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public String J(@NonNull String str) {
            String C = p1.C(str);
            JsonReader jsonReader = new JsonReader(new StringReader(C));
            try {
                jsonReader.setLenient(true);
                if (jsonReader.peek() != JsonToken.NULL) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        String nextString = jsonReader.nextString();
                        if (nextString != null) {
                            C = nextString;
                        }
                    } else if (jsonReader.peek() == JsonToken.BOOLEAN) {
                        C = String.valueOf(jsonReader.nextBoolean());
                    }
                }
                jsonReader.close();
            } catch (IOException unused) {
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            return C;
            throw th;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.pokerstars.mpsrv.PYROddsFormat} */
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.pokerstars.mpsrv.PYROddsFormat W(java.lang.String r3) {
            /*
                r2 = this;
                com.pokerstars.mpsrv.PYROddsFormat r0 = com.pokerstars.mpsrv.PYROddsFormat.PYRODF_Fractional
                boolean r1 = we.p1.u(r3)
                if (r1 == 0) goto L_0x0019
                we.l r0 = com.pokerstars.casinog.fragments.yc.H0
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r3 = r3.toUpperCase(r1)
                java.lang.Object r3 = r0.a(r3)
                r0 = r3
                com.pokerstars.mpsrv.PYROddsFormat r0 = (com.pokerstars.mpsrv.PYROddsFormat) r0
            L_0x0019:
                com.pokerstars.mf.MfRAMService r3 = com.pokerstars.mf.MfRAMService.R1()
                com.pokerstars.mpsrv.PYROddsFormat r3 = r3.N6(r0)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.yc.d.W(java.lang.String):com.pokerstars.mpsrv.PYROddsFormat");
        }

        /* access modifiers changed from: package-private */
        public void Y() {
            String str;
            WebView F = F();
            if (F != null) {
                str = F.getUrl();
            } else {
                str = null;
            }
            if (!this.f24782b && str != null && !URLUtil.isAboutUrl(str)) {
                G();
            } else if (!MfRAMService.R1().B3() || this.f24781a) {
                D();
                a0();
            } else {
                f0();
            }
            yc E = E();
            if (E != null && E.C0 != null) {
                H(E.C0);
                E.C0 = null;
            }
        }

        /* access modifiers changed from: package-private */
        public void b0() {
            if (this.f24790j == null) {
                this.f24790j = of.a.f39403d.l();
            }
            a0();
        }

        /* access modifiers changed from: package-private */
        public void c0() {
            if (this.f24789i == null) {
                this.f24789i = of.a.f39403d.g();
            }
            D();
        }

        /* access modifiers changed from: package-private */
        public void f0() {
            MfRAMService R1 = MfRAMService.R1();
            if (R1.B3()) {
                R1.v1(PYRWebTokenType.PYRT_RationalWebServices, true, new jd(this));
            }
        }

        /* access modifiers changed from: package-private */
        public void g0(@Nullable yc ycVar) {
            this.f24783c = new WeakReference<>(ycVar);
        }

        /* access modifiers changed from: package-private */
        public void h0(@NonNull String str) {
            j0(str, "null");
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"SameParameterValue"})
        public void i0(@NonNull String str, @Nullable Boolean bool) {
            H(String.format(Locale.US, "(function() { var event = document.createEvent('CustomEvent'); event.initCustomEvent('%s',true,true, %b);document.dispatchEvent(event);})();", new Object[]{str, bool}));
        }

        /* access modifiers changed from: package-private */
        public void j0(@NonNull String str, @NonNull String str2) {
            H(String.format(Locale.US, "(function() { var event = document.createEvent('CustomEvent'); event.initCustomEvent('%s',true,true,'%s');document.dispatchEvent(event);})();", new Object[]{str, str2}));
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Can't wrap try/catch for region: R(7:11|(2:13|(2:16|14))|17|18|19|20|22) */
        /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
            return;
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x007d */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void l0(@androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.Nullable java.lang.String r5) {
            /*
                r3 = this;
                boolean r0 = we.p1.u(r4)
                if (r0 == 0) goto L_0x0084
                com.pokerstars.casinog.fragments.yc r0 = r3.E()
                if (r0 == 0) goto L_0x0084
                android.webkit.WebView r1 = r3.F()     // Catch:{ MalformedURLException -> 0x0084 }
                if (r1 == 0) goto L_0x0084
                java.lang.String r2 = r1.getUrl()     // Catch:{ MalformedURLException -> 0x0084 }
                if (r2 == 0) goto L_0x0084
                java.net.URL r2 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0084 }
                java.lang.String r1 = r1.getUrl()     // Catch:{ MalformedURLException -> 0x0084 }
                r2.<init>(r1)     // Catch:{ MalformedURLException -> 0x0084 }
                java.lang.String r1 = r2.getRef()     // Catch:{ MalformedURLException -> 0x0084 }
                boolean r1 = r4.equalsIgnoreCase(r1)     // Catch:{ MalformedURLException -> 0x0084 }
                if (r1 != 0) goto L_0x0084
                java.lang.String r1 = "SportsLobbyFragment.updateUrlFragment()"
                java.lang.String r2 = r2.toString()     // Catch:{ MalformedURLException -> 0x0084 }
                android.net.Uri r1 = com.pokerstars.mpbba.api.utils.UrlUtils.safeParseUri(r1, r2)     // Catch:{ MalformedURLException -> 0x0084 }
                android.net.Uri$Builder r1 = r1.buildUpon()     // Catch:{ MalformedURLException -> 0x0084 }
                android.net.Uri$Builder r4 = r1.encodedFragment(r4)     // Catch:{ MalformedURLException -> 0x0084 }
                boolean r1 = we.p1.u(r5)     // Catch:{ MalformedURLException -> 0x0084 }
                if (r1 == 0) goto L_0x006b
                android.net.UrlQuerySanitizer r1 = new android.net.UrlQuerySanitizer     // Catch:{ MalformedURLException -> 0x0084 }
                r1.<init>()     // Catch:{ MalformedURLException -> 0x0084 }
                r2 = 1
                r1.setAllowUnregisteredParamaters(r2)     // Catch:{ MalformedURLException -> 0x0084 }
                r1.parseQuery(r5)     // Catch:{ MalformedURLException -> 0x0084 }
                java.util.List r5 = r1.getParameterList()     // Catch:{ MalformedURLException -> 0x0084 }
                java.util.Iterator r5 = r5.iterator()     // Catch:{ MalformedURLException -> 0x0084 }
            L_0x0057:
                boolean r1 = r5.hasNext()     // Catch:{ MalformedURLException -> 0x0084 }
                if (r1 == 0) goto L_0x006b
                java.lang.Object r1 = r5.next()     // Catch:{ MalformedURLException -> 0x0084 }
                android.net.UrlQuerySanitizer$ParameterValuePair r1 = (android.net.UrlQuerySanitizer.ParameterValuePair) r1     // Catch:{ MalformedURLException -> 0x0084 }
                java.lang.String r2 = r1.mParameter     // Catch:{ MalformedURLException -> 0x0084 }
                java.lang.String r1 = r1.mValue     // Catch:{ MalformedURLException -> 0x0084 }
                r4.appendQueryParameter(r2, r1)     // Catch:{ MalformedURLException -> 0x0084 }
                goto L_0x0057
            L_0x006b:
                java.lang.String r5 = r4.toString()     // Catch:{ UnsupportedEncodingException -> 0x007d }
                java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ UnsupportedEncodingException -> 0x007d }
                java.lang.String r1 = r1.name()     // Catch:{ UnsupportedEncodingException -> 0x007d }
                java.lang.String r5 = java.net.URLDecoder.decode(r5, r1)     // Catch:{ UnsupportedEncodingException -> 0x007d }
                r0.t1(r5)     // Catch:{ UnsupportedEncodingException -> 0x007d }
                goto L_0x0084
            L_0x007d:
                java.lang.String r4 = r4.toString()     // Catch:{ MalformedURLException -> 0x0084 }
                r0.t1(r4)     // Catch:{ MalformedURLException -> 0x0084 }
            L_0x0084:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.yc.d.l0(java.lang.String, java.lang.String):void");
        }

        /* access modifiers changed from: package-private */
        public void y(String str) {
            String format = String.format(Locale.US, "document.addEventListener('%s', function(ev) { window.%s.postMessage(['%s', JSON.stringify(ev.detail)]); });", new Object[]{str, "MfBridgeV1", str});
            a3.f30956a.u(this, new ld(str, format));
            H(format);
        }

        /* access modifiers changed from: package-private */
        @SuppressLint({"SameParameterValue"})
        public void z(String str) {
            String format = String.format(Locale.US, "window.addEventListener('%s', function(ev) { window.%s.postMessage(['%s', JSON.stringify(ev.detail)]); });", new Object[]{str, "MfBridgeV1", str});
            a3.f30956a.u(this, new ad(str, format));
            H(format);
        }
    }

    public interface e {
        void E();
    }

    public yc() {
        d dVar = new d();
        this.f24778z0 = dVar;
        dVar.g0(this);
    }

    private void J1() {
        if (!this.F0) {
            this.F0 = true;
            this.f24778z0.B(this);
        }
    }

    /* access modifiers changed from: private */
    public void K1() {
        boolean z10;
        View L1 = L1();
        Rect rect = new Rect();
        if (L1 != null) {
            L1.getWindowVisibleDisplayFrame(rect);
            int height = L1.getHeight();
            int i10 = height - (rect.bottom - rect.top);
            x7 p12 = x7.p1();
            if (i10 <= height / 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            p12.Z1(z10);
        }
    }

    @Nullable
    private View L1() {
        Window window;
        s activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView().getRootView();
    }

    @NonNull
    public static yc M1(@NonNull String str, @Nullable String str2, @NonNull String str3) {
        return (yc) fe.k1(new yc(), str, str2, str3);
    }

    @NonNull
    private static String Q1() {
        String str = w.f31752g;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 3246:
                if (str.equals("es")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3248:
                if (str.equals("eu")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3371:
                if (str.equals("it")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3588:
                if (str.equals("pt")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3734:
                if (str.equals("uk")) {
                    c10 = 4;
                    break;
                }
                break;
            case 98689:
                if (str.equals("com")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "pokerstarses";
            case 1:
                return "pokerstarseu";
            case 2:
                return "pokerstarsit";
            case 3:
                return "pokerstarspt";
            case 4:
                return "pokerstarsuk";
            case 5:
                break;
            default:
                j.g(false, "Mf - Add missing scheme mapping. Fix Your Code.");
                break;
        }
        return "pokerstars";
    }

    /* access modifiers changed from: protected */
    public boolean A1() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean J0(@NonNull FragmentDelegate.DrawerType drawerType) {
        return l1.j();
    }

    public void N1(@NonNull String str, e eVar) {
        O1(str, eVar, -1);
    }

    public void O() {
        this.f24778z0.b0();
    }

    public void O1(@NonNull String str, e eVar, int i10) {
        String str2;
        P1(eVar);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 94765:
                if (str.equals("a.z")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3208415:
                if (str.equals("home")) {
                    c10 = 1;
                    break;
                }
                break;
            case 292734685:
                if (str.equals("your.bets")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                str2 = "tabs:openAZMenu";
                break;
            case 1:
                if (i10 == 8) {
                    str2 = "navigateHome";
                    break;
                } else if (i10 == 9) {
                    str2 = "tabs:closeAZMenu";
                    break;
                } else if (i10 == 10) {
                    str2 = "tabs:closeYourBets";
                    break;
                } else {
                    return;
                }
            case 2:
                str2 = "tabs:openYourBets";
                break;
            default:
                return;
        }
        String format = String.format(Locale.US, "(function() { var event = document.createEvent('CustomEvent'); event.initCustomEvent('%s',true,true,'%s');document.dispatchEvent(event);})();", new Object[]{str2, "null"});
        if (this.f24033f0) {
            this.C0 = format;
        } else {
            this.f24778z0.H(format);
        }
    }

    public void P1(e eVar) {
        this.B0 = eVar;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public String d1() {
        return Q1();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        this.f24778z0.Y();
    }

    @NonNull
    public String i0() {
        return "sn.sports";
    }

    /* access modifiers changed from: protected */
    public void i1(@NonNull WebView webView, int i10, @NonNull String str, @NonNull String str2) {
        this.f24778z0.m0(8);
        this.G0 = true;
    }

    /* access modifiers changed from: protected */
    public boolean j1(@NonNull WebView webView, Uri uri) {
        return true;
    }

    public void onCreate(@Nullable Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        s activity = getActivity();
        if (!(activity == null || (window = activity.getWindow()) == null)) {
            if (Build.VERSION.SDK_INT < 30) {
                window.setSoftInputMode(16);
            } else {
                window.setDecorFitsSystemWindows(false);
            }
        }
        this.D0 = new b();
        this.E0 = new c();
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A0 = new xc(this);
        i2.o(L1(), this.A0);
        return onCreateView;
    }

    public void onDestroy() {
        p8 p8Var = this.D0;
        if (p8Var != null) {
            p8Var.a();
            this.D0 = null;
        }
        MfConfigServiceDelegate mfConfigServiceDelegate = this.E0;
        if (mfConfigServiceDelegate != null) {
            mfConfigServiceDelegate.b();
            this.E0 = null;
        }
        if (this.f24778z0.f24792l != null) {
            this.f24778z0.f24792l.b();
            this.f24778z0.f24792l = null;
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        x7.p1().Z1(true);
        i2.p(L1(), this.A0);
        this.A0 = null;
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    public void onLogout() {
        if (l1.i()) {
            g3.e(this, Navigator.AnimationType.SYMMETRIC);
        }
    }

    public void onResume() {
        super.onResume();
        if (v1.h()) {
            B0();
        }
        J1();
        if (t1.n()) {
            f0.A0().y1();
        }
        this.f24778z0.c0();
        this.f24778z0.b0();
    }

    public void onStart() {
        super.onStart();
        this.F0 = false;
        if (l1.g("sports")) {
            J1();
        }
    }

    public void onStop() {
        super.onStop();
        this.f24778z0.C();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            view.setBackgroundResource(ld.k1.bgnd_sports_watermark);
        } else {
            view.setBackgroundColor(-1);
        }
    }

    public void v0() {
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            ObjectAnimator.ofInt(mfWebView, "scrollY", new int[]{mfWebView.getScrollY(), 0}).setDuration(250).start();
        }
    }

    /* access modifiers changed from: protected */
    public boolean v1(@NonNull Uri uri) {
        String host = uri.getHost();
        if (host == null || (!host.startsWith("sports") && !host.startsWith("poker"))) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean w1(@NonNull Uri uri) {
        String str;
        String z22 = MfRAMService.R1().z2(q.l());
        if (b2.i("punter.scheme-patch", true)) {
            str = l1.b().concat(z22);
        } else {
            str = null;
        }
        String C = p1.C(uri.getScheme());
        if (!p1.u(str) || !C.equals(str)) {
            return false;
        }
        return true;
    }

    public void y() {
        this.f24778z0.c0();
    }

    /* access modifiers changed from: protected */
    public boolean z1() {
        return false;
    }
}
