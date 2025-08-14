package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Date;
import java.util.Map;

public final /* synthetic */ class g implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f17960a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f17961b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Task f17962c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Date f17963d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Map f17964e;

    public /* synthetic */ g(ConfigFetchHandler configFetchHandler, Task task, Task task2, Date date, Map map) {
        this.f17960a = configFetchHandler;
        this.f17961b = task;
        this.f17962c = task2;
        this.f17963d = date;
        this.f17964e = map;
    }

    public final Object then(Task task) {
        return this.f17960a.lambda$fetchIfCacheExpiredAndNotThrottled$2(this.f17961b, this.f17962c, this.f17963d, this.f17964e, task);
    }
}
