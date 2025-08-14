package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f17881a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17882b;

    public /* synthetic */ p(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        this.f17881a = firebaseMessaging;
        this.f17882b = taskCompletionSource;
    }

    public final void run() {
        this.f17881a.lambda$deleteToken$5(this.f17882b);
    }
}
