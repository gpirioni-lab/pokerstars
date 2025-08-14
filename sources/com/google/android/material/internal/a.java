package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.graphics.Rect;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExpandCollapseAnimationHelper f17481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Rect f17482b;

    public /* synthetic */ a(ExpandCollapseAnimationHelper expandCollapseAnimationHelper, Rect rect) {
        this.f17481a = expandCollapseAnimationHelper;
        this.f17482b = rect;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17481a.lambda$getExpandCollapseAnimator$0(this.f17482b, valueAnimator);
    }
}
