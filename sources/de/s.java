package de;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

public final /* synthetic */ class s implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f25103a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x f25104b;

    public /* synthetic */ s(ViewGroup.LayoutParams layoutParams, x xVar) {
        this.f25103a = layoutParams;
        this.f25104b = xVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        x.d2(this.f25103a, this.f25104b, valueAnimator);
    }
}
