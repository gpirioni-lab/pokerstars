package com.urbanairship.webkit;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.R;
import com.urbanairship.UALog;
import com.urbanairship.util.ManifestUtils;
import java.util.Map;
import l3.b;
import l3.c;
import l3.d;

public class AirshipWebView extends WebView {

    /* renamed from: a  reason: collision with root package name */
    private WebViewClient f38124a;

    /* renamed from: b  reason: collision with root package name */
    private String f38125b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f38126c;

    public AirshipWebView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    @SuppressLint({"NewApi", "SetJavaScriptEnabled"})
    private void j(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        WebSettings settings = getSettings();
        settings.setDomStorageEnabled(true);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.AirshipWebView, i10, i11);
            try {
                settings.setMixedContentMode(obtainStyledAttributes.getInteger(R.styleable.AirshipWebView_mixed_content_mode, 2));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        settings.setAllowFileAccess(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        if (ManifestUtils.shouldEnableLocalStorage()) {
            UALog.v("Application contains metadata to enable local storage", new Object[0]);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
        }
        k();
        r();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(String str, String str2, String str3) {
        super.loadData(str, str2, str3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(String str, String str2, String str3, String str4, String str5) {
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(String str) {
        super.loadUrl(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(String str, Map map) {
        super.loadUrl(str, map);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Runnable runnable, Boolean bool) {
        if (!bool.booleanValue()) {
            UALog.d("Unable to start Safe Browsing. Feature is not supported or disabled in the manifest.", new Object[0]);
        }
        this.f38126c = true;
        runnable.run();
    }

    private boolean s() {
        if (!d.a("START_SAFE_BROWSING") || !d.a("SAFE_BROWSING_ENABLE") || !b.b(getSettings()) || !ManifestUtils.isWebViewSafeBrowsingEnabled()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public WebViewClient getWebViewClientCompat() {
        return this.f38124a;
    }

    /* access modifiers changed from: protected */
    public void k() {
    }

    public void loadData(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        q(new c(this, str, str2, str3));
    }

    public void loadDataWithBaseURL(@Nullable String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        q(new b(this, str, str2, str3, str4, str5));
    }

    public void loadUrl(@NonNull String str) {
        q(new a(this, str));
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"NewApi"})
    public void q(@NonNull Runnable runnable) {
        if (getWebViewClientCompat() == null) {
            UALog.d("No web view client set, setting a default AirshipWebViewClient for landing page view.", new Object[0]);
            setWebViewClient(new AirshipWebViewClient());
        }
        if (!(this.f38125b == null || getWebViewClientCompat() == null || !(getWebViewClientCompat() instanceof AirshipWebViewClient))) {
            ((AirshipWebViewClient) getWebViewClientCompat()).removeAuthRequestCredentials(this.f38125b);
            this.f38125b = null;
        }
        if (this.f38126c || !s()) {
            UALog.d("Unable to start Safe Browsing. Feature is not supported or disabled in the manifest.", new Object[0]);
            this.f38126c = true;
            runnable.run();
            return;
        }
        c.f(getContext().getApplicationContext(), new e(this, runnable));
    }

    /* access modifiers changed from: protected */
    public void r() {
    }

    public void setWebViewClient(@Nullable WebViewClient webViewClient) {
        if (webViewClient != null && !(webViewClient instanceof AirshipWebViewClient)) {
            UALog.w("The web view client should extend AirshipWebViewClient to support Airship url overrides and triggering actions from.", new Object[0]);
        }
        this.f38124a = webViewClient;
        super.setWebViewClient(webViewClient);
    }

    public AirshipWebView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 16842885);
    }

    public void loadUrl(@NonNull String str, @NonNull Map<String, String> map) {
        q(new d(this, str, map));
    }

    public AirshipWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f38126c = false;
        if (!isInEditMode()) {
            j(context, attributeSet, i10, 0);
        }
    }

    @TargetApi(21)
    public AirshipWebView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f38126c = false;
        if (!isInEditMode()) {
            j(context, attributeSet, i10, i11);
        }
    }
}
