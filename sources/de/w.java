package de;

import android.animation.ValueAnimator;

public final /* synthetic */ class w implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f25119a;

    public /* synthetic */ w(x xVar) {
        this.f25119a = xVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        x.Z1(this.f25119a, valueAnimator);
    }
}
