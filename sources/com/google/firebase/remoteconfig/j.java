package com.google.firebase.remoteconfig;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class j implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseRemoteConfig f17984a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f17985b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f17986c;

    public /* synthetic */ j(FirebaseRemoteConfig firebaseRemoteConfig, Task task, Task task2) {
        this.f17984a = firebaseRemoteConfig;
        this.f17985b = task;
        this.f17986c = task2;
    }

    public final Object then(Task task) {
        return this.f17984a.lambda$activate$2(this.f17985b, this.f17986c, task);
    }
}
