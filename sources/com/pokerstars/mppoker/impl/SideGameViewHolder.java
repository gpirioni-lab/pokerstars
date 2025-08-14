package com.pokerstars.mppoker.impl;

import android.annotation.TargetApi;
import android.graphics.Paint;
import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;

public class SideGameViewHolder {
    public static final String DISABLE_WEB_ALERTS_COMMAND = "window.alert=function () { return undefined; };";
    public static final String GET_APP_REF_PREFIX = "ps.adapt.getAppRef().";
    /* access modifiers changed from: private */
    public long gameId = 0;
    /* access modifiers changed from: private */
    @NonNull
    public WeakReference<SideGameViewHolderListener> sideGameViewHolderListener = new WeakReference<>((Object) null);
    /* access modifiers changed from: private */
    public String url = null;
    @Nullable
    private WebView webView;

    class JsObject {
        private String _bridge;

        public JsObject(String str) {
            this._bridge = str;
        }

        @JavascriptInterface
        public void postMessage(String str) {
            try {
                if (SideGameViewHolder.this.sideGameViewHolderListener.get() != null) {
                    ((SideGameViewHolderListener) SideGameViewHolder.this.sideGameViewHolderListener.get()).onPostMessage(SideGameViewHolder.this.gameId, str, this._bridge);
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "SideGameViewHolder.postMessage()");
            }
        }
    }

    public interface SideGameViewHolderListener {
        void onDidFinishNavigation();

        void onPostMessage(long j10, String str, String str2);

        void onRenderProcessGone();
    }

    /* access modifiers changed from: private */
    public void didFinishNavigation() {
        executeJavascript("window.alert=function () { return undefined; };");
        SideGameViewHolderListener sideGameViewHolderListener2 = this.sideGameViewHolderListener.get();
        if (sideGameViewHolderListener2 != null) {
            sideGameViewHolderListener2.onDidFinishNavigation();
        }
    }

    /* access modifiers changed from: private */
    public static native String getInitialJS();

    private static native Object[] getSupportedBridges();

    private static native boolean processMiniGameURL(long j10, String str);

    /* access modifiers changed from: private */
    public boolean processMiniGameURL(String str) {
        return processMiniGameURL(this.gameId, str);
    }

    private void setupWebView() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.setBackgroundColor(0);
            if (Build.VERSION.SDK_INT <= 22) {
                this.webView.setLayerType(1, (Paint) null);
            }
            WebViewUtils.setSoftwareLayerForOldChrome(this.webView);
            this.webView.setScrollBarStyle(0);
            this.webView.setWebViewClient(new SideGameViewClient());
            WebSettings settings = this.webView.getSettings();
            settings.setUserAgentString(this.webView.getSettings().getUserAgentString() + " (PSMobile3) (PSWebCashierEmbedded)");
            settings.setJavaScriptEnabled(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            this.webView.addJavascriptInterface(new JsObject(WebComponentsConstants.INTER_OP), WebComponentsConstants.INTER_OP);
            for (Object obj : getSupportedBridges()) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    this.webView.addJavascriptInterface(new JsObject(str), str);
                }
            }
        }
    }

    private void webLog(String str, String str2) {
        Logger.log(true, getClass().getSimpleName() + "." + str + ": " + str2);
    }

    public void attach(@NonNull ViewGroup viewGroup, long j10, @NonNull String str, @Nullable SideGameViewHolderListener sideGameViewHolderListener2) {
        detach();
        this.sideGameViewHolderListener = new WeakReference<>(sideGameViewHolderListener2);
        this.gameId = j10;
        this.webView = new WebView(viewGroup.getContext());
        setupWebView();
        viewGroup.addView(this.webView, -1, -1);
        setUrl(str);
    }

    public void detach() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            ViewParent parent = webView2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.webView);
            }
            this.webView.loadUrl(WebComponentsConstants.ABOUT_BLANK);
            this.webView.destroy();
            this.webView = null;
            this.url = null;
        }
        this.sideGameViewHolderListener.clear();
    }

    public void executeJavascript(String str) {
        if (this.webView != null) {
            webLog("executeJavascript()", str);
            this.webView.evaluateJavascript(str, (ValueCallback) null);
        }
    }

    public void setUrl(String str) {
        if (this.webView != null && !str.equals(this.url)) {
            this.url = str;
            this.webView.loadUrl(str);
        }
    }

    private static class SideGameViewClient extends SrvWebViewClient {
        private final WeakReference<SideGameViewHolder> container;

        private SideGameViewClient(SideGameViewHolder sideGameViewHolder) {
            this.container = new WeakReference<>(sideGameViewHolder);
        }

        public void onPageFinished(WebView webView, String str) {
            SideGameViewHolder sideGameViewHolder;
            try {
                if (str.equals(this.container.get().url) && (sideGameViewHolder = this.container.get()) != null) {
                    sideGameViewHolder.executeJavascript(SideGameViewHolder.getInitialJS());
                    sideGameViewHolder.didFinishNavigation();
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "SideGameViewClient.onPageFinished()");
            }
        }

        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                super.onRenderProcessGone(webView, renderProcessGoneDetail);
                SideGameViewHolder sideGameViewHolder = this.container.get();
                if (sideGameViewHolder == null) {
                    return true;
                }
                SideGameViewHolderListener sideGameViewHolderListener = (SideGameViewHolderListener) sideGameViewHolder.sideGameViewHolderListener.get();
                sideGameViewHolder.detach();
                if (sideGameViewHolderListener == null) {
                    return true;
                }
                sideGameViewHolderListener.onRenderProcessGone();
                return true;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "SideGameViewClient.onRenderProcessGone()");
                return true;
            }
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            SideGameViewHolder sideGameViewHolder;
            try {
                if (!str.equals(this.container.get().url) || (sideGameViewHolder = this.container.get()) == null) {
                    return false;
                }
                boolean unused = sideGameViewHolder.processMiniGameURL(str);
                return false;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "SideGameViewClient.shouldOverrideUrlLoading(WebView, String)");
                return false;
            }
        }

        @RequiresApi
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            SideGameViewHolder sideGameViewHolder;
            try {
                String uri = webResourceRequest.getUrl().toString();
                if (uri.isEmpty()) {
                    Logger.reportError("Empty URL requested in side games.");
                }
                if (!uri.equals(this.container.get().url) || (sideGameViewHolder = this.container.get()) == null) {
                    return false;
                }
                boolean unused = sideGameViewHolder.processMiniGameURL(uri);
                return false;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "SideGameViewClient.shouldOverrideUrlLoading(WebView, WebResourceRequest)");
                return false;
            }
        }
    }
}
