package k8;

import android.view.View;
import gb.u3;
import l9.b;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f18546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f18547b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f18548c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ u3 f18549d;

    public /* synthetic */ e(i iVar, int i10, b bVar, u3 u3Var) {
        this.f18546a = iVar;
        this.f18547b = i10;
        this.f18548c = bVar;
        this.f18549d = u3Var;
    }

    public final void onClick(View view) {
        this.f18546a.x(this.f18547b, this.f18548c, this.f18549d, view);
    }
}
