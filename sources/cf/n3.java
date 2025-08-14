package cf;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.pokerstars.casinog.views.viewholders.WidgetLobbyWebHolder;

public final /* synthetic */ class n3 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GestureDetector f29902a;

    public /* synthetic */ n3(GestureDetector gestureDetector) {
        this.f29902a = gestureDetector;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return WidgetLobbyWebHolder._init_$lambda$0(this.f29902a, view, motionEvent);
    }
}
