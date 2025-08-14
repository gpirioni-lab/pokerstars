package com.pokerstars.mpbba.api.components.starsweb;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class a implements Notifications.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GooglePayModule f31960a;

    public /* synthetic */ a(GooglePayModule googlePayModule) {
        this.f31960a = googlePayModule;
    }

    public final void onNotification(Bundle bundle, Fragment fragment) {
        GooglePayModule.googlePayNotificationListener$lambda$0(this.f31960a, bundle, fragment);
    }
}
