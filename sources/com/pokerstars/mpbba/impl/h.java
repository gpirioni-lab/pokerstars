package com.pokerstars.mpbba.impl;

import com.pokerstars.mpbba.api.FloatingViewFactory;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavigatorImpl f32031a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FloatingViewFactory f32032b;

    public /* synthetic */ h(NavigatorImpl navigatorImpl, FloatingViewFactory floatingViewFactory) {
        this.f32031a = navigatorImpl;
        this.f32032b = floatingViewFactory;
    }

    public final void run() {
        this.f32031a.lambda$presentFloatingView$2(this.f32032b);
    }
}
