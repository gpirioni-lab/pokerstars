package com.pokerstars.mpbba.impl.activities;

import com.pokerstars.mpbba.impl.utils.NavigatorUtils;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseActivityImpl f31978a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NavigatorUtils.ScreenData f31979b;

    public /* synthetic */ e(BaseActivityImpl baseActivityImpl, NavigatorUtils.ScreenData screenData) {
        this.f31978a = baseActivityImpl;
        this.f31979b = screenData;
    }

    public final void run() {
        this.f31978a.lambda$handleScreenRequest$4(this.f31979b);
    }
}
