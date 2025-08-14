package com.google.common.graph;

import com.google.common.base.Function;

public final /* synthetic */ class n implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f17663a;

    public /* synthetic */ n(Object obj) {
        this.f17663a = obj;
    }

    public final Object apply(Object obj) {
        return EndpointPair.unordered(this.f17663a, obj);
    }
}
