package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class n implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LegacyPlayStoreFreemiumWebViewContainer f32012a;

    public /* synthetic */ n(LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer) {
        this.f32012a = legacyPlayStoreFreemiumWebViewContainer;
    }

    public final void handleMessage(String str) {
        this.f32012a.lambda$processJavaScriptMessage$3(str);
    }
}
