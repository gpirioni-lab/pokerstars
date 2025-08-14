package com.google.android.exoplayer2;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class n5 implements AsyncFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f16789a;

    public /* synthetic */ n5(ListenableFuture listenableFuture) {
        this.f16789a = listenableFuture;
    }

    public final ListenableFuture apply(Object obj) {
        return SimpleBasePlayer.lambda$handleReplaceMediaItems$30(this.f16789a, obj);
    }
}
