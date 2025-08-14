package com.google.firebase.remoteconfig;

import java.util.concurrent.Callable;

public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseRemoteConfig f17941a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseRemoteConfigSettings f17942b;

    public /* synthetic */ g(FirebaseRemoteConfig firebaseRemoteConfig, FirebaseRemoteConfigSettings firebaseRemoteConfigSettings) {
        this.f17941a = firebaseRemoteConfig;
        this.f17942b = firebaseRemoteConfigSettings;
    }

    public final Object call() {
        return this.f17941a.lambda$setConfigSettingsAsync$5(this.f17942b);
    }
}
