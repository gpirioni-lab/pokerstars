package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class o implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LegacyPlayStoreFreemiumWebViewContainer f32013a;

    public /* synthetic */ o(LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer) {
        this.f32013a = legacyPlayStoreFreemiumWebViewContainer;
    }

    public final void handleMessage(String str) {
        this.f32013a.lambda$processJavaScriptMessage$4(str);
    }
}
