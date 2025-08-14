package id;

import android.animation.ValueAnimator;
import com.plaid.internal.Cif;

public final /* synthetic */ class q implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Cif f26229a;

    public /* synthetic */ q(Cif ifVar) {
        this.f26229a = ifVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Cif.a(this.f26229a, valueAnimator);
    }
}
