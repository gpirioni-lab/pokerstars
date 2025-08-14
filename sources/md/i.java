package md;

import com.pokerstars.casinog.activities.MainActivityBase;
import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class i implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivityBase f27097a;

    public /* synthetic */ i(MainActivityBase mainActivityBase) {
        this.f27097a = mainActivityBase;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f27097a.Z(actionResult);
    }
}
