package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;

public final /* synthetic */ class i implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f17967a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f17968b;

    public /* synthetic */ i(ConfigFetchHandler configFetchHandler, Map map) {
        this.f17967a = configFetchHandler;
        this.f17968b = map;
    }

    public final Object then(Task task) {
        return this.f17967a.lambda$fetchNowWithTypeAndAttemptNumber$1(this.f17968b, task);
    }
}
