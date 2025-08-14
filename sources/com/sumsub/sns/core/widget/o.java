package com.sumsub.sns.core.widget;

import android.animation.ValueAnimator;

public final /* synthetic */ class o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSLivenessFaceView f34837a;

    public /* synthetic */ o(SNSLivenessFaceView sNSLivenessFaceView) {
        this.f34837a = sNSLivenessFaceView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SNSLivenessFaceView.m40updater$lambda2(this.f34837a, valueAnimator);
    }
}
