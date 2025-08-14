package o;

import android.view.View;
import o.j;

public final /* synthetic */ class h implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f13033a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j.b f13034b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f13035c;

    public /* synthetic */ h(j jVar, j.b bVar, String str) {
        this.f13033a = jVar;
        this.f13034b = bVar;
        this.f13035c = str;
    }

    public final void onFocusChange(View view, boolean z10) {
        this.f13033a.H(this.f13034b, this.f13035c, view, z10);
    }
}
