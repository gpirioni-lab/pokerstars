package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;

public final /* synthetic */ class z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlViewLayoutManager f17020a;

    public /* synthetic */ z(StyledPlayerControlViewLayoutManager styledPlayerControlViewLayoutManager) {
        this.f17020a = styledPlayerControlViewLayoutManager;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17020a.lambda$new$2(valueAnimator);
    }
}
