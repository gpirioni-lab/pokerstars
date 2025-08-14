package com.pokerstars.mpbba.impl.components;

import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.google.android.gms.common.internal.ImagesContract;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.lang.ref.WeakReference;

class BaseWebChromeClient extends WebChromeClient {
    private final WeakReference<BaseWebViewContainer> webViewContainer;

    public BaseWebChromeClient(BaseWebViewContainer baseWebViewContainer) {
        this.webViewContainer = new WeakReference<>(baseWebViewContainer);
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        try {
            Class<?> cls = getClass();
            BaseWebViewContainer.webLog(false, cls, "onConsoleMessage()", consoleMessage.sourceId() + ":" + consoleMessage.lineNumber() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + consoleMessage.message());
            return super.onConsoleMessage(consoleMessage);
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebChromeClient.onConsoleMessage()");
            return false;
        }
    }

    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        String str;
        try {
            Message obtainMessage = webView.getHandler().obtainMessage();
            webView.requestFocusNodeHref(obtainMessage);
            str = obtainMessage.getData().getString(ImagesContract.URL);
        } catch (Throwable unused) {
            str = null;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                str = webView.getHitTestResult().getExtra();
            }
            if (str != null && str.startsWith(WebComponentsConstants.EXTERNAL_PREFIX)) {
                str = str.substring(9);
            }
            PlatformApplication.getInstance().openExternalUrl(str);
            return false;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebChromeClient.onCreateWindow()");
            return false;
        }
    }

    public void onReceivedTitle(WebView webView, String str) {
        try {
            super.onReceivedTitle(webView, str);
            BaseWebViewContainer baseWebViewContainer = this.webViewContainer.get();
            if (baseWebViewContainer != null) {
                baseWebViewContainer.setWebViewTitle(str);
            }
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebChromeClient.onReceivedTitle()");
        }
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        try {
            BaseWebViewContainer.webLog(false, getClass(), "onShowFileChooser()", webView.getUrl());
            PlatformApplicationImpl.navigator().startImagePicker(valueCallback);
            return true;
        } catch (Throwable th2) {
            WebViewUtils.reportWebViewException(th2, "BaseWebChromeClient.onShowFileChooser()");
            return true;
        }
    }
}
