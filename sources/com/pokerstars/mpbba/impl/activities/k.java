package com.pokerstars.mpbba.impl.activities;

import android.view.ViewTreeObserver;

public final /* synthetic */ class k implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DialogActivityImpl f31991a;

    public /* synthetic */ k(DialogActivityImpl dialogActivityImpl) {
        this.f31991a = dialogActivityImpl;
    }

    public final void onGlobalLayout() {
        this.f31991a.setDialogPadding();
    }
}
