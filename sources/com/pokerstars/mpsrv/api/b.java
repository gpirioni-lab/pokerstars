package com.pokerstars.mpsrv.api;

import com.pokerstars.mpsrv.api.SrvWebViewClient;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SrvWebViewClient.SrvWebView f32182a;

    public /* synthetic */ b(SrvWebViewClient.SrvWebView srvWebView) {
        this.f32182a = srvWebView;
    }

    public final void run() {
        WebViewLogger.finalize$lambda$0(this.f32182a);
    }
}
