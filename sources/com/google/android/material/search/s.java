package com.google.android.material.search;

import android.animation.ValueAnimator;
import com.google.android.material.internal.FadeThroughDrawable;

public final /* synthetic */ class s implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FadeThroughDrawable f17506a;

    public /* synthetic */ s(FadeThroughDrawable fadeThroughDrawable) {
        this.f17506a = fadeThroughDrawable;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17506a.setProgress(valueAnimator.getAnimatedFraction());
    }
}
