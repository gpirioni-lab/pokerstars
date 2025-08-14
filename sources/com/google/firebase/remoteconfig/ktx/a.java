package com.google.firebase.remoteconfig.ktx;

import com.google.firebase.remoteconfig.ConfigUpdate;
import nn.r;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f17987a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigUpdate f17988b;

    public /* synthetic */ a(r rVar, ConfigUpdate configUpdate) {
        this.f17987a = rVar;
        this.f17988b = configUpdate;
    }

    public final void run() {
        RemoteConfigKt$configUpdates$1$registration$1.m1onUpdate$lambda0(this.f17987a, this.f17988b);
    }
}
