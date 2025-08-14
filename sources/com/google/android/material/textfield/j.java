package com.google.android.material.textfield;

import android.animation.ValueAnimator;

public final /* synthetic */ class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DropdownMenuEndIconDelegate f17533a;

    public /* synthetic */ j(DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        this.f17533a = dropdownMenuEndIconDelegate;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17533a.lambda$getAlphaAnimator$6(valueAnimator);
    }
}
