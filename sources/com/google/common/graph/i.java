package com.google.common.graph;

import com.google.common.base.Function;

public final /* synthetic */ class i implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Network f17657a;

    public /* synthetic */ i(Network network) {
        this.f17657a = network;
    }

    public final Object apply(Object obj) {
        return this.f17657a.incidentNodes(obj).source();
    }
}
