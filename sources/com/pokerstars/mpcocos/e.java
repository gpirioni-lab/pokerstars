package com.pokerstars.mpcocos;

import com.pokerstars.mpcocos.CocosDirector;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosView f32078a;

    public /* synthetic */ e(CocosDirector.CocosView cocosView) {
        this.f32078a = cocosView;
    }

    public final void run() {
        this.f32078a.invalidate();
    }
}
