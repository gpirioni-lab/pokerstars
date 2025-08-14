package hf;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.v6;
import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class h0 implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f38596a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f38597b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v6 f38598c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Fragment f38599d;

    public /* synthetic */ h0(u0 u0Var, Fragment fragment, v6 v6Var, Fragment fragment2) {
        this.f38596a = u0Var;
        this.f38597b = fragment;
        this.f38598c = v6Var;
        this.f38599d = fragment2;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f38596a.f0(this.f38597b, this.f38598c, this.f38599d, actionResult);
    }
}
