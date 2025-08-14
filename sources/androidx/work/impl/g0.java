package androidx.work.impl;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h0 f7537a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f7538b;

    public /* synthetic */ g0(h0 h0Var, ListenableFuture listenableFuture) {
        this.f7537a = h0Var;
        this.f7538b = listenableFuture;
    }

    public final void run() {
        this.f7537a.i(this.f7538b);
    }
}
