package zd;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class j implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f29147a;

    public /* synthetic */ j(k kVar) {
        this.f29147a = kVar;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        k.m(this.f29147a, bundle, fragment);
    }
}
