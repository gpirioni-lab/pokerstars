package com.google.android.material.textfield;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class l implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DropdownMenuEndIconDelegate f17535a;

    public /* synthetic */ l(DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        this.f17535a = dropdownMenuEndIconDelegate;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f17535a.lambda$setUpDropdownShowHideBehavior$4(view, motionEvent);
    }
}
