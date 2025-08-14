package com.pokerstars.mpbba.impl.components;

import android.webkit.WebView;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseWebViewContainer f31993a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebView f31994b;

    public /* synthetic */ b(BaseWebViewContainer baseWebViewContainer, WebView webView) {
        this.f31993a = baseWebViewContainer;
        this.f31994b = webView;
    }

    public final void run() {
        this.f31993a.lambda$destroyContainer$2(this.f31994b);
    }
}
