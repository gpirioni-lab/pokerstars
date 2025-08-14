package com.pokerstars.mpbba.impl;

import com.pokerstars.mpbba.api.FloatingViewFactory;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavigatorImpl f32035a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FloatingViewFactory f32036b;

    public /* synthetic */ j(NavigatorImpl navigatorImpl, FloatingViewFactory floatingViewFactory) {
        this.f32035a = navigatorImpl;
        this.f32036b = floatingViewFactory;
    }

    public final void run() {
        this.f32035a.lambda$dismissFloatingView$3(this.f32036b);
    }
}
