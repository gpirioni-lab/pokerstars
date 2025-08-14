package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class p implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LegacyPlayStoreFreemiumWebViewContainer f32014a;

    public /* synthetic */ p(LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer) {
        this.f32014a = legacyPlayStoreFreemiumWebViewContainer;
    }

    public final void handleMessage(String str) {
        this.f32014a.lambda$processJavaScriptMessage$5(str);
    }
}
