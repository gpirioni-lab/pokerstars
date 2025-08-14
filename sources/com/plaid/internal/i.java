package com.plaid.internal;

import android.annotation.TargetApi;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.plaid.core.webview.PlaidWebview;
import com.plaid.internal.xd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class i extends WebViewClient {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f22327b = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final PlaidWebview.a f22328a;

    public static final class a {
        public final boolean a(int i10) {
            return (!(400 <= i10 && i10 < 500) || i10 == 408 || i10 == 404) ? false : true;
        }
    }

    public i(@NotNull PlaidWebview.a aVar) {
        this.f22328a = aVar;
    }

    @TargetApi(23)
    public void onReceivedHttpError(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest, @NotNull WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (f22327b.a(webResourceResponse.getStatusCode())) {
            xd.a.b(xd.f23627a, (Throwable) new ic(mg.a(webResourceResponse)), "onReceivedHttpError", false, 4);
        } else {
            xd.a.b(xd.f23627a, (Throwable) new ic(mg.a(webResourceResponse)), "onReceivedHttpError", false, 4);
        }
    }

    public void onReceivedSslError(@NotNull WebView webView, @NotNull SslErrorHandler sslErrorHandler, @NotNull SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        xd.a.c(xd.f23627a, Intrinsics.i("onReceivedSslError ", sslError), false, 2);
    }
}
