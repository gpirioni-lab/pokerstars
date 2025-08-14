package ze;

import android.animation.ValueAnimator;
import com.pokerstars.casinog.views.EditTextAnimatedHint;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditTextAnimatedHint f40850a;

    public /* synthetic */ d(EditTextAnimatedHint editTextAnimatedHint) {
        this.f40850a = editTextAnimatedHint;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        EditTextAnimatedHint.i(this.f40850a, valueAnimator);
    }
}
