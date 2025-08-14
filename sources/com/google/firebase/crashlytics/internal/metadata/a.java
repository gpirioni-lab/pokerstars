package com.google.firebase.crashlytics.internal.metadata;

import java.util.concurrent.Callable;

public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserMetadata f17811a;

    public /* synthetic */ a(UserMetadata userMetadata) {
        this.f17811a = userMetadata;
    }

    public final Object call() {
        return this.f17811a.lambda$setUserId$0();
    }
}
