package hf;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.v6;
import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class j0 implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f38609a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f38610b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v6 f38611c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Fragment f38612d;

    public /* synthetic */ j0(u0 u0Var, Fragment fragment, v6 v6Var, Fragment fragment2) {
        this.f38609a = u0Var;
        this.f38610b = fragment;
        this.f38611c = v6Var;
        this.f38612d = fragment2;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f38609a.n0(this.f38610b, this.f38611c, this.f38612d, actionResult);
    }
}
