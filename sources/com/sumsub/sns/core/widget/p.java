package com.sumsub.sns.core.widget;

import android.animation.ValueAnimator;

public final /* synthetic */ class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSLivenessFaceView f34838a;

    public /* synthetic */ p(SNSLivenessFaceView sNSLivenessFaceView) {
        this.f34838a = sNSLivenessFaceView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SNSLivenessFaceView.m38progressRotationAnimator$lambda8$lambda7(this.f34838a, valueAnimator);
    }
}
