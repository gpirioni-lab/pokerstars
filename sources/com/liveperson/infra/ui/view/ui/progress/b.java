package com.liveperson.infra.ui.view.ui.progress;

import android.animation.ValueAnimator;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LPProgressBar f20979a;

    public /* synthetic */ b(LPProgressBar lPProgressBar) {
        this.f20979a = lPProgressBar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LPProgressBar.d(this.f20979a, valueAnimator);
    }
}
