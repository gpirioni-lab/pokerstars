package com.pokerstars.mpbba.api.components.starsweb;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class b implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaidModule f31961a;

    public /* synthetic */ b(PlaidModule plaidModule) {
        this.f31961a = plaidModule;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        PlaidModule.plaidNotificationListener$lambda$0(this.f31961a, bundle, fragment);
    }
}
