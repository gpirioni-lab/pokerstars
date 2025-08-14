package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class x implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlayStoreFreemiumWebViewContainer f32026a;

    public /* synthetic */ x(PlayStoreFreemiumWebViewContainer playStoreFreemiumWebViewContainer) {
        this.f32026a = playStoreFreemiumWebViewContainer;
    }

    public final void handleMessage(String str) {
        this.f32026a.lambda$processJavaScriptMessage$2(str);
    }
}
