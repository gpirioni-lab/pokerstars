package com.google.android.material.search;

import android.animation.Animator;
import com.google.android.material.animation.AnimatableView;

public final /* synthetic */ class g implements AnimatableView.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Animator f17494a;

    public /* synthetic */ g(Animator animator) {
        this.f17494a = animator;
    }

    public final void onAnimationEnd() {
        this.f17494a.start();
    }
}
