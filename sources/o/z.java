package o;

import android.view.KeyEvent;
import android.view.View;
import o.a0;

public final /* synthetic */ class z implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f13113a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0.b f13114b;

    public /* synthetic */ z(a0 a0Var, a0.b bVar) {
        this.f13113a = a0Var;
        this.f13114b = bVar;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f13113a.P(this.f13114b, view, i10, keyEvent);
    }
}
