package com.pokerstars.mpcocos;

import com.pokerstars.mpcocos.CocosDirector;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosViewOnDrawListener f32086a;

    public /* synthetic */ i(CocosDirector.CocosViewOnDrawListener cocosViewOnDrawListener) {
        this.f32086a = cocosViewOnDrawListener;
    }

    public final void run() {
        this.f32086a.lambda$attachOnScreen$0();
    }
}
