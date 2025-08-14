package com.google.android.material.card;

import android.animation.ValueAnimator;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialCardViewHelper f17425a;

    public /* synthetic */ b(MaterialCardViewHelper materialCardViewHelper) {
        this.f17425a = materialCardViewHelper;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17425a.lambda$animateCheckedIcon$0(valueAnimator);
    }
}
