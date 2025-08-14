package k8;

import android.view.View;
import gb.u3;
import l9.b;

public final /* synthetic */ class g implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f18554a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f18555b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f18556c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ u3 f18557d;

    public /* synthetic */ g(i iVar, int i10, b bVar, u3 u3Var) {
        this.f18554a = iVar;
        this.f18555b = i10;
        this.f18556c = bVar;
        this.f18557d = u3Var;
    }

    public final boolean onLongClick(View view) {
        return this.f18554a.y(this.f18555b, this.f18556c, this.f18557d, view);
    }
}
