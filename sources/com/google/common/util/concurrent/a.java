package com.google.common.util.concurrent;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AggregateFuture f17698a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f17699b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f17700c;

    public /* synthetic */ a(AggregateFuture aggregateFuture, ListenableFuture listenableFuture, int i10) {
        this.f17698a = aggregateFuture;
        this.f17699b = listenableFuture;
        this.f17700c = i10;
    }

    public final void run() {
        this.f17698a.lambda$init$0(this.f17699b, this.f17700c);
    }
}
