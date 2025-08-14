package com.google.common.collect;

import java.util.Comparator;

public final /* synthetic */ class d implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Comparator f17645a;

    public /* synthetic */ d(Comparator comparator) {
        this.f17645a = comparator;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f17645a.compare(((PeekingIterator) obj).peek(), ((PeekingIterator) obj2).peek());
    }
}
