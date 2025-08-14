package hf;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.v6;
import com.pokerstars.mpbba.api.Navigator;
import java.lang.ref.WeakReference;

public final /* synthetic */ class q0 implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f38639a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WeakReference f38640b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v6 f38641c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Fragment f38642d;

    public /* synthetic */ q0(u0 u0Var, WeakReference weakReference, v6 v6Var, Fragment fragment) {
        this.f38639a = u0Var;
        this.f38640b = weakReference;
        this.f38641c = v6Var;
        this.f38642d = fragment;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f38639a.p0(this.f38640b, this.f38641c, this.f38642d, actionResult);
    }
}
