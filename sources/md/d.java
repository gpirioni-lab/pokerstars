package md;

import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.OnSuccessListener;
import com.pokerstars.casinog.activities.CheckLocationSettingsActivity;

public final /* synthetic */ class d implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckLocationSettingsActivity f27094a;

    public /* synthetic */ d(CheckLocationSettingsActivity checkLocationSettingsActivity) {
        this.f27094a = checkLocationSettingsActivity;
    }

    public final void onSuccess(Object obj) {
        this.f27094a.v((LocationSettingsResponse) obj);
    }
}
