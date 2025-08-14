package com.pokerstars.mpcocos;

import com.pokerstars.mpcocos.CocosDirector;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosViewOnDrawListener f32087a;

    public /* synthetic */ j(CocosDirector.CocosViewOnDrawListener cocosViewOnDrawListener) {
        this.f32087a = cocosViewOnDrawListener;
    }

    public final void run() {
        this.f32087a.lambda$detachOffScreen$1();
    }
}
