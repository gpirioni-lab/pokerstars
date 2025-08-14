package o;

import android.view.View;
import o.d0;

public final /* synthetic */ class b0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0 f12984a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f12985b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d0.c f12986c;

    public /* synthetic */ b0(d0 d0Var, String str, d0.c cVar) {
        this.f12984a = d0Var;
        this.f12985b = str;
        this.f12986c = cVar;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f12984a.H(this.f12985b, this.f12986c, view, z10);
    }
}
