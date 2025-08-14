package com.pokerstars.mpbba.impl.activities;

import android.widget.FrameLayout;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.impl.views.FloatingView;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseActivityImpl f31981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FloatingView f31982b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ StyleManager.Style f31983c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f31984d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f31985e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f31986f;

    public /* synthetic */ g(BaseActivityImpl baseActivityImpl, FloatingView floatingView, StyleManager.Style style, String str, boolean z10, FrameLayout frameLayout) {
        this.f31981a = baseActivityImpl;
        this.f31982b = floatingView;
        this.f31983c = style;
        this.f31984d = str;
        this.f31985e = z10;
        this.f31986f = frameLayout;
    }

    public final void run() {
        this.f31981a.lambda$presentFloatingView$6(this.f31982b, this.f31983c, this.f31984d, this.f31985e, this.f31986f);
    }
}
