package com.google.firebase.perf.config;

import android.content.Context;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeviceCacheManager f17893a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f17894b;

    public /* synthetic */ a(DeviceCacheManager deviceCacheManager, Context context) {
        this.f17893a = deviceCacheManager;
        this.f17894b = context;
    }

    public final void run() {
        this.f17893a.lambda$setContext$0(this.f17894b);
    }
}
