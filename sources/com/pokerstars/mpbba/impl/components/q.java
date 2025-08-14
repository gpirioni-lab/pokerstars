package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class q implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LegacyPlayStoreFreemiumWebViewContainer f32015a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32016b;

    public /* synthetic */ q(LegacyPlayStoreFreemiumWebViewContainer legacyPlayStoreFreemiumWebViewContainer, String str) {
        this.f32015a = legacyPlayStoreFreemiumWebViewContainer;
        this.f32016b = str;
    }

    public final void handleMessage(String str) {
        this.f32015a.lambda$processJavaScriptMessage$6(this.f32016b, str);
    }
}
