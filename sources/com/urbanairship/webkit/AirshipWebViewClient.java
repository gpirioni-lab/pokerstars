package com.urbanairship.webkit;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.util.MimeTypes;
import com.urbanairship.Cancelable;
import com.urbanairship.R;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionCompletionCallback;
import com.urbanairship.actions.ActionRunRequest;
import com.urbanairship.actions.ActionRunRequestExtender;
import com.urbanairship.actions.ActionRunRequestFactory;
import com.urbanairship.javascript.JavaScriptEnvironment;
import com.urbanairship.javascript.NativeBridge;
import java.io.BufferedInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class AirshipWebViewClient extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, c> f38127a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<WebView, Cancelable> f38128b;

    /* renamed from: c  reason: collision with root package name */
    private final NativeBridge f38129c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f38130d;

    /* renamed from: e  reason: collision with root package name */
    private List<Listener> f38131e;

    public interface Listener {
        boolean onClose(@NonNull WebView webView);

        void onPageFinished(@NonNull WebView webView, @Nullable String str);

        void onReceivedError(@NonNull WebView webView, @NonNull WebResourceRequest webResourceRequest, @NonNull WebResourceError webResourceError);
    }

    class a implements ActionRunRequestExtender {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WebView f38132a;

        a(WebView webView) {
            this.f38132a = webView;
        }

        @NonNull
        public ActionRunRequest extend(@NonNull ActionRunRequest actionRunRequest) {
            return AirshipWebViewClient.this.a(actionRunRequest, this.f38132a);
        }
    }

    class b implements NativeBridge.CommandDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WebView f38134a;

        b(WebView webView) {
            this.f38134a = webView;
        }

        public void onAirshipCommand(@NonNull String str, @NonNull Uri uri) {
            AirshipWebViewClient.this.f(this.f38134a, str, uri);
        }

        public void onClose() {
            AirshipWebViewClient.this.g(this.f38134a);
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        final String f38136a;

        /* renamed from: b  reason: collision with root package name */
        final String f38137b;

        c(String str, String str2) {
            this.f38136a = str;
            this.f38137b = str2;
        }
    }

    public AirshipWebViewClient() {
        this(new ActionRunRequestFactory());
    }

    private WebResourceResponse c(@NonNull WebView webView) {
        try {
            return new WebResourceResponse(MimeTypes.IMAGE_PNG, (String) null, new BufferedInputStream(webView.getContext().getResources().openRawResource(R.raw.ua_blank_favicon)));
        } catch (Exception e10) {
            UALog.e(e10, "Failed to read blank favicon with IOException.", new Object[0]);
            return null;
        }
    }

    private boolean d(@NonNull WebView webView, @Nullable String str) {
        if (!e(webView.getUrl())) {
            return false;
        }
        return this.f38129c.onHandleCommand(str, new WebViewJavaScriptExecutor(webView), new a(webView), new b(webView));
    }

    /* access modifiers changed from: protected */
    @NonNull
    public ActionRunRequest a(@NonNull ActionRunRequest actionRunRequest, @NonNull WebView webView) {
        return actionRunRequest;
    }

    public void addAuthRequestCredentials(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.f38127a.put(str, new c(str2, str3));
    }

    public void addListener(@NonNull Listener listener) {
        this.f38131e.add(listener);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public JavaScriptEnvironment.Builder b(@NonNull JavaScriptEnvironment.Builder builder, @NonNull WebView webView) {
        return builder.addGetter("getDeviceModel", Build.MODEL).addGetter("getChannelId", UAirship.shared().getChannel().getId()).addGetter("getAppKey", UAirship.shared().getAirshipConfigOptions().appKey).addGetter("getNamedUser", UAirship.shared().getContact().getNamedUserId());
    }

    /* access modifiers changed from: protected */
    public boolean e(@Nullable String str) {
        return UAirship.shared().getUrlAllowList().isAllowed(str, 1);
    }

    /* access modifiers changed from: protected */
    public void f(@NonNull WebView webView, @NonNull String str, @NonNull Uri uri) {
    }

    /* access modifiers changed from: protected */
    public void g(@NonNull WebView webView) {
        boolean z10;
        Iterator<Listener> it = this.f38131e.iterator();
        loop0:
        while (true) {
            z10 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                Listener next = it.next();
                if (z10 || next.onClose(webView)) {
                    z10 = true;
                }
            }
        }
        if (!z10) {
            webView.getRootView().dispatchKeyEvent(new KeyEvent(0, 4));
            webView.getRootView().dispatchKeyEvent(new KeyEvent(1, 4));
        }
    }

    public void onLoadResource(@NonNull WebView webView, @Nullable String str) {
        d(webView, str);
    }

    public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
        if (webView != null) {
            for (Listener onPageFinished : this.f38131e) {
                onPageFinished.onPageFinished(webView, str);
            }
            if (!e(str)) {
                UALog.d("%s is not an allowed URL. Airship Javascript interface will not be accessible.", str);
                return;
            }
            this.f38128b.put(webView, this.f38129c.loadJavaScriptEnvironment(webView.getContext(), b(JavaScriptEnvironment.newBuilder(), webView).build(), new WebViewJavaScriptExecutor(webView)));
        }
    }

    public void onPageStarted(@NonNull WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
        Cancelable cancelable = this.f38128b.get(webView);
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (webView != null && webResourceRequest != null && webResourceError != null) {
            for (Listener onReceivedError : this.f38131e) {
                onReceivedError.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        }
    }

    public void onReceivedHttpAuthRequest(@NonNull WebView webView, @NonNull HttpAuthHandler httpAuthHandler, @Nullable String str, @Nullable String str2) {
        c cVar = this.f38127a.get(str);
        if (cVar != null) {
            httpAuthHandler.proceed(cVar.f38136a, cVar.f38137b);
        }
    }

    public void removeAuthRequestCredentials(@NonNull String str) {
        this.f38127a.remove(str);
    }

    public void removeListener(@NonNull Listener listener) {
        this.f38131e.remove(listener);
    }

    public void setActionCompletionCallback(@Nullable ActionCompletionCallback actionCompletionCallback) {
        this.f38129c.setActionCompletionCallback(actionCompletionCallback);
    }

    public void setFaviconEnabled(boolean z10) {
        this.f38130d = z10;
    }

    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NonNull WebView webView, @NonNull String str) {
        if (!this.f38130d && str.toLowerCase().endsWith("/favicon.ico")) {
            return c(webView);
        }
        return null;
    }

    public boolean shouldOverrideUrlLoading(@NonNull WebView webView, @Nullable String str) {
        if (d(webView, str)) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public AirshipWebViewClient(@NonNull ActionRunRequestFactory actionRunRequestFactory) {
        this(new NativeBridge(actionRunRequestFactory));
    }

    @VisibleForTesting
    protected AirshipWebViewClient(@NonNull NativeBridge nativeBridge) {
        this.f38127a = new HashMap();
        this.f38128b = new WeakHashMap();
        this.f38130d = false;
        this.f38131e = new CopyOnWriteArrayList();
        this.f38129c = nativeBridge;
    }

    @SuppressLint({"NewApi"})
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NonNull WebView webView, @NonNull WebResourceRequest webResourceRequest) {
        String path;
        if (this.f38130d) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        if (webResourceRequest.isForMainFrame() || (path = webResourceRequest.getUrl().getPath()) == null || !path.endsWith("/favicon.ico")) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        return c(webView);
    }
}
