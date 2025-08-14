package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class l implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigRealtimeHttpClient f17974a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f17975b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f17976c;

    public /* synthetic */ l(ConfigRealtimeHttpClient configRealtimeHttpClient, Task task, Task task2) {
        this.f17974a = configRealtimeHttpClient;
        this.f17975b = task;
        this.f17976c = task2;
    }

    public final Object then(Task task) {
        return this.f17974a.lambda$createRealtimeConnection$0(this.f17975b, this.f17976c, task);
    }
}
