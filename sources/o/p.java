package o;

import android.view.KeyEvent;
import android.view.View;
import o.q;

public final /* synthetic */ class p implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f13071a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q.c f13072b;

    public /* synthetic */ p(q qVar, q.c cVar) {
        this.f13071a = qVar;
        this.f13072b = cVar;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f13071a.K(this.f13072b, view, i10, keyEvent);
    }
}
