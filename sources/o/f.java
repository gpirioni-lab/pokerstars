package o;

import android.view.KeyEvent;
import android.view.View;
import o.g;
import r.q;

public final /* synthetic */ class f implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f13021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g.b f13022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q f13023c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f13024d;

    public /* synthetic */ f(g gVar, g.b bVar, q qVar, int i10) {
        this.f13021a = gVar;
        this.f13022b = bVar;
        this.f13023c = qVar;
        this.f13024d = i10;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f13021a.I(this.f13022b, this.f13023c, this.f13024d, view, i10, keyEvent);
    }
}
