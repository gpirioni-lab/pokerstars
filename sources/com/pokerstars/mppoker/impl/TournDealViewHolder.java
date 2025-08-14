package com.pokerstars.mppoker.impl;

import android.annotation.TargetApi;
import android.graphics.Paint;
import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mppoker.GameManager;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UrlResolver;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;

public class TournDealViewHolder {
    public static final String DISABLE_WEB_ALERTS_COMMAND = "window.alert=function () { return undefined; };";
    public static final String GET_APP_REF_PREFIX = "ps.adapt.getAppRef().";
    public static final String JS_FUNCTION_WRAPPER = "(function(){try{%s;return 'ok';}catch(err){return err.message;}})()";
    public static final String LOGIN_COMMAND_FORMAT = "ps.adapt.getAppRef().login(%s)";
    @Nullable
    private AuthenticationListener authenticationListener;
    /* access modifiers changed from: private */
    public long gameId;
    /* access modifiers changed from: private */
    @NonNull
    public WeakReference<TournDealViewHolderListener> tournDealViewHolderListener = new WeakReference<>((Object) null);
    @Nullable
    private UrlResolverListener urlResolverListener;
    @Nullable
    private WebView webView;

    private static class AuthenticationListener extends Authentication.Listener {
        private final WeakReference<TournDealViewHolder> container;
        /* access modifiers changed from: private */
        public long currentTokenRequestId;

        private AuthenticationListener(TournDealViewHolder tournDealViewHolder) {
            this.currentTokenRequestId = 0;
            this.container = new WeakReference<>(tournDealViewHolder);
        }

        public void onWebAuthParamsError(@NonNull Error error, @NonNull PYRWebTokenType pYRWebTokenType) {
            TournDealViewHolder tournDealViewHolder;
            if (error.getRequestId() == this.currentTokenRequestId && pYRWebTokenType == PYRWebTokenType.PYRT_RationalWebServices && (tournDealViewHolder = this.container.get()) != null) {
                TournDealViewHolder.webLog("ADT - auth params error " + error.getErrCode() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + error.getErrStr());
                GameManager.showTournDealError(tournDealViewHolder.gameId, error.getErrCode(), error.getErrTitle(), error.getErrStr());
            }
        }

        public void onWebAuthParamsUpdated(long j10, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str) {
            TournDealViewHolder tournDealViewHolder;
            if (this.currentTokenRequestId == j10 && pYRWebTokenType == PYRWebTokenType.PYRT_RationalWebServices && (tournDealViewHolder = this.container.get()) != null) {
                tournDealViewHolder.login(str);
            }
        }
    }

    public interface TournDealViewHolderListener {
        void onDidFinishNavigation();

        void onRenderProcessGone();
    }

    private static class TournWebViewClient extends SrvWebViewClient {
        private final WeakReference<TournDealViewHolder> container;

        private TournWebViewClient(TournDealViewHolder tournDealViewHolder) {
            this.container = new WeakReference<>(tournDealViewHolder);
        }

