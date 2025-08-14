package com.pokerstars.mpbba.impl.activities;

import com.pokerstars.mpbba.impl.utils.NavigatorUtils;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseActivityImpl f31988a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NavigatorUtils.ScreenData f31989b;

    public /* synthetic */ i(BaseActivityImpl baseActivityImpl, NavigatorUtils.ScreenData screenData) {
        this.f31988a = baseActivityImpl;
        this.f31989b = screenData;
    }

    public final void run() {
        this.f31988a.lambda$doNavigatorOperation$2(this.f31989b);
    }
}
