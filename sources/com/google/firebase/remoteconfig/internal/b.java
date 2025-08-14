package com.google.firebase.remoteconfig.internal;

import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConfigStorageClient f17950a;

    public /* synthetic */ b(ConfigStorageClient configStorageClient) {
        this.f17950a = configStorageClient;
    }

    public final Object call() {
        return this.f17950a.read();
    }
}
