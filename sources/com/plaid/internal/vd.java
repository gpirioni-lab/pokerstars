package com.plaid.internal;

import android.annotation.TargetApi;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.android.exoplayer2.util.MimeTypes;
import com.plaid.core.webview.PlaidWebview;
import com.plaid.internal.xd;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;

@TargetApi(24)
public final class vd extends i {
    public vd(@NotNull PlaidWebview.a aVar) {
        super(aVar);
    }

    public void onReceivedError(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest, @NotNull WebResourceError webResourceError) {
        boolean z10;
        int errorCode = webResourceError.getErrorCode();
        boolean z11 = true;
        if (400 > errorCode || errorCode >= 500) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || errorCode == 408 || errorCode == 404) {
            z11 = false;
        }
        if (z11) {
            xd.a.a(xd.f23627a, (Throwable) new ic(lg.a(webResourceError)), "onReceivedError", false, 4);
        } else {
            xd.a.b(xd.f23627a, (Throwable) new ic(lg.a(webResourceError)), "onReceivedError", false, 4);
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    public WebResourceResponse shouldInterceptRequest(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest) {
        if (!webResourceRequest.isForMainFrame()) {
            String path = webResourceRequest.getUrl().getPath();
            boolean z10 = true;
            if (path == null || !r.A(path, "/favicon.ico", false, 2, (Object) null)) {
                z10 = false;
            }
            if (z10) {
                try {
                    return new WebResourceResponse(MimeTypes.IMAGE_PNG, (String) null, (InputStream) null);
                } catch (Exception e10) {
                    xd.a.a(xd.f23627a, (Throwable) e10, "shouldInterceptRequest", false, 4);
                }
            }
        }
        return null;
    }

    public boolean shouldOverrideUrlLoading(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest) {
        try {
            return this.f22328a.b(webResourceRequest.getUrl().toString());
        } catch (Exception e10) {
            xd.f23628b.a(e10, true);
            return true;
        }
    }
}
