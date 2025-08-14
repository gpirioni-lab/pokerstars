package com.pokerstars.mpbba.impl;

import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Navigator.OnPresentationChangeListener f32033a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Navigator.PresentationChange f32034b;

    public /* synthetic */ i(Navigator.OnPresentationChangeListener onPresentationChangeListener, Navigator.PresentationChange presentationChange) {
        this.f32033a = onPresentationChangeListener;
        this.f32034b = presentationChange;
    }

    public final void run() {
        NavigatorImpl.lambda$notifyPresentationChanges$1(this.f32033a, this.f32034b);
    }
}
