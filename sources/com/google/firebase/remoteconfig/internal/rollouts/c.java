package com.google.firebase.remoteconfig.internal.rollouts;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

public final /* synthetic */ class c implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RolloutsStateSubscriptionsHandler f17981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f17982b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RolloutsStateSubscriber f17983c;

    public /* synthetic */ c(RolloutsStateSubscriptionsHandler rolloutsStateSubscriptionsHandler, Task task, RolloutsStateSubscriber rolloutsStateSubscriber) {
        this.f17981a = rolloutsStateSubscriptionsHandler;
        this.f17982b = task;
        this.f17983c = rolloutsStateSubscriber;
    }

    public final void onSuccess(Object obj) {
        this.f17981a.lambda$registerRolloutsStateSubscriber$1(this.f17982b, this.f17983c, (ConfigContainer) obj);
    }
}
