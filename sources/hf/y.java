package hf;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.v6;
import com.pokerstars.mpbba.api.Navigator;
import java.lang.ref.WeakReference;

public final /* synthetic */ class y implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f38681a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WeakReference f38682b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v6 f38683c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Fragment f38684d;

    public /* synthetic */ y(u0 u0Var, WeakReference weakReference, v6 v6Var, Fragment fragment) {
        this.f38681a = u0Var;
        this.f38682b = weakReference;
        this.f38683c = v6Var;
        this.f38684d = fragment;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f38681a.h0(this.f38682b, this.f38683c, this.f38684d, actionResult);
    }
}
