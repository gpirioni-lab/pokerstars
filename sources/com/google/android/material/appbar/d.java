package com.google.android.material.appbar;

import android.view.KeyEvent;
import android.view.View;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class d implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f17420a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f17421b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f17422c;

    public /* synthetic */ d(AppBarLayout.BaseBehavior baseBehavior, View view, AppBarLayout appBarLayout) {
        this.f17420a = baseBehavior;
        this.f17421b = view;
        this.f17422c = appBarLayout;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f17420a.lambda$onLayoutChild$1(this.f17421b, this.f17422c, view, i10, keyEvent);
    }
}
