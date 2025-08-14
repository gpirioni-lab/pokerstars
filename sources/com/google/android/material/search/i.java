package com.google.android.material.search;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class i implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f17495a;

    public /* synthetic */ i(SearchView searchView) {
        this.f17495a = searchView;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f17495a.lambda$setUpContentOnTouchListener$3(view, motionEvent);
    }
}
