package j;

import android.view.View;
import android.widget.Button;
import r.f;

public final /* synthetic */ class g implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Button f11714a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f11715b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f11716c;

    public /* synthetic */ g(Button button, f fVar, k kVar) {
        this.f11714a = button;
        this.f11715b = fVar;
        this.f11716c = kVar;
    }

    public final void onFocusChange(View view, boolean z10) {
        j.f(this.f11714a, this.f11715b, this.f11716c, view, z10);
    }
}
