package androidx.core.view;

import android.animation.ValueAnimator;
import android.view.View;

public final /* synthetic */ class o2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s2 f4812a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f4813b;

    public /* synthetic */ o2(s2 s2Var, View view) {
        this.f4812a = s2Var;
        this.f4813b = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4812a.a(this.f4813b);
    }
}
