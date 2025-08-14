package com.pokerstars.mpbba.impl;

import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Navigator.OnCompletedListener f32029a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Navigator.ActionResult f32030b;

    public /* synthetic */ g(Navigator.OnCompletedListener onCompletedListener, Navigator.ActionResult actionResult) {
        this.f32029a = onCompletedListener;
        this.f32030b = actionResult;
    }

    public final void run() {
        NavigatorImpl.lambda$notifyScreenRequestCompleted$0(this.f32029a, this.f32030b);
    }
}
