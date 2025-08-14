package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.graph.DirectedGraphConnections;

public final /* synthetic */ class g implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f17656a;

    public /* synthetic */ g(Object obj) {
        this.f17656a = obj;
    }

    public final Object apply(Object obj) {
        return DirectedGraphConnections.lambda$incidentEdgeIterator$2(this.f17656a, (DirectedGraphConnections.NodeConnection) obj);
    }
}
