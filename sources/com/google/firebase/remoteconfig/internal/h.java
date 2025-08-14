package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Date;

public final /* synthetic */ class h implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f17965a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Date f17966b;

    public /* synthetic */ h(ConfigFetchHandler configFetchHandler, Date date) {
        this.f17965a = configFetchHandler;
        this.f17966b = date;
    }

    public final Object then(Task task) {
        return this.f17965a.lambda$fetchIfCacheExpiredAndNotThrottled$3(this.f17966b, task);
    }
}
