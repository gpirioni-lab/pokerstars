package hf;

import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class f0 implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f38591a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38592b;

    public /* synthetic */ f0(u0 u0Var, String str) {
        this.f38591a = u0Var;
        this.f38592b = str;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f38591a.y0(this.f38592b, actionResult);
    }
}
