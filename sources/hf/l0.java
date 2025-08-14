package hf;

import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class l0 implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f38621a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f38622b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ScreenType f38623c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Function0 f38624d;

    public /* synthetic */ l0(u0 u0Var, Fragment fragment, ScreenType screenType, Function0 function0) {
        this.f38621a = u0Var;
        this.f38622b = fragment;
        this.f38623c = screenType;
        this.f38624d = function0;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f38621a.w0(this.f38622b, this.f38623c, this.f38624d, actionResult);
    }
}
