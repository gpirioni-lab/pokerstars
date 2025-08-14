package d8;

import android.view.MotionEvent;
import android.view.View;
import com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage;

public final /* synthetic */ class k implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AmsEnterMessage f18349a;

    public /* synthetic */ k(AmsEnterMessage amsEnterMessage) {
        this.f18349a = amsEnterMessage;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f18349a.e1(view, motionEvent);
    }
}
