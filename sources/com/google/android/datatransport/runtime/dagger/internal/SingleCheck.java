package com.google.android.datatransport.runtime.dagger.internal;

import qk.a;

public final class SingleCheck<T> implements a<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance = UNINITIALIZED;
    private volatile a<T> provider;

    private SingleCheck(a<T> aVar) {
        this.provider = aVar;
    }

    public static <P extends a<T>, T> a<T> provider(P p10) {
        if ((p10 instanceof SingleCheck) || (p10 instanceof DoubleCheck)) {
            return p10;
        }
        return new SingleCheck((a) Preconditions.checkNotNull(p10));
    }

    public T get() {
        T t10 = this.instance;
        if (t10 != UNINITIALIZED) {
            return t10;
        }
        a<T> aVar = this.provider;
        if (aVar == null) {
            return this.instance;
        }
        T t11 = aVar.get();
        this.instance = t11;
        this.provider = null;
        return t11;
    }
}
