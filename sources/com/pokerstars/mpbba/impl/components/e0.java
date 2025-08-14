package com.pokerstars.mpbba.impl.components;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlayStoreFreemiumWebViewContainer f32003a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32004b;

    public /* synthetic */ e0(PlayStoreFreemiumWebViewContainer playStoreFreemiumWebViewContainer, String str) {
        this.f32003a = playStoreFreemiumWebViewContainer;
        this.f32004b = str;
    }

    public final void run() {
        this.f32003a.lambda$processJavaScriptMessage$0(this.f32004b);
    }
}
