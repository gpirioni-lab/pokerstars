package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AggregateFuture f17701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImmutableCollection f17702b;

    public /* synthetic */ b(AggregateFuture aggregateFuture, ImmutableCollection immutableCollection) {
        this.f17701a = aggregateFuture;
        this.f17702b = immutableCollection;
    }

    public final void run() {
        this.f17701a.lambda$init$1(this.f17702b);
    }
}
