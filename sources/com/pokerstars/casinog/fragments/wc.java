package com.pokerstars.casinog.fragments;

import android.animation.ValueAnimator;
import com.pokerstars.casinog.fragments.tc;

public final /* synthetic */ class wc implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tc f24697a;

    public /* synthetic */ wc(tc tcVar) {
        this.f24697a = tcVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        tc.r.b(this.f24697a, valueAnimator);
    }
}
