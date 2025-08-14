package com.pokerstars.mpcocos;

import com.pokerstars.mpcocos.CocosDirector;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosScreenShotListener f32075a;

    public /* synthetic */ c(CocosDirector.CocosScreenShotListener cocosScreenShotListener) {
        this.f32075a = cocosScreenShotListener;
    }

    public final void run() {
        this.f32075a.onGameScreenShotError();
    }
}
