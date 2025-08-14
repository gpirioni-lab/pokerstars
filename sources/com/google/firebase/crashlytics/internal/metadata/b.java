package com.google.firebase.crashlytics.internal.metadata;

import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserMetadata f17812a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f17813b;

    public /* synthetic */ b(UserMetadata userMetadata, List list) {
        this.f17812a = userMetadata;
        this.f17813b = list;
    }

    public final Object call() {
        return this.f17812a.lambda$updateRolloutsState$1(this.f17813b);
    }
}
