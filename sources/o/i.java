package o;

import android.view.KeyEvent;
import android.view.View;
import o.j;

public final /* synthetic */ class i implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f13036a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j.b f13037b;

    public /* synthetic */ i(j jVar, j.b bVar) {
        this.f13036a = jVar;
        this.f13037b = bVar;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f13036a.K(this.f13037b, view, i10, keyEvent);
    }
}
