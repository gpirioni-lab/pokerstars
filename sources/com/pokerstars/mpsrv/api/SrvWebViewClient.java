package com.pokerstars.mpsrv.api;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Engine;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class SrvWebViewClient extends WebViewClient {
    static boolean isLoading;
    static Queue<WebLoadEntry> loadRequests = new LinkedList();
    static final Handler sHandler = new Handler(Looper.getMainLooper());

    static class WebLoadEntry {
        String url;
        WeakReference<WebView> webViewWeakReference;

        public WebLoadEntry(String str, WebView webView) {
            this.url = str;
            this.webViewWeakReference = new WeakReference<>(webView);
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        try {
            super.onPageStarted(webView, str, bitmap);
            WebViewLogger.updateData(webView, str, true);
            WebViewUtils.reportPageStarted(str);
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "SrvWebViewClient.onPageStarted()");
        }
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest.isForMainFrame()) {
                WebViewUtils.reportHttpError(webResourceResponse.getStatusCode(), webResourceRequest.getUrl());
            }
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "SrvWebViewClient.onReceivedHttpError(WebView, WebResourceRequest, WebResourceResponse)");
        }
    }

    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            if (!Engine.isStarted() || !Configuration.isInternalBuild() || Configuration.getEnvironment() == PYREnvironment.PYRE_PR) {
                WebViewUtils.reportSslError(sslError);
                sslErrorHandler.cancel();
                return;
            }
            sslErrorHandler.proceed();
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "SrvWebViewClient.onReceivedSslError()");
        }
    }

    @TargetApi(26)
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            WebViewUtils.logRenderProcessGone(webView, renderProcessGoneDetail);
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "SrvWebViewClient.onRenderProcessGone()");
            return false;
        }
    }

    public static class SrvWebView extends WebView {
        public SrvWebView(Context context) {
            super(context);
            registerWebView();
        }

        /* access modifiers changed from: private */
        public void processNextEntry() {
            SrvWebViewClient.isLoading = false;
            WebLoadEntry poll = SrvWebViewClient.loadRequests.poll();
            if (poll != null) {
                WebView webView = poll.webViewWeakReference.get();
                if (webView == null || webView.getParent() == null) {
                    processNextEntry();
                } else {
                    webView.loadUrl(poll.url);
                }
            }
        }

        private void registerWebView() {
            WebViewLogger.registerWebView(this);
        }

        /* access modifiers changed from: protected */
        public void finalize() throws Throwable {
            WebViewLogger.finalize(this);
            super.finalize();
        }

        public void loadData(@NonNull String str, @Nullable String str2, @Nullable String str3) {
            super.loadData(str, str2, str3);
            WebViewLogger.updateData(this, str, false);
        }

        public void loadUrl(@NonNull String str) {
            if (SrvWebViewClient.isLoading) {
                SrvWebViewClient.loadRequests.add(new WebLoadEntry(str, this));
                return;
            }
            SrvWebViewClient.isLoading = true;
            WebViewLogger.updateData(this, str, true);
            super.loadUrl(str);
            SrvWebViewClient.sHandler.postDelayed(new a(this), 500);
        }

        public SrvWebView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            registerWebView();
        }

        public SrvWebView(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            registerWebView();
        }

        public void loadUrl(@NonNull String str, @NonNull Map<String, String> map) {
            super.loadUrl(str, map);
            WebViewLogger.updateData(this, str, true);
        }
    }
}
