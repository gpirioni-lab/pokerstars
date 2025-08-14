package com.google.common.escape;

import com.google.common.base.Function;

public final /* synthetic */ class a implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Escaper f17648a;

    public /* synthetic */ a(Escaper escaper) {
        this.f17648a = escaper;
    }

    public final Object apply(Object obj) {
        return this.f17648a.escape((String) obj);
    }
}
