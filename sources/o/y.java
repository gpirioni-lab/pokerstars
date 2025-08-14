package o;

import android.view.KeyEvent;
import android.view.View;
import o.a0;

public final /* synthetic */ class y implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f13111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0.d f13112b;

    public /* synthetic */ y(a0 a0Var, a0.d dVar) {
        this.f13111a = a0Var;
        this.f13112b = dVar;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f13111a.Q(this.f13112b, view, i10, keyEvent);
    }
}
