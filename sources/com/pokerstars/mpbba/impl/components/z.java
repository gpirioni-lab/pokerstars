package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class z implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlayStoreFreemiumWebViewContainer f32028a;

    public /* synthetic */ z(PlayStoreFreemiumWebViewContainer playStoreFreemiumWebViewContainer) {
        this.f32028a = playStoreFreemiumWebViewContainer;
    }

    public final void handleMessage(String str) {
        this.f32028a.lambda$processJavaScriptMessage$4(str);
    }
}
