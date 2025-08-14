package com.pokerstars.mpbba.impl.components;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LegacyPlayStoreFreemiumWebViewContainer f32009a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32010b;

    public /* synthetic */ l(LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer, String str) {
        this.f32009a = legacyPlayStoreFreemiumWebViewContainer;
        this.f32010b = str;
    }

    public final void run() {
        this.f32009a.lambda$processJavaScriptMessage$0(this.f32010b);
    }
}
