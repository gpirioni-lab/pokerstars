package com.pokerstars.casinog.fragments;

import java.lang.ref.WeakReference;

public final /* synthetic */ class n5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f24282a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r5 f24283b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WeakReference f24284c;

    public /* synthetic */ n5(WeakReference weakReference, r5 r5Var, WeakReference weakReference2) {
        this.f24282a = weakReference;
        this.f24283b = r5Var;
        this.f24284c = weakReference2;
    }

    public final void run() {
        r5.k1(this.f24282a, this.f24283b, this.f24284c);
    }
}
