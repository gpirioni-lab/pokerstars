package com.google.firebase.messaging;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class b0 implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequestDeduplicator f17850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17851b;

    public /* synthetic */ b0(RequestDeduplicator requestDeduplicator, String str) {
        this.f17850a = requestDeduplicator;
        this.f17851b = str;
    }

    public final Object then(Task task) {
        return this.f17850a.lambda$getOrStartGetTokenRequest$0(this.f17851b, task);
    }
}
