package com.google.firebase.messaging;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f17845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f17846b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17847c;

    public /* synthetic */ a0(Context context, boolean z10, TaskCompletionSource taskCompletionSource) {
        this.f17845a = context;
        this.f17846b = z10;
        this.f17847c = taskCompletionSource;
    }

    public final void run() {
        ProxyNotificationInitializer.lambda$setEnableProxyNotification$0(this.f17845a, this.f17846b, this.f17847c);
    }
}
