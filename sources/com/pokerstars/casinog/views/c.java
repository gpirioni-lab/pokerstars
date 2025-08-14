package com.pokerstars.casinog.views;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import we.j;

public abstract class c extends SrvWebViewClient {

    /* renamed from: a  reason: collision with root package name */
    private final String f30688a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f30689b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f30690c;

    public c(String str) {
        this.f30688a = str;
    }

    public final boolean a() {
        return this.f30689b && !this.f30690c;
    }

    public void onPageFinished(WebView webView, String str) {
        try {
            super.onPageFinished(webView, str);
            boolean z10 = false;
            if (webView != null && webView.getProgress() == 100) {
                z10 = true;
            }
            this.f30689b = z10;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "MfWebViewClient.onPageFinished()");
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        try {
            super.onPageStarted(webView, str, bitmap);
            this.f30689b = false;
            this.f30690c = false;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "MfWebViewClient.onPageStarted()");
        }
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            this.f30690c = true;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "MfWebViewClient.onReceivedError(WebView?, WebResourceRequest?, WebResourceError?)");
        }
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean z10;
        MfWebView.b webViewCrashListener;
        try {
            super.onRenderProcessGone(webView, renderProcessGoneDetail);
            if (webView == null) {
                z10 = true;
            } else {
                z10 = webView instanceof MfWebView;
            }
            if (!j.g(z10, "The used web view is not able to handle render process crash")) {
                return false;
            }
            MfWebView mfWebView = (MfWebView) webView;
            if (mfWebView != null) {
                mfWebView.setHasCrashed(true);
            }
            MfWebView mfWebView2 = (MfWebView) webView;
            if (!(mfWebView2 == null || (webViewCrashListener = mfWebView2.getWebViewCrashListener()) == null)) {
                webViewCrashListener.a();
            }
            if (webView == null) {
                return true;
            }
            webView.destroy();
            return true;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "MfWebViewClient.onRenderProcessGone()");
            return true;
        }
    }

    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        try {
            super.onReceivedError(webView, i10, str, str2);
            this.f30690c = true;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "MfWebViewClient.onReceivedError(WebView?, Int, String?, String?)");
        }
    }
}
