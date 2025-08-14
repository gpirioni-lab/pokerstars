package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;

public final /* synthetic */ class f implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigFetchHandler f17957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f17958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f17959c;

    public /* synthetic */ f(ConfigFetchHandler configFetchHandler, long j10, Map map) {
        this.f17957a = configFetchHandler;
        this.f17958b = j10;
        this.f17959c = map;
    }

    public final Object then(Task task) {
        return this.f17957a.lambda$fetch$0(this.f17958b, this.f17959c, task);
    }
}
