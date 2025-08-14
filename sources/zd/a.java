package zd;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.net.URL;
import jf.a;
import jf.l;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import nf.a;
import org.jetbrains.annotations.NotNull;

public abstract class a extends StarsWebViewContainer {

    /* renamed from: a  reason: collision with root package name */
    private a.C0688a f29137a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f29138b;

    /* renamed from: zd.a$a  reason: collision with other inner class name */
    public static final class C0458a implements a.C0674a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f29139a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a.C0688a f29140b;

        C0458a(a aVar, a.C0688a aVar2) {
            this.f29139a = aVar;
            this.f29140b = aVar2;
        }

        public void a() {
            String baseUrl = this.f29139a.getBaseUrl();
            if (baseUrl != null) {
                a aVar = this.f29139a;
                a.C0688a aVar2 = this.f29140b;
                aVar.q(aVar2.b(), aVar2.a(), baseUrl);
            }
            this.f29139a.f29138b = false;
        }

        public void onCompleted() {
            String baseUrl = this.f29139a.getBaseUrl();
            if (baseUrl != null) {
                a aVar = this.f29139a;
                a.C0688a aVar2 = this.f29140b;
                aVar.q(aVar2.b(), aVar2.a(), baseUrl);
            }
            this.f29139a.f29138b = false;
        }
    }

    private final void o(a.C0688a aVar) {
        if (!this.f29138b) {
            if (!MfRAMService.R1().B3()) {
                this.f29138b = true;
                l.f38944o.a().Q(false, new C0458a(this, aVar));
                return;
            }
            String baseUrl = getBaseUrl();
            if (baseUrl != null) {
                q(aVar.b(), aVar.a(), baseUrl);
            }
        }
    }

    private final void p(String str) {
        setBaseUrl((String) null);
        this.f29137a = null;
        setUrl(str);
    }

    @NotNull
    public PYRWebTokenType getTokenType() {
        return PYRWebTokenType.PYRT_RationalWebServices;
    }

    /* access modifiers changed from: protected */
    public boolean hasSupportForAuthAndNonAuthMode() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void initWebSettings(@NotNull WebSettings webSettings) {
        super.initWebSettings(webSettings);
        webSettings.setSupportMultipleWindows(true);
        if (Intrinsics.a("samsung", Build.MANUFACTURER) && Build.VERSION.SDK_INT > 29) {
            webSettings.setLoadWithOverviewMode(true);
            webSettings.setUseWideViewPort(true);
        }
    }

    /* access modifiers changed from: protected */
    public boolean interceptBackClicked() {
        return true;
    }

    @NotNull
    public abstract String k(@NotNull String str, String str2, @NotNull URL url);

    public final WebView l() {
        return getWebView();
    }

    /* access modifiers changed from: protected */
    public void load() {
        Unit unit;
        if (this.f29137a != null) {
            n();
            unit = Unit.f39065a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.load();
        }
    }

    public abstract a.C0688a m();

    public final void n() {
        if (this.f29137a == null) {
            this.f29137a = m();
        }
        a.C0688a aVar = this.f29137a;
        if (aVar != null) {
            o(aVar);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r3 = r3.toString();
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0068 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(@org.jetbrains.annotations.NotNull java.lang.String r3, java.lang.String r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            r2 = this;
            java.net.URL r0 = new java.net.URL     // Catch:{ MalformedURLException -> 0x006f }
            android.webkit.WebView r1 = r2.webView     // Catch:{ MalformedURLException -> 0x006f }
            if (r1 == 0) goto L_0x000e
            java.lang.String r1 = r1.getUrl()     // Catch:{ MalformedURLException -> 0x006f }
            if (r1 != 0) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r5 = r1
        L_0x000e:
            r0.<init>(r5)     // Catch:{ MalformedURLException -> 0x006f }
            java.lang.String r3 = r2.k(r3, r4, r0)     // Catch:{ MalformedURLException -> 0x006f }
            int r5 = r3.length()     // Catch:{ MalformedURLException -> 0x006f }
            r0 = 1
            if (r5 != 0) goto L_0x001e
            r5 = 1
            goto L_0x001f
        L_0x001e:
            r5 = 0
        L_0x001f:
            if (r5 == 0) goto L_0x0022
            return
        L_0x0022:
            java.lang.String r5 = "BaseSportsWebContainer"
            android.net.Uri r3 = com.pokerstars.mpbba.api.utils.UrlUtils.safeParseUri(r5, r3)     // Catch:{ MalformedURLException -> 0x006f }
            android.net.Uri$Builder r3 = r3.buildUpon()     // Catch:{ MalformedURLException -> 0x006f }
            boolean r5 = we.p1.u(r4)     // Catch:{ MalformedURLException -> 0x006f }
            if (r5 == 0) goto L_0x0059
            android.net.UrlQuerySanitizer r5 = new android.net.UrlQuerySanitizer     // Catch:{ MalformedURLException -> 0x006f }
            r5.<init>()     // Catch:{ MalformedURLException -> 0x006f }
            r5.setAllowUnregisteredParamaters(r0)     // Catch:{ MalformedURLException -> 0x006f }
            r5.parseQuery(r4)     // Catch:{ MalformedURLException -> 0x006f }
            java.util.List r4 = r5.getParameterList()     // Catch:{ MalformedURLException -> 0x006f }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ MalformedURLException -> 0x006f }
        L_0x0045:
            boolean r5 = r4.hasNext()     // Catch:{ MalformedURLException -> 0x006f }
            if (r5 == 0) goto L_0x0059
            java.lang.Object r5 = r4.next()     // Catch:{ MalformedURLException -> 0x006f }
            android.net.UrlQuerySanitizer$ParameterValuePair r5 = (android.net.UrlQuerySanitizer.ParameterValuePair) r5     // Catch:{ MalformedURLException -> 0x006f }
            java.lang.String r0 = r5.mParameter     // Catch:{ MalformedURLException -> 0x006f }
            java.lang.String r5 = r5.mValue     // Catch:{ MalformedURLException -> 0x006f }
            r3.appendQueryParameter(r0, r5)     // Catch:{ MalformedURLException -> 0x006f }
            goto L_0x0045
        L_0x0059:
            java.lang.String r4 = r3.toString()     // Catch:{ UnsupportedEncodingException -> 0x0068 }
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ UnsupportedEncodingException -> 0x0068 }
            java.lang.String r5 = r5.name()     // Catch:{ UnsupportedEncodingException -> 0x0068 }
            java.lang.String r3 = java.net.URLDecoder.decode(r4, r5)     // Catch:{ UnsupportedEncodingException -> 0x0068 }
            goto L_0x006c
        L_0x0068:
            java.lang.String r3 = r3.toString()     // Catch:{ MalformedURLException -> 0x006f }
        L_0x006c:
            r2.p(r3)     // Catch:{ MalformedURLException -> 0x006f }
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zd.a.q(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
