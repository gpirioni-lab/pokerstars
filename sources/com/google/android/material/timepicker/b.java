package com.google.android.material.timepicker;

import android.animation.ValueAnimator;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClockHandView f17538a;

    public /* synthetic */ b(ClockHandView clockHandView) {
        this.f17538a = clockHandView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17538a.lambda$setHandRotation$0(valueAnimator);
    }
}