        public void onPageFinished(WebView webView, String str) {
            try {
                TournDealViewHolder tournDealViewHolder = this.container.get();
                if (tournDealViewHolder != null) {
                    tournDealViewHolder.didFinishNavigation();
                }
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "TournWebViewClient.onPageFinished()");
            }
        }

        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                super.onRenderProcessGone(webView, renderProcessGoneDetail);
                TournDealViewHolder tournDealViewHolder = this.container.get();
                if (tournDealViewHolder == null) {
                    return true;
                }
                TournDealViewHolderListener tournDealViewHolderListener = (TournDealViewHolderListener) tournDealViewHolder.tournDealViewHolderListener.get();
                tournDealViewHolder.detach();
                if (tournDealViewHolderListener == null) {
                    return true;
                }
                tournDealViewHolderListener.onRenderProcessGone();
                return true;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "TournWebViewClient.onRenderProcessGone()");
                return true;
            }
        }
    }

    private static class UrlResolverListener extends UrlResolver.Listener {
        private final WeakReference<TournDealViewHolder> container;
        /* access modifiers changed from: private */
        public long urlResolverRequestId;

        private UrlResolverListener(TournDealViewHolder tournDealViewHolder) {
            this.urlResolverRequestId = 0;
            this.container = new WeakReference<>(tournDealViewHolder);
        }

        public void onUrlResolved(long j10, @NonNull String str) {
            TournDealViewHolder tournDealViewHolder;
            if (this.urlResolverRequestId == j10 && (tournDealViewHolder = this.container.get()) != null) {
                tournDealViewHolder.loadUrl(str);
            }
        }

        public void onUrlResolvedError(Error error) {
            TournDealViewHolder tournDealViewHolder;
            if (error.getRequestId() == this.urlResolverRequestId && (tournDealViewHolder = this.container.get()) != null) {
                TournDealViewHolder.webLog("ADT - resolving URL error " + error.getErrCode() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + error.getErrStr());
                GameManager.showTournDealError(tournDealViewHolder.gameId, error.getErrCode(), error.getErrTitle(), error.getErrStr());
            }
        }
    }

    /* access modifiers changed from: private */
    public void didFinishNavigation() {
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.evaluateJavascript("window.alert=function () { return undefined; };", (ValueCallback) null);
        }
        AuthenticationListener authenticationListener2 = this.authenticationListener;
        if (authenticationListener2 != null && authenticationListener2.currentTokenRequestId == 0) {
            this.authenticationListener.currentTokenRequestId = Authentication.requestWebAuthParams(PYRWebTokenType.PYRT_RationalWebServices, false);
            webLog("ADT - loaded. Requesting auth params.");
        }
        TournDealViewHolderListener tournDealViewHolderListener2 = this.tournDealViewHolderListener.get();
        if (tournDealViewHolderListener2 != null) {
            tournDealViewHolderListener2.onDidFinishNavigation();
        }
    }

    /* access modifiers changed from: private */
    public void loadUrl(String str) {
        if (this.webView != null) {
            AuthenticationListener authenticationListener2 = this.authenticationListener;
            if (authenticationListener2 != null) {
                authenticationListener2.currentTokenRequestId = 0;
            }
            this.webView.loadUrl(str);
            webLog("ADT - loading.");
        }
    }

    /* access modifiers changed from: private */
    public void login(String str) {
        if (this.webView != null) {
            this.webView.evaluateJavascript(String.format(JS_FUNCTION_WRAPPER, new Object[]{String.format("ps.adapt.getAppRef().login(%s)", new Object[]{str})}), new a1());
            webLog("ADT - login.");
        }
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
            this.webView.setWebViewClient(new TournWebViewClient());
            WebSettings settings = this.webView.getSettings();
            settings.setUserAgentString(this.webView.getSettings().getUserAgentString() + " (PSMobile3) (PSWebCashierEmbedded)");
            settings.setJavaScriptEnabled(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
        }
    }

    /* access modifiers changed from: private */
    public static void webLog(String str) {
        Logger.log(false, str);
    }

    public void attach(@NonNull FrameLayout frameLayout, long j10, @NonNull String str, @Nullable TournDealViewHolderListener tournDealViewHolderListener2) {
        detach();
        this.gameId = j10;
        WebView webView2 = new WebView(frameLayout.getContext());
        this.webView = webView2;
        webView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(this.webView);
        this.urlResolverListener = new UrlResolverListener();
        this.authenticationListener = new AuthenticationListener();
        this.tournDealViewHolderListener = new WeakReference<>(tournDealViewHolderListener2);
        setupWebView();
        this.urlResolverListener.urlResolverRequestId = UrlResolver.resolveUrl(str);
        webLog("ADT - resolving URL.");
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
        }
        UrlResolverListener urlResolverListener2 = this.urlResolverListener;
        if (urlResolverListener2 != null) {
            urlResolverListener2.delete();
            this.urlResolverListener = null;
        }
        AuthenticationListener authenticationListener2 = this.authenticationListener;
        if (authenticationListener2 != null) {
            authenticationListener2.delete();
            this.authenticationListener = null;
        }
        this.tournDealViewHolderListener.clear();
    }
}
