package com.pokerstars.casinog.fragments;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.casinog.views.c;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nf.d;
import org.jetbrains.annotations.NotNull;
import we.j;
import we.p1;

public final class w5 extends fe {
    @NotNull

    /* renamed from: z0  reason: collision with root package name */
    public static final a f24686z0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final fe a(@NotNull String str, String str2, @NotNull String str3) {
            return (fe) fe.l1(new w5(), str, str2, str3, -1);
        }
    }

    public void onResume() {
        super.onResume();
        B0();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            mfWebView.setWebViewClient(new b(this, i0()));
        }
    }

    public static final class b extends c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ w5 f24687d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(w5 w5Var, String str) {
            super(str);
            this.f24687d = w5Var;
        }

        private final boolean b(WebView webView, Uri uri) {
            String str;
            if (j.e(uri)) {
                str = uri.getScheme();
            } else {
                str = null;
            }
            if (r.R(p1.C(str), WebComponentsConstants.MAILTO, false, 2, (Object) null)) {
                d.i(uri.toString(), this.f24687d.Z);
                return true;
            } else if (r.A(p1.C(uri.getPath()), p1.C(UrlUtils.safeParseUri("MfCategoryInfoWebFragment.compatShouldOverrideUrlLoading()", p1.C(this.f24687d.f24034g0)).getPath()), false, 2, (Object) null)) {
                return false;
            } else {
                d.o(uri.toString());
                return true;
            }
        }

        public void onPageFinished(WebView webView, String str) {
            try {
                super.onPageFinished(webView, str);
                w5 w5Var = this.f24687d;
                w5Var.f24033f0 = false;
                w5Var.h1();
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "MfCategoryInfoWebFragment.onPageFinished()");
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                super.onPageStarted(webView, str, bitmap);
                this.f24687d.f24033f0 = true;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "MfCategoryInfoWebFragment.onPageStarted()");
            }
        }

        @RequiresApi
        public boolean shouldOverrideUrlLoading(@NotNull WebView webView, @NotNull WebResourceRequest webResourceRequest) {
            try {
                return b(webView, webResourceRequest.getUrl()) || super.shouldOverrideUrlLoading(webView, webResourceRequest);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "MfCategoryInfoWebFragment.shouldOverrideUrlLoading(WebView, WebResourceRequest)");
                return false;
            }
        }

        public boolean shouldOverrideUrlLoading(@NotNull WebView webView, String str) {
            try {
                return b(webView, UrlUtils.safeParseUri("MfCategoryInfoWebFragment.shouldOverrideUrlLoading()", p1.C(str))) || super.shouldOverrideUrlLoading(webView, str);
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "MfCategoryInfoWebFragment.shouldOverrideUrlLoading(WebView, String?)");
                return false;
            }
        }
    }
}
