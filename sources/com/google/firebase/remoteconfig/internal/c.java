package com.google.firebase.remoteconfig.internal;

import java.util.concurrent.Callable;

public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigCacheClient f17951a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigContainer f17952b;

    public /* synthetic */ c(ConfigCacheClient configCacheClient, ConfigContainer configContainer) {
        this.f17951a = configCacheClient;
        this.f17952b = configContainer;
    }

    public final Object call() {
        return this.f17951a.lambda$put$0(this.f17952b);
    }
}
