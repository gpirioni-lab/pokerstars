package com.pokerstars.mppoker.impl;

import android.animation.ValueAnimator;

public final /* synthetic */ class w0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HorizontalMenuSelectorView f32161a;

    public /* synthetic */ w0(HorizontalMenuSelectorView horizontalMenuSelectorView) {
        this.f32161a = horizontalMenuSelectorView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f32161a.lambda$animateSelectedItem$0(valueAnimator);
    }
}
