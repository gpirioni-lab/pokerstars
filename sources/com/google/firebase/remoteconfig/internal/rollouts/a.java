package com.google.firebase.remoteconfig.internal.rollouts;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RolloutsStateSubscriber f17977a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RolloutsState f17978b;

    public /* synthetic */ a(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState) {
        this.f17977a = rolloutsStateSubscriber;
        this.f17978b = rolloutsState;
    }

    public final void run() {
        this.f17977a.onRolloutsStateChanged(this.f17978b);
    }
}
