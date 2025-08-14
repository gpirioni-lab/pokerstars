package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class k implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigRealtimeHttpClient f17972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f17973b;

    public /* synthetic */ k(ConfigRealtimeHttpClient configRealtimeHttpClient, Task task) {
        this.f17972a = configRealtimeHttpClient;
        this.f17973b = task;
    }

    public final Object then(Task task) {
        return this.f17972a.lambda$beginRealtimeHttpStream$1(this.f17973b, task);
    }
}
