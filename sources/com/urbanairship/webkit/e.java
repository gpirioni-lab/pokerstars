package com.urbanairship.webkit;

import android.webkit.ValueCallback;

public final /* synthetic */ class e implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipWebView f38154a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f38155b;

    public /* synthetic */ e(AirshipWebView airshipWebView, Runnable runnable) {
        this.f38154a = airshipWebView;
        this.f38155b = runnable;
    }

    public final void onReceiveValue(Object obj) {
        this.f38154a.p(this.f38155b, (Boolean) obj);
    }
}
