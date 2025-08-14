package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f17491a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f17492b;

    public /* synthetic */ d(MaterialShapeDrawable materialShapeDrawable, View view) {
        this.f17491a = materialShapeDrawable;
        this.f17492b = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SearchBarAnimationHelper.lambda$getExpandedViewBackgroundUpdateListener$1(this.f17491a, this.f17492b, valueAnimator);
    }
}
