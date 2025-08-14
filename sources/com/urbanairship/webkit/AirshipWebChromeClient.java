package com.urbanairship.webkit;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.urbanairship.UALog;
import com.urbanairship.util.UriUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;

public class AirshipWebChromeClient extends WebChromeClient {
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final List<String> f38120c = Arrays.asList(new String[]{"tel", "sms", WebComponentsConstants.MAILTO});

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Activity> f38121a;

    /* renamed from: b  reason: collision with root package name */
    private View f38122b;

    class a extends WebViewClient {
        a() {
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str == null) {
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean equals = "uairship".equals(parse.getScheme());
            if ((!AirshipWebChromeClient.f38120c.contains(parse.getScheme()) && parse.getHost() == null) || equals) {
                return false;
            }
            Intent intent = new Intent("android.intent.action.VIEW", UriUtils.parse(str));
            intent.addFlags(268435456);
            try {
                webView.getContext().startActivity(intent);
                return true;
            } catch (ActivityNotFoundException e10) {
                UALog.e(e10);
                return true;
            }
        }
    }

    public AirshipWebChromeClient(@Nullable Activity activity) {
        this.f38121a = new WeakReference<>(activity);
    }

    @Nullable
    public Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(new int[]{0}, 1, 1, Bitmap.Config.ARGB_8888);
    }

    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        if (!z11 || message == null || !(message.obj instanceof WebView.WebViewTransport)) {
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new a());
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    public void onHideCustomView() {
        Activity activity = this.f38121a.get();
        if (activity != null && this.f38122b != null) {
            activity.getWindow().clearFlags(1024);
            ((ViewGroup) this.f38122b.getParent()).removeView(this.f38122b);
            this.f38122b = null;
        }
    }

    public void onShowCustomView(@NonNull View view, @NonNull WebChromeClient.CustomViewCallback customViewCallback) {
        Activity activity = this.f38121a.get();
        if (activity != null) {
            View view2 = this.f38122b;
            if (view2 != null) {
                ((ViewGroup) view2.getParent()).removeView(this.f38122b);
            }
            this.f38122b = view;
            view.setBackgroundColor(-16777216);
            activity.getWindow().setFlags(1024, 1024);
            activity.getWindow().addContentView(this.f38122b, new FrameLayout.LayoutParams(-1, -1, 17));
        }
    }
}
