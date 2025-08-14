package com.pokerstars.mpbba.impl.components;

import android.webkit.ValueCallback;

public final /* synthetic */ class d implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseWebViewContainer f31999a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32000b;

    public /* synthetic */ d(BaseWebViewContainer baseWebViewContainer, String str) {
        this.f31999a = baseWebViewContainer;
        this.f32000b = str;
    }

    public final void onReceiveValue(Object obj) {
        this.f31999a.lambda$executeCommand$3(this.f32000b, (String) obj);
    }
}
