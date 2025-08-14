package com.pokerstars.mpbba.impl.components;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;

public class BaseWebViewClient extends SrvWebViewClient {
    @NonNull
    private final BaseWebViewContainerHolder container;

    private static class BaseWebViewContainerHolder {
        @NonNull
        private WeakReference<BaseWebViewContainer> containerWeakReference;

        private BaseWebViewContainerHolder(BaseWebViewContainer baseWebViewContainer) {
            this.containerWeakReference = new WeakReference<>(baseWebViewContainer);
        }

        /* access modifiers changed from: private */
        public BaseWebViewContainer get(WebView webView) {
            BaseWebViewContainer baseWebViewContainer = this.containerWeakReference.get();
            if (baseWebViewContainer == null || baseWebViewContainer.getWebView() != webView) {
                return null;
            }
            return baseWebViewContainer;
        }
    }

    public BaseWebViewClient(BaseWebViewContainer baseWebViewContainer) {
        this.container = new BaseWebViewContainerHolder(baseWebViewContainer);
    }

    private boolean handleUrl(WebView webView, Uri uri) {
        boolean z10;
        webLog(webView, "handleUrl()", uri.toString());
        BaseWebViewContainer a10 = this.container.get(webView);
        if (a10 == null) {
            return false;
        }
        if (PlatformApplicationImpl.getInstance().canHandleUrl(uri.toString())) {
            z10 = a10.handleApplicationURLRequest(uri);
        } else {
            webLog(webView, "handleUrl() - suppressing", uri.toString());
            z10 = true;
        }
        if (z10 || a10.getCustomHeaders() == null) {
            return z10;
        }
        webView.loadUrl(uri.toString(), a10.getCustomHeaders());
        return true;
    }

    private void webLog(WebView webView, String str, String str2) {
        BaseWebViewContainer a10 = this.container.get(webView);
        if (a10 != null) {
            a10.webLog(false, str, str2);
        }
    }

    public void onPageFinished(WebView webView, String str) {
        try {
            webLog(webView, "onPageFinished()", str);
            BaseWebViewContainer a10 = this.container.get(webView);
            if (a10 == null) {
                return;
            }
            if (a10.getState() == BaseWebViewContainer.State.LOADING) {
                if (a10.shouldSetStateToLoadedWhenPageLoadFinished()) {
                    a10.setState(BaseWebViewContainer.State.LOADED);
                }
                a10.didFinishNavigation();
                return;
            }
            a10.onPageFinishLoadingAgain();
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebViewClient.onPageFinished()");
        }
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        try {
            super.onPageStarted(webView, str, bitmap);
            webLog(webView, "onPageStarted()", str);
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebViewClient.onPageStarted()");
        }
    }

    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        try {
            webLog(webView, "onReceivedError()", "error received during connection to " + str2 + ": " + str + "(" + i10 + ")");
            BaseWebViewContainer a10 = this.container.get(webView);
            if (a10 != null) {
                a10.setState(BaseWebViewContainer.State.ERROR);
            }
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebViewClient.onReceivedError(WebView, int, String, String)");
        }
    }

    @TargetApi(26)
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            super.onRenderProcessGone(webView, renderProcessGoneDetail);
            BaseWebViewContainer a10 = this.container.get(webView);
            if (a10 == null) {
                return true;
            }
            a10.forceCloseWebScreen();
            a10.destroyContainer();
            return true;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebViewClient.onRenderProcessGone()");
            return true;
        }
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            return handleUrl(webView, UrlUtils.safeParseUri("BaseWebViewClient", str));
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebViewClient.shouldOverrideUrlLoading(WebView, String)");
            return false;
        }
    }

    @RequiresApi
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return handleUrl(webView, webResourceRequest.getUrl());
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebViewClient.shouldOverrideUrlLoading(WebView, WebResourceRequest)");
            return false;
        }
    }

    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebViewClient.onReceivedError(WebView, WebResourceRequest, WebResourceError)");
        }
    }
}
