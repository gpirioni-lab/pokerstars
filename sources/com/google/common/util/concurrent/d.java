package com.google.common.util.concurrent;

import com.google.common.base.Supplier;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Supplier f17704a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17705b;

    public /* synthetic */ d(Supplier supplier, Runnable runnable) {
        this.f17704a = supplier;
        this.f17705b = runnable;
    }

    public final void run() {
        Callables.lambda$threadRenaming$3(this.f17704a, this.f17705b);
    }
}
