package com.pokerstars.mpbba.impl.utils;

import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavigatorUtils.ScreenData f32064a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseActivityImpl f32065b;

    public /* synthetic */ q(NavigatorUtils.ScreenData screenData, BaseActivityImpl baseActivityImpl) {
        this.f32064a = screenData;
        this.f32065b = baseActivityImpl;
    }

    public final void run() {
        this.f32064a.lambda$getPerformWhenDoneRunnable$0(this.f32065b);
    }
}
