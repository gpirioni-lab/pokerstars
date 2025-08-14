package com.google.firebase.remoteconfig;

import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemoteConfigComponent f17990a;

    public /* synthetic */ m(RemoteConfigComponent remoteConfigComponent) {
        this.f17990a = remoteConfigComponent;
    }

    public final Object call() {
        return this.f17990a.getDefault();
    }
}
