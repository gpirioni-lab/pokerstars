package com.pokerstars.casinog.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.pokerstars.mf.d1;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.j;

public class MfWebView extends SrvWebViewClient.SrvWebView {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f30608g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private boolean f30609a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f30610b = "";

    /* renamed from: c  reason: collision with root package name */
    private c f30611c;

    /* renamed from: d  reason: collision with root package name */
    private WebChromeClient f30612d;

    /* renamed from: e  reason: collision with root package name */
    private b f30613e;

    /* renamed from: f  reason: collision with root package name */
    private Configuration.Listener f30614f;

    public static final class a {

        /* renamed from: com.pokerstars.casinog.views.MfWebView$a$a  reason: collision with other inner class name */
        public static final class C0474a extends c {
            C0474a() {
                super((String) null);
            }

            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                try {
                    String safeToLogUrl = WebViewUtils.safeToLogUrl(str);
                    Throwable th2 = new Throwable("Default WebClient used " + safeToLogUrl);
                    j.a("Using a default WebViewClient which is not recommended, please create a concrete WebViewClient or use a default from WebUtils.", th2);
                    d1.f(th2);
                    super.onPageStarted(webView, str, bitmap);
                } catch (Throwable th3) {
                    WebViewUtils.reportWebViewException(th3, "MfWebView.onPageStarted()");
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a() {
            return new C0474a();
        }
    }

    public interface b {
        void a();
    }

    public static final class c extends Configuration.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfWebView f30615a;

        c(MfWebView mfWebView) {
            this.f30615a = mfWebView;
        }

        public void onConnectionResume() {
            boolean z10;
            boolean z11 = true;
            if (this.f30615a.getLastUrl().length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                c lastWebViewClient = this.f30615a.getLastWebViewClient();
                if (lastWebViewClient == null || lastWebViewClient.a()) {
                    z11 = false;
                }
                if (z11) {
                    MfWebView mfWebView = this.f30615a;
                    mfWebView.loadUrl(mfWebView.getLastUrl());
                }
            }
        }
    }

    public MfWebView(@NotNull Context context) {
        super(context);
        b();
    }

    private final void b() {
        setWebViewClient(f30608g.a());
    }

    public final boolean getHasCrashed() {
        return this.f30609a;
    }

    @NotNull
    public final String getLastUrl() {
        return this.f30610b;
    }

    public final WebChromeClient getLastWebChromeClient() {
        return this.f30612d;
    }

    public final c getLastWebViewClient() {
        return this.f30611c;
    }

    public final b getWebViewCrashListener() {
        return this.f30613e;
    }

    public void loadUrl(@NotNull String str) {
        this.f30610b = str;
        super.loadUrl(str);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f30614f = new c(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        Configuration.Listener listener = this.f30614f;
        if (listener != null) {
            listener.delete();
        }
        this.f30614f = null;
        super.onDetachedFromWindow();
    }

    public final void setHasCrashed(boolean z10) {
        this.f30609a = z10;
    }

    public final void setLastUrl(@NotNull String str) {
        this.f30610b = str;
    }

    public final void setLastWebChromeClient(WebChromeClient webChromeClient) {
        this.f30612d = webChromeClient;
    }

    public final void setLastWebViewClient(c cVar) {
        this.f30611c = cVar;
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f30612d = webChromeClient;
        super.setWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(@NotNull WebViewClient webViewClient) {
        if (j.g(webViewClient instanceof c, "Default WebViewClient used, please switch to MfWebViewClient")) {
            this.f30611c = (c) webViewClient;
        }
        super.setWebViewClient(webViewClient);
    }

    public final void setWebViewCrashListener(b bVar) {
        this.f30613e = bVar;
    }

    public MfWebView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public MfWebView(@NotNull Context context, int i10, WebChromeClient webChromeClient, @NotNull c cVar, boolean z10) {
        super(context);
        setId(i10);
        setWebChromeClient(webChromeClient);
        this.f30612d = webChromeClient;
        setWebViewClient(cVar);
        this.f30611c = cVar;
        getSettings().setJavaScriptEnabled(z10);
    }
}
