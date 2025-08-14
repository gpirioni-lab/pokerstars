package com.google.android.material.appbar;

import android.view.KeyEvent;
import android.view.View;
import android.view.View$OnUnhandledKeyEventListener;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class c implements View$OnUnhandledKeyEventListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f17417a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f17418b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f17419c;

    public /* synthetic */ c(AppBarLayout.BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout) {
        this.f17417a = baseBehavior;
        this.f17418b = view;
        this.f17419c = appBarLayout;
    }

    public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
        return this.f17417a.lambda$onLayoutChild$0(this.f17418b, this.f17419c, view, keyEvent);
    }
}
