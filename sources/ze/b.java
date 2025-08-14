package ze;

import android.animation.ValueAnimator;
import com.pokerstars.casinog.views.CircularTimeBar;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CircularTimeBar f40838a;

    public /* synthetic */ b(CircularTimeBar circularTimeBar) {
        this.f40838a = circularTimeBar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        CircularTimeBar.h(this.f40838a, valueAnimator);
    }
}
