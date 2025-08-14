package com.google.common.graph;

import com.google.common.base.Function;

public final /* synthetic */ class j implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Network f17658a;

    public /* synthetic */ j(Network network) {
        this.f17658a = network;
    }

    public final Object apply(Object obj) {
        return this.f17658a.incidentNodes(obj).target();
    }
}
