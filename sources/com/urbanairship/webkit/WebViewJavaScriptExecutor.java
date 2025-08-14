package com.urbanairship.webkit;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.urbanairship.javascript.JavaScriptExecutor;
import java.lang.ref.WeakReference;

public class WebViewJavaScriptExecutor implements JavaScriptExecutor {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<WebView> f38138a;

    public WebViewJavaScriptExecutor(@NonNull WebView webView) {
        this.f38138a = new WeakReference<>(webView);
    }

    public void executeJavaScript(@NonNull String str) {
        WebView webView = this.f38138a.get();
        if (webView != null) {
            webView.evaluateJavascript(str, (ValueCallback) null);
        }
    }
}
