package androidx.camera.core.impl;

import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final /* synthetic */ class c1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f2268a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f2269b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c.a f2270c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f2271d;

    public /* synthetic */ c1(Executor executor, ListenableFuture listenableFuture, c.a aVar, long j10) {
        this.f2268a = executor;
        this.f2269b = listenableFuture;
        this.f2270c = aVar;
        this.f2271d = j10;
    }

    public final void run() {
        this.f2268a.execute(new a1(this.f2269b, this.f2270c, this.f2271d));
    }
}
