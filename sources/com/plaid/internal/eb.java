package com.plaid.internal;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.android.exoplayer2.util.MimeTypes;
import com.plaid.core.webview.PlaidWebview;
import com.plaid.internal.xd;
import java.io.InputStream;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public final class eb extends i {
    public eb(@NotNull PlaidWebview.a aVar) {
        super(aVar);
    }

    public void onReceivedError(@NotNull WebView webView, int i10, @NotNull String str, @NotNull String str2) {
        boolean z10;
        super.onReceivedError(webView, i10, str, str2);
        boolean z11 = true;
        if (400 > i10 || i10 >= 500) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || i10 == 408 || i10 == 404) {
            z11 = false;
        }
        if (z11) {
            xd.a.a(xd.f23627a, (Throwable) new ic(str), "onReceivedError", false, 4);
        } else {
            xd.a.b(xd.f23627a, (Throwable) new ic(str), "onReceivedError", false, 4);
        }
    }

    public WebResourceResponse shouldInterceptRequest(@NotNull WebView webView, @NotNull String str) {
        if (s.W(str.toLowerCase(Locale.ENGLISH), "/favicon.ico", false, 2, (Object) null)) {
            try {
                return new WebResourceResponse(MimeTypes.IMAGE_PNG, (String) null, (InputStream) null);
            } catch (Exception e10) {
                xd.a.a(xd.f23627a, (Throwable) e10, "shouldInterceptRequest", false, 4);
            }
        }
        return null;
    }

    public boolean shouldOverrideUrlLoading(@NotNull WebView webView, String str) {
        if (str == null) {
            return false;
        }
        try {
            return this.f22328a.b(str);
        } catch (Exception e10) {
            xd.f23628b.a(e10, true);
            return true;
        }
    }
}
