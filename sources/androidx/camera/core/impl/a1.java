package androidx.camera.core.impl;

import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class a1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f2237a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f2238b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f2239c;

    public /* synthetic */ a1(ListenableFuture listenableFuture, c.a aVar, long j10) {
        this.f2237a = listenableFuture;
        this.f2238b = aVar;
        this.f2239c = j10;
    }

    public final void run() {
        e1.g(this.f2237a, this.f2238b, this.f2239c);
    }
}
