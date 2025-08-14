package o;

import android.view.View;
import o.u;
import p.c;

public final /* synthetic */ class r implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f13087a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u.b f13088b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f13089c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f13090d;

    public /* synthetic */ r(u uVar, u.b bVar, c cVar, String str) {
        this.f13087a = uVar;
        this.f13088b = bVar;
        this.f13089c = cVar;
        this.f13090d = str;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f13087a.K(this.f13088b, this.f13089c, this.f13090d, view, z10);
    }
}
