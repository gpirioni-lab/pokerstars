package com.google.firebase.remoteconfig.internal.rollouts;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RolloutsStateSubscriber f17979a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RolloutsState f17980b;

    public /* synthetic */ b(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState) {
        this.f17979a = rolloutsStateSubscriber;
        this.f17980b = rolloutsState;
    }

    public final void run() {
        this.f17979a.onRolloutsStateChanged(this.f17980b);
    }
}
