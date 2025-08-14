package com.pokerstars.mppoker;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.util.Iterator;

public class WebWidgetView extends FrameLayout {
    /* access modifiers changed from: private */
    public Provider provider;
    private WebView webView;

    private class JSInterface {
        private String name;

        JSInterface(String str) {
            this.name = str;
        }

        public String getName() {
            return this.name;
        }

        @JavascriptInterface
        public void postMessage(String str) {
            try {
                WebWidgetView.this.provider.postMessage(this.name, str);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebWidgetView.postMessage()");
            }
        }
    }

    public WebWidgetView(Context context, String str) {
        super(context);
        this.provider = new Provider(str);
        init(context);
    }

    private void init(Context context) {
        WebView webView2 = new WebView(context);
        this.webView = webView2;
        addView(webView2, -1, -1);
        setScrollBarStyle(0);
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setUserAgentString(settings.getUserAgentString() + " (PSMobile3) (PSWebCashierEmbedded)");
        Iterator it = this.provider.getSupportedBridges().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            this.webView.addJavascriptInterface(new JSInterface(str), str);
        }
        this.webView.setWebViewClient(new ViewClient());
    }

    public void executeJavascript(String str) {
        this.webView.evaluateJavascript(str, (ValueCallback) null);
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        this.provider.delete();
        super.finalize();
    }

    /* access modifiers changed from: package-private */
    public void loadUrl(String str) {
        this.webView.loadUrl(str);
    }

    public void startSession() {
        this.provider.requestURL();
    }

    private class Provider extends WebWidgetProvider {
        public Provider(PKRHubWidgetType pKRHubWidgetType) {
            super(pKRHubWidgetType);
        }

        public void executeJS(@NonNull String str) {
            WebWidgetView.this.executeJavascript(str);
        }

        public void loadURL(@NonNull String str) {
            WebWidgetView.this.loadUrl(str);
        }

        public Provider(String str) {
            super(str);
        }
    }

    private class ViewClient extends SrvWebViewClient {
        private ViewClient() {
        }

        public void onPageFinished(WebView webView, String str) {
            try {
                if (WebWidgetView.this.provider.getInitialURL().equals(str)) {
                    WebWidgetView webWidgetView = WebWidgetView.this;
                    webWidgetView.executeJavascript(webWidgetView.provider.getInitialJS());
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebWidgetView.onPageFinished()");
            }
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            try {
                return WebWidgetView.this.provider.processURL(str);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebWidgetView.shouldOverrideUrlLoading(WebView, String)");
                return false;
            }
        }

        @RequiresApi
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                String uri = webResourceRequest.getUrl().toString();
                if (uri.isEmpty()) {
                    Logger.reportError("Empty URL in widget.");
                }
                return WebWidgetView.this.provider.processURL(uri);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "WebWidgetView.shouldOverrideUrlLoading(WebView, WebResourceRequest)");
                return false;
            }
        }
    }

    public WebWidgetView(Context context, PKRHubWidgetType pKRHubWidgetType) {
        super(context);
        this.provider = new Provider(pKRHubWidgetType);
        init(context);
    }
}
