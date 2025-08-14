package o;

import android.view.View;
import o.n;
import p.c;

public final /* synthetic */ class k implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f13052a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n.b f13053b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f13054c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f13055d;

    public /* synthetic */ k(n nVar, n.b bVar, c cVar, String str) {
        this.f13052a = nVar;
        this.f13053b = bVar;
        this.f13054c = cVar;
        this.f13055d = str;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f13052a.J(this.f13053b, this.f13054c, this.f13055d, view, z10);
    }
}
