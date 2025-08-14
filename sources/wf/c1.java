package wf;

import android.view.View;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class c1 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f40612a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d1 f40613b;

    public /* synthetic */ c1(Function1 function1, d1 d1Var) {
        this.f40612a = function1;
        this.f40613b = d1Var;
    }

    public final void onFocusChange(View view, boolean z10) {
        d1.k(this.f40612a, this.f40613b, view, z10);
    }
}
