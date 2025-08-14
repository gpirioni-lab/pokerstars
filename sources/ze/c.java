package ze;

import android.view.View;
import com.pokerstars.casinog.views.EditTextAnimatedHint;

public final /* synthetic */ class c implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditTextAnimatedHint f40845a;

    public /* synthetic */ c(EditTextAnimatedHint editTextAnimatedHint) {
        this.f40845a = editTextAnimatedHint;
    }

    public final void onFocusChange(View view, boolean z10) {
        EditTextAnimatedHint.g(this.f40845a, view, z10);
    }
}
