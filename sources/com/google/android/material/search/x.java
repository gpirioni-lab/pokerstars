package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.graphics.Rect;

public final /* synthetic */ class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchViewAnimationHelper f17511a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f17512b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Rect f17513c;

    public /* synthetic */ x(SearchViewAnimationHelper searchViewAnimationHelper, float f10, Rect rect) {
        this.f17511a = searchViewAnimationHelper;
        this.f17512b = f10;
        this.f17513c = rect;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17511a.lambda$getRootViewAnimator$2(this.f17512b, this.f17513c, valueAnimator);
    }
}
