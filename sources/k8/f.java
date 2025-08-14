package k8;

import android.view.View;
import gb.u3;
import l9.b;

public final /* synthetic */ class f implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f18550a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f18551b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f18552c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ u3 f18553d;

    public /* synthetic */ f(i iVar, int i10, b bVar, u3 u3Var) {
        this.f18550a = iVar;
        this.f18551b = i10;
        this.f18552c = bVar;
        this.f18553d = u3Var;
    }

    public final boolean onLongClick(View view) {
        return this.f18550a.A(this.f18551b, this.f18552c, this.f18553d, view);
    }
}
