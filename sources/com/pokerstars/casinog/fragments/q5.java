package com.pokerstars.casinog.fragments;

import java.lang.ref.WeakReference;

public final /* synthetic */ class q5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r5 f24359a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WeakReference f24360b;

    public /* synthetic */ q5(r5 r5Var, WeakReference weakReference) {
        this.f24359a = r5Var;
        this.f24360b = weakReference;
    }

    public final void run() {
        r5.l1(this.f24359a, this.f24360b);
    }
}
