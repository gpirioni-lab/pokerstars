package com.google.firebase.crashlytics.internal;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class c implements Deferred.DeferredHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CrashlyticsRemoteConfigListener f17800a;

    public /* synthetic */ c(CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener) {
        this.f17800a = crashlyticsRemoteConfigListener;
    }

    public final void handle(Provider provider) {
        RemoteConfigDeferredProxy.lambda$setupListener$0(this.f17800a, provider);
    }
}
