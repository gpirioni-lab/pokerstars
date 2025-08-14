package com.pokerstars.mpbba.impl.components;

import com.pokerstars.mpbba.impl.components.PlayStoreFreemiumWebViewContainer;

public final /* synthetic */ class c0 implements PlayStoreFreemiumWebViewContainer.CommandWithPrefixHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlayStoreFreemiumWebViewContainer f31997a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f31998b;

    public /* synthetic */ c0(PlayStoreFreemiumWebViewContainer playStoreFreemiumWebViewContainer, String str) {
        this.f31997a = playStoreFreemiumWebViewContainer;
        this.f31998b = str;
    }

    public final void handleMessage(String str) {
        this.f31997a.lambda$processJavaScriptMessage$7(this.f31998b, str);
    }
}
