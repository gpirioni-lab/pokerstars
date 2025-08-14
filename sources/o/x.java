package o;

import android.view.KeyEvent;
import android.view.View;
import o.a0;

public final /* synthetic */ class x implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f13109a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0.e f13110b;

    public /* synthetic */ x(a0 a0Var, a0.e eVar) {
        this.f13109a = a0Var;
        this.f13110b = eVar;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f13109a.R(this.f13110b, view, i10, keyEvent);
    }
}
