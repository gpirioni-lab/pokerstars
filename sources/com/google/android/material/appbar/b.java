package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f17415a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f17416b;

    public /* synthetic */ b(AppBarLayout appBarLayout, MaterialShapeDrawable materialShapeDrawable) {
        this.f17415a = appBarLayout;
        this.f17416b = materialShapeDrawable;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f17415a.lambda$initializeLiftOnScrollWithElevation$1(this.f17416b, valueAnimator);
    }
}
