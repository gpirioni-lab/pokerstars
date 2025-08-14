package com.google.android.material.search;

import android.animation.ValueAnimator;
import e0.d;

public final /* synthetic */ class t implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f17507a;

    public /* synthetic */ t(d dVar) {
        this.f17507a = dVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17507a.setProgress(valueAnimator.getAnimatedFraction());
    }
}
