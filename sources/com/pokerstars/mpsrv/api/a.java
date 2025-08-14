package com.pokerstars.mpsrv.api;

import com.pokerstars.mpsrv.api.SrvWebViewClient;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SrvWebViewClient.SrvWebView f32181a;

    public /* synthetic */ a(SrvWebViewClient.SrvWebView srvWebView) {
        this.f32181a = srvWebView;
    }

    public final void run() {
        this.f32181a.processNextEntry();
    }
}
