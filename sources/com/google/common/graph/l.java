package com.google.common.graph;

import com.google.common.base.Function;

public final /* synthetic */ class l implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ValueGraph f17661a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17662b;

    public /* synthetic */ l(ValueGraph valueGraph, Object obj) {
        this.f17661a = valueGraph;
        this.f17662b = obj;
    }

    public final Object apply(Object obj) {
        return ImmutableValueGraph.lambda$connectionsOf$0(this.f17661a, this.f17662b, obj);
    }
}
