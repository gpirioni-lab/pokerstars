package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;

public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultTimeBar f16989a;

    public /* synthetic */ c(DefaultTimeBar defaultTimeBar) {
        this.f16989a = defaultTimeBar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f16989a.lambda$new$1(valueAnimator);
    }
}
