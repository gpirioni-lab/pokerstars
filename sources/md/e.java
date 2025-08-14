package md;

import com.google.android.gms.tasks.OnFailureListener;
import com.pokerstars.casinog.activities.CheckLocationSettingsActivity;

public final /* synthetic */ class e implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckLocationSettingsActivity f27095a;

    public /* synthetic */ e(CheckLocationSettingsActivity checkLocationSettingsActivity) {
        this.f27095a = checkLocationSettingsActivity;
    }

    public final void onFailure(Exception exc) {
        this.f27095a.w(exc);
    }
}
