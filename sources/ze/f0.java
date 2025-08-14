package ze;

import android.view.KeyEvent;
import android.widget.TextView;
import com.pokerstars.casinog.views.PinView;

public final /* synthetic */ class f0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PinView f40858a;

    public /* synthetic */ f0(PinView pinView) {
        this.f40858a = pinView;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return PinView.F(this.f40858a, textView, i10, keyEvent);
    }
}
