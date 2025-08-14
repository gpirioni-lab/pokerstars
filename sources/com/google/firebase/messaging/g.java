package com.google.firebase.messaging;

import android.content.Intent;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FcmLifecycleCallbacks f17865a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f17866b;

    public /* synthetic */ g(FcmLifecycleCallbacks fcmLifecycleCallbacks, Intent intent) {
        this.f17865a = fcmLifecycleCallbacks;
        this.f17866b = intent;
    }

    public final void run() {
        this.f17865a.lambda$onActivityCreated$0(this.f17866b);
    }
}
