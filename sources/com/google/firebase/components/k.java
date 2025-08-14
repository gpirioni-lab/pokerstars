package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LazySet f17735a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Provider f17736b;

    public /* synthetic */ k(LazySet lazySet, Provider provider) {
        this.f17735a = lazySet;
        this.f17736b = provider;
    }

    public final void run() {
        this.f17735a.add(this.f17736b);
    }
}
