package com.google.android.exoplayer2.ui;

import android.animation.ValueAnimator;

public final /* synthetic */ class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlViewLayoutManager f17017a;

    public /* synthetic */ w(StyledPlayerControlViewLayoutManager styledPlayerControlViewLayoutManager) {
        this.f17017a = styledPlayerControlViewLayoutManager;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17017a.lambda$new$1(valueAnimator);
    }
}
