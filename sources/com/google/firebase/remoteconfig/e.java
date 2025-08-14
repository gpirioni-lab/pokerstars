package com.google.firebase.remoteconfig;

import java.util.concurrent.Callable;

public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseRemoteConfig f17939a;

    public /* synthetic */ e(FirebaseRemoteConfig firebaseRemoteConfig) {
        this.f17939a = firebaseRemoteConfig;
    }

    public final Object call() {
        return this.f17939a.getInfo();
    }
}
