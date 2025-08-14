package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class a implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigAutoFetch f17945a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f17946b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f17947c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f17948d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f17949e;

    public /* synthetic */ a(ConfigAutoFetch configAutoFetch, Task task, Task task2, long j10, int i10) {
        this.f17945a = configAutoFetch;
        this.f17946b = task;
        this.f17947c = task2;
        this.f17948d = j10;
        this.f17949e = i10;
    }

    public final Object then(Task task) {
        return this.f17945a.lambda$fetchLatestConfig$0(this.f17946b, this.f17947c, this.f17948d, this.f17949e, task);
    }
}
