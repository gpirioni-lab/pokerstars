package com.pokerstars.mpbba.impl.components;

import java.lang.ref.WeakReference;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f32008a;

    public /* synthetic */ g0(WeakReference weakReference) {
        this.f32008a = weakReference;
    }

    public final void run() {
        StarsWebViewContainer.lambda$createDelayedDismissalRunnable$0(this.f32008a);
    }
}
