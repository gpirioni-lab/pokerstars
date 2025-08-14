package d8;

import android.animation.ValueAnimator;
import com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage;

public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AmsEnterMessage f18341a;

    public /* synthetic */ c(AmsEnterMessage amsEnterMessage) {
        this.f18341a = amsEnterMessage;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f18341a.Y0(valueAnimator);
    }
}
