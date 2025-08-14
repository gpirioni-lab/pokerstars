package com.google.android.exoplayer2.util;

import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f17046a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17047b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f17048c;

    public /* synthetic */ q(SettableFuture settableFuture, Runnable runnable, Object obj) {
        this.f17046a = settableFuture;
        this.f17047b = runnable;
        this.f17048c = obj;
    }

    public final void run() {
        Util.lambda$postOrRunWithCompletion$0(this.f17046a, this.f17047b, this.f17048c);
    }
}
