package com.sumsub.sns.core.widget;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.j0;

public final /* synthetic */ class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f34840a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f34841b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SNSRotationZoomableImageView f34842c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j0 f34843d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ float f34844e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f34845f;

    public /* synthetic */ r(float f10, float f11, SNSRotationZoomableImageView sNSRotationZoomableImageView, j0 j0Var, float f12, float f13) {
        this.f34840a = f10;
        this.f34841b = f11;
        this.f34842c = sNSRotationZoomableImageView;
        this.f34843d = j0Var;
        this.f34844e = f12;
        this.f34845f = f13;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SNSRotationZoomableImageView.m41animateScale$lambda7$lambda6(this.f34840a, this.f34841b, this.f34842c, this.f34843d, this.f34844e, this.f34845f, valueAnimator);
    }
}
