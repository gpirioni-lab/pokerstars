package md;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.activities.ActivityExternalHolder;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class b implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ActivityExternalHolder f27092a;

    public /* synthetic */ b(ActivityExternalHolder activityExternalHolder) {
        this.f27092a = activityExternalHolder;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        ActivityExternalHolder.y(this.f27092a, bundle, fragment);
    }
}
