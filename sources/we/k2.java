package we;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpsrv.api.StringUtils;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class k2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k2 f28709a = new k2();

    public interface a {
        void a();
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i0 f28710l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ m0<String> f28711m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ Uri f28712n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(i0 i0Var, m0<String> m0Var, Uri uri) {
            super(0);
            this.f28710l = i0Var;
            this.f28711m = m0Var;
            this.f28712n = uri;
        }

        @NotNull
        public final String invoke() {
            boolean z10 = this.f28710l.f39142a;
            T t10 = this.f28711m.f39149a;
            String host = this.f28712n.getHost();
            return "Mf - lobby - urlLoading - didHandle:" + z10 + ", for '" + t10 + "', host '" + host + "' inspection";
        }
    }

    public static final class d extends Navigator.TaskActivityRunnable {

        static final class a extends t implements Function1<MfAppHealthClient, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ boolean f28716l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(boolean z10) {
                super(1);
                this.f28716l = z10;
            }

            public final void a(@NotNull MfAppHealthClient mfAppHealthClient) {
                mfAppHealthClient.A(com.pokerstars.casinog.analytics.reporting.b.ShareApp, this.f28716l);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((MfAppHealthClient) obj);
                return Unit.f39065a;
            }
        }

        d() {
        }

        public void run() {
            String str;
            Activity activity = getActivity();
            boolean z10 = activity instanceof BaseActivityImpl;
            if (z10) {
                if (activity != null) {
                    str = activity.getPackageName();
                } else {
                    str = null;
                }
                k2.e(activity, "https://play.google.com/store/apps/details?id=" + str);
            }
            MfAppHealthClient.f23736g.g(new a(z10));
        }
    }

    private k2() {
    }

    @NotNull
    public static final Uri a(@NotNull Uri uri) {
        Boolean bool;
        String scheme = uri.getScheme();
        if (scheme != null) {
            bool = Boolean.valueOf(r.R(scheme, "http", false, 2, (Object) null));
        } else {
            bool = null;
        }
        if (!(!s.W(StringUtils.safeToLowerCase(uri.getHost()), "www.juegoseguro.es", false, 2, (Object) null)) || !Intrinsics.a(bool, Boolean.TRUE) || uri.isOpaque() || !TextUtils.isEmpty(uri.getQueryParameter("ooac"))) {
            return uri;
        }
        return uri.buildUpon().appendQueryParameter("ooac", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).build();
    }

    @NotNull
    public static final com.pokerstars.casinog.views.c c(Fragment fragment, boolean z10, a aVar) {
        q qVar = null;
        if (fragment != null && (fragment instanceof q)) {
            qVar = fragment;
        }
        return new c(qVar.getScreenName(), z10, fragment, aVar);
    }

    public static final void d() {
        if (q0.d() && PlatformApplication.getInstance().isStarted() && g3.f31177a.t()) {
            g3.Q(new d(), (Navigator.OnCompletedListener) null, 2, (Object) null);
        }
    }

    public static final void e(Context context, String str) {
        PackageManager packageManager;
        if (URLUtil.isValidUrl(str)) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", str);
            intent.setType("text/plain");
            try {
                Intent createChooser = Intent.createChooser(intent, f0.A0().getAppName());
                if (context != null && (packageManager = context.getPackageManager()) != null && intent.resolveActivity(packageManager) != null) {
                    context.startActivity(createChooser);
                }
            } catch (Exception e10) {
                d1.f(e10);
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004d, code lost:
        if (r6.equals("https") == false) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0057, code lost:
        if (r6.equals("http") == false) goto L_0x00e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005b, code lost:
        r0 = r17.getOriginalUrl();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005f, code lost:
        if (r0 == null) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0065, code lost:
        if (kotlin.text.r.E(r0) == false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0068, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006a, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006b, code lost:
        if (r2 != false) goto L_0x0124;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006d, code lost:
        r0 = com.pokerstars.mpbba.api.utils.UrlUtils.safeParseUri("WebUtils.compatShouldOverrideUrlLoading()", r0).getHost();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0077, code lost:
        if (r0 != null) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0079, code lost:
        r0 = "";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007b, code lost:
        r2 = r18.getHost();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
        if (r2 == null) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0085, code lost:
        if (kotlin.text.r.R(r2, r0, false, 2, (java.lang.Object) null) != false) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0088, code lost:
        r2 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0089, code lost:
        if (r2 == null) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008b, code lost:
        nf.d.o(java.lang.String.valueOf(r18));
        r4.f39142a = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0096, code lost:
        if (r4.f39142a != false) goto L_0x0124;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0098, code lost:
        r0 = r18.getPath();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009c, code lost:
        if (r0 == null) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a4, code lost:
        if (kotlin.text.r.A(r0, ".pdf", false, 2, (java.lang.Object) null) != true) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a6, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00a7, code lost:
        if (r3 == false) goto L_0x0124;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a9, code lost:
        nf.d.o(r18.toString());
        r4.f39142a = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00e0, code lost:
        r0 = com.pokerstars.mf.w.f31753h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e6, code lost:
        if (kotlin.text.r.A("pokerstarscasinouk", r0, false, 2, (java.lang.Object) null) == false) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e8, code lost:
        r0 = "pokerstarscasinouk".substring(0, 18 - r0.length());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f3, code lost:
        r0 = "pokerstarscasinouk";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f8, code lost:
        if (r0.length() <= 0) goto L_0x00fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00fa, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00fc, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0101, code lost:
        if (we.j.f(r6) == false) goto L_0x0124;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x010b, code lost:
        if (kotlin.text.r.R((java.lang.String) r5.f39149a, r0, false, 2, (java.lang.Object) null) == false) goto L_0x011a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x010d, code lost:
        r0 = r18.buildUpon().scheme("pokerstarscasinouk").build();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x011a, code lost:
        r0 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x011b, code lost:
        if (r0 == null) goto L_0x0124;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x011d, code lost:
        nf.d.f39372a.t(r0, r2);
        r4.f39142a = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0124, code lost:
        com.pokerstars.mf.a3.v(com.pokerstars.mf.a3.f30956a, r16, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new we.k2.b(r4, r5, r1), 7, (java.lang.Object) null);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(android.webkit.WebView r17, android.net.Uri r18, androidx.fragment.app.Fragment r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 0
            if (r0 == 0) goto L_0x0138
            if (r1 != 0) goto L_0x000d
            goto L_0x0138
        L_0x000d:
            kotlin.jvm.internal.i0 r4 = new kotlin.jvm.internal.i0
            r4.<init>()
            kotlin.jvm.internal.m0 r5 = new kotlin.jvm.internal.m0
            r5.<init>()
            java.lang.String r6 = r18.getScheme()
            r5.f39149a = r6
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r7 = 1
            if (r6 == 0) goto L_0x002b
            boolean r6 = kotlin.text.r.E(r6)
            if (r6 == 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r6 = 0
            goto L_0x002c
        L_0x002b:
            r6 = 1
        L_0x002c:
            if (r6 != 0) goto L_0x0135
            T r6 = r5.f39149a
            java.lang.String r6 = (java.lang.String) r6
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r8)
            r5.f39149a = r6
            int r8 = r6.hashCode()
            java.lang.String r9 = "pokerstarscasinouk"
            r10 = 2
            r11 = 0
            switch(r8) {
                case -1161501357: goto L_0x00d1;
                case -1081572750: goto L_0x00b4;
                case 3213448: goto L_0x0051;
                case 99617003: goto L_0x0047;
                default: goto L_0x0045;
            }
        L_0x0045:
            goto L_0x00e0
        L_0x0047:
            java.lang.String r8 = "https"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x005b
            goto L_0x00e0
        L_0x0051:
            java.lang.String r8 = "http"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x005b
            goto L_0x00e0
        L_0x005b:
            java.lang.String r0 = r17.getOriginalUrl()
            if (r0 == 0) goto L_0x006a
            boolean r2 = kotlin.text.r.E(r0)
            if (r2 == 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            r2 = 0
            goto L_0x006b
        L_0x006a:
            r2 = 1
        L_0x006b:
            if (r2 != 0) goto L_0x0124
            java.lang.String r2 = "WebUtils.compatShouldOverrideUrlLoading()"
            android.net.Uri r0 = com.pokerstars.mpbba.api.utils.UrlUtils.safeParseUri(r2, r0)
            java.lang.String r0 = r0.getHost()
            if (r0 != 0) goto L_0x007b
            java.lang.String r0 = ""
        L_0x007b:
            java.lang.String r2 = r18.getHost()
            if (r2 == 0) goto L_0x0094
            boolean r0 = kotlin.text.r.R(r2, r0, r3, r10, r11)
            if (r0 != 0) goto L_0x0088
            goto L_0x0089
        L_0x0088:
            r2 = r11
        L_0x0089:
            if (r2 == 0) goto L_0x0094
            java.lang.String r0 = java.lang.String.valueOf(r18)
            nf.d.o(r0)
            r4.f39142a = r7
        L_0x0094:
            boolean r0 = r4.f39142a
            if (r0 != 0) goto L_0x0124
            java.lang.String r0 = r18.getPath()
            if (r0 == 0) goto L_0x00a7
            java.lang.String r2 = ".pdf"
            boolean r0 = kotlin.text.r.A(r0, r2, r3, r10, r11)
            if (r0 != r7) goto L_0x00a7
            r3 = 1
        L_0x00a7:
            if (r3 == 0) goto L_0x0124
            java.lang.String r0 = r18.toString()
            nf.d.o(r0)
            r4.f39142a = r7
            goto L_0x0124
        L_0x00b4:
            java.lang.String r8 = "mailto"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x00bd
            goto L_0x00e0
        L_0x00bd:
            java.lang.String r2 = r18.toString()
            boolean r2 = kotlin.text.r.E(r2)
            if (r2 != 0) goto L_0x0124
            java.lang.String r2 = r18.toString()
            nf.d.i(r2, r0)
            r4.f39142a = r7
            goto L_0x0124
        L_0x00d1:
            boolean r0 = r6.equals(r9)
            if (r0 != 0) goto L_0x00d8
            goto L_0x00e0
        L_0x00d8:
            nf.d r0 = nf.d.f39372a
            r0.t(r1, r2)
            r4.f39142a = r7
            goto L_0x0124
        L_0x00e0:
            java.lang.String r0 = com.pokerstars.mf.w.f31753h
            boolean r6 = kotlin.text.r.A(r9, r0, r3, r10, r11)
            if (r6 == 0) goto L_0x00f3
            int r0 = r0.length()
            int r0 = 18 - r0
            java.lang.String r0 = r9.substring(r3, r0)
            goto L_0x00f4
        L_0x00f3:
            r0 = r9
        L_0x00f4:
            int r6 = r0.length()
            if (r6 <= 0) goto L_0x00fc
            r6 = 1
            goto L_0x00fd
        L_0x00fc:
            r6 = 0
        L_0x00fd:
            boolean r6 = we.j.f(r6)
            if (r6 == 0) goto L_0x0124
            T r6 = r5.f39149a
            java.lang.String r6 = (java.lang.String) r6
            boolean r0 = kotlin.text.r.R(r6, r0, r3, r10, r11)
            if (r0 == 0) goto L_0x011a
            android.net.Uri$Builder r0 = r18.buildUpon()
            android.net.Uri$Builder r0 = r0.scheme(r9)
            android.net.Uri r0 = r0.build()
            goto L_0x011b
        L_0x011a:
            r0 = r1
        L_0x011b:
            if (r0 == 0) goto L_0x0124
            nf.d r3 = nf.d.f39372a
            r3.t(r0, r2)
            r4.f39142a = r7
        L_0x0124:
            com.pokerstars.mf.a3 r8 = com.pokerstars.mf.a3.f30956a
            r10 = 0
            r11 = 0
            r12 = 0
            we.k2$b r13 = new we.k2$b
            r13.<init>(r4, r5, r1)
            r14 = 7
            r15 = 0
            r9 = r16
            com.pokerstars.mf.a3.v(r8, r9, r10, r11, r12, r13, r14, r15)
        L_0x0135:
            boolean r0 = r4.f39142a
            return r0
        L_0x0138:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: we.k2.b(android.webkit.WebView, android.net.Uri, androidx.fragment.app.Fragment):boolean");
    }

    public static final class c extends com.pokerstars.casinog.views.c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f28713d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Fragment f28714e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ a f28715f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, boolean z10, Fragment fragment, a aVar) {
            super(str);
            this.f28713d = z10;
            this.f28714e = fragment;
            this.f28715f = aVar;
        }

        private final void b(String str, String str2) {
            a aVar;
            if (Intrinsics.a(str, str2) && (aVar = this.f28715f) != null) {
                aVar.a();
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                if (this.f28713d) {
                    if (webView != null) {
                        webView.setVisibility(0);
                    }
                }
                super.onPageStarted(webView, str, bitmap);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebUtils.onPageStarted()");
            }
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            try {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (!this.f28713d) {
                    return;
                }
                if (webView != null) {
                    webView.setVisibility(8);
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebUtils.onReceivedError(WebView?, WebResourceRequest?, WebResourceError?)");
            }
        }

        public void onReceivedHttpError(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            try {
                b(webView.getUrl(), webResourceRequest.getUrl().toString());
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebUtils.onReceivedHttpError()");
            }
        }

        public boolean shouldOverrideUrlLoading(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest) {
            try {
                if (k2.f28709a.b(webView, webResourceRequest.getUrl(), this.f28714e) || super.shouldOverrideUrlLoading(webView, webResourceRequest)) {
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebUtils.shouldOverrideUrlLoading(WebView, WebResourceRequest)");
                return false;
            }
        }

        public boolean shouldOverrideUrlLoading(@NotNull WebView webView, String str) {
            try {
                if (k2.f28709a.b(webView, UrlUtils.safeParseUri("WebUtils.shouldOverrideUrlLoading()", str), this.f28714e) || super.shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebUtils.shouldOverrideUrlLoading(WebView, String?)");
                return false;
            }
        }

        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            try {
                super.onReceivedError(webView, i10, str, str2);
                if (i10 == -6 || i10 == -2) {
                    b(webView != null ? webView.getUrl() : null, str2);
                }
                if (!this.f28713d) {
                    return;
                }
                if (webView != null) {
                    webView.setVisibility(8);
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebUtils.onReceivedError(WebView?, Int, String?, String?)");
            }
        }
    }
}
