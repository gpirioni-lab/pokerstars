package o;

import android.view.KeyEvent;
import android.view.View;
import o.a0;

public final /* synthetic */ class w implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f13107a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a0.a f13108b;

    public /* synthetic */ w(a0 a0Var, a0.a aVar) {
        this.f13107a = a0Var;
        this.f13108b = aVar;
    }

    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        return this.f13107a.O(this.f13108b, view, i10, keyEvent);
    }
}
