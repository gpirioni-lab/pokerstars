package com.pokerstars.mpbba.impl.utils;

import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import org.jetbrains.annotations.NotNull;

public final class WebViewHelper {
    @NotNull
    public static final WebViewHelper INSTANCE = new WebViewHelper();

    private WebViewHelper() {
    }

    public static final void destroyWebView(WebView webView) {
        if (webView != null) {
            webView.setWebChromeClient((WebChromeClient) null);
            webView.setOnKeyListener((View.OnKeyListener) null);
            webView.stopLoading();
            webView.loadUrl(WebComponentsConstants.ABOUT_BLANK);
        }
    }
}
