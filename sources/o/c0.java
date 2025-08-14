package o;

import android.view.KeyEvent;
import android.view.View;
import o.d0;

public final /* synthetic */ class c0 implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0 f12997a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d0.c f12998b;

    public /* synthetic */ c0(d0 d0Var, d0.c cVar) {
        this.f12997a = d0Var;
        this.f12998b = cVar;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f12997a.K(this.f12998b, view, i10, keyEvent);
    }
}
