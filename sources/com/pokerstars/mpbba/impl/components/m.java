package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class m implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LegacyPlayStoreFreemiumWebViewContainer f32011a;

    public /* synthetic */ m(LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer) {
        this.f32011a = legacyPlayStoreFreemiumWebViewContainer;
    }

    public final void handleMessage(String str) {
        this.f32011a.lambda$processJavaScriptMessage$2(str);
    }
}
