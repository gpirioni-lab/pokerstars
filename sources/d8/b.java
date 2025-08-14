package d8;

import android.animation.ValueAnimator;
import com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AmsEnterMessage f18340a;

    public /* synthetic */ b(AmsEnterMessage amsEnterMessage) {
        this.f18340a = amsEnterMessage;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f18340a.p1(valueAnimator);
    }
}
