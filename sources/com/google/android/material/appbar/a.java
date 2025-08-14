package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f17413a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f17414b;

    public /* synthetic */ a(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable) {
        this.f17413a = appBarLayout;
        this.f17414b = materialShapeDrawable;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17413a.lambda$initializeLiftOnScrollWithColor$0(this.f17414b, valueAnimator);
    }
}
