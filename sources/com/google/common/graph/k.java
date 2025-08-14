package com.google.common.graph;

import com.google.common.base.Function;

public final /* synthetic */ class k implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Network f17659a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17660b;

    public /* synthetic */ k(Network network, Object obj) {
        this.f17659a = network;
        this.f17660b = obj;
    }

    public final Object apply(Object obj) {
        return this.f17659a.incidentNodes(obj).adjacentNode(this.f17660b);
    }
}
