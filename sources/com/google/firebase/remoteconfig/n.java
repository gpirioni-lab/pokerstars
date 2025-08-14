package com.google.firebase.remoteconfig;

import nn.r;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f17991a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigUpdate f17992b;

    public /* synthetic */ n(r rVar, ConfigUpdate configUpdate) {
        this.f17991a = rVar;
        this.f17992b = configUpdate;
    }

    public final void run() {
        RemoteConfigKt$configUpdates$1$registration$1.m0onUpdate$lambda0(this.f17991a, this.f17992b);
    }
}
